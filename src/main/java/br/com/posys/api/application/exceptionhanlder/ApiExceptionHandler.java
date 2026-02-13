package br.com.posys.api.application.exceptionhanlder;

import br.com.posys.api.domain.exception.BadRequestException;
import br.com.posys.api.domain.exception.EntityNotFoundException;
import br.com.posys.api.application.common.exception.ValidationException;
import br.com.posys.api.domain.exception.EntityInUseException;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.exception.ExceptionUtils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.TypeMismatchException;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.lang.Nullable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpMediaTypeNotAcceptableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class ApiExceptionHandler extends ResponseEntityExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(ApiExceptionHandler.class);
    private MessageSource messageSource;

    public ApiExceptionHandler(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ExceptionResponse> handleEntityNotFoundException(EntityNotFoundException e) {
        var response = buildResponse(e.getMessage(), HttpStatus.NOT_FOUND, null);

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ExceptionResponse> handleBadRequestException(BadRequestException e) {
        var response = buildResponse(e.getMessage(), HttpStatus.BAD_REQUEST, null);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(EntityInUseException.class)
    public ResponseEntity<ExceptionResponse> handleEntityInUseException(EntityInUseException e) {
        var response = buildResponse(e.getMessage(), HttpStatus.CONFLICT, null);

        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> handleServerErrorException(Exception e) {
        var response = buildResponse("Ocorreu um erro inesperado. Tente novamente. Se o error persistir, entre em contato com o administrador do sistema", HttpStatus.INTERNAL_SERVER_ERROR, null);
        logger.error(e.getMessage(), e);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

    @ExceptionHandler(ValidationException.class)
    protected ResponseEntity<ExceptionResponse> handleValidationException(ValidationException ex) {
        var response = handleBindingResult(ex.getBindingResult(), HttpStatus.BAD_REQUEST);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ExceptionResponse> handleAuthenticationException(AuthenticationException ex){
        var response = buildResponse("Não autorizado", HttpStatus.UNAUTHORIZED, null);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ExceptionResponse> handleAccessDeniedException(AccessDeniedException ex){
        var response = buildResponse("Sem permissão", HttpStatus.FORBIDDEN, null);
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
            HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        var response = handleBindingResult(ex.getBindingResult(), status);
        return handleExceptionInternal(ex, response, headers, status, request);
    }

    @Override
	protected ResponseEntity<Object> handleHttpMediaTypeNotAcceptable(HttpMediaTypeNotAcceptableException ex,
			HttpHeaders headers, HttpStatusCode status, WebRequest request) {

		return ResponseEntity.status(status).headers(headers).build();
	}

	@Override
    protected ResponseEntity<Object> handleTypeMismatch(TypeMismatchException ex, HttpHeaders headers,
              HttpStatusCode status, WebRequest request) {
        if(ex instanceof MethodArgumentTypeMismatchException) {
            return handleMethodArgumentTypeMismatch((MethodArgumentTypeMismatchException) ex, headers, status, request);
        }
        return super.handleTypeMismatch(ex, headers, status, request);
    }

    @Override
    protected ResponseEntity<Object> handleExceptionInternal(Exception ex, @Nullable Object body, HttpHeaders headers,
              HttpStatusCode status, WebRequest request) {
        return super.handleExceptionInternal(ex, body, headers, status, request);
    }

    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(HttpMessageNotReadableException ex,
            HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        Throwable rootCause = ExceptionUtils.getRootCause(ex);

        if(rootCause instanceof InvalidFormatException) {
            return handleInvalidFormatException((InvalidFormatException) rootCause, headers, status, request);
        }
        
        var response = buildResponse("Corpo da requisição mal formatado", status, null);
        return handleExceptionInternal(ex, response, headers, status, request);
    }

    @Override
    protected ResponseEntity<Object> handleNoHandlerFoundException(NoHandlerFoundException ex, HttpHeaders headers,
            HttpStatusCode status, WebRequest request) {
        var message = String.format("O recurso %s %s não foi encontrado", ex.getHttpMethod(), ex.getRequestURL());
        var response = buildResponse(message, status, null);
        return handleExceptionInternal(ex, response, headers, status, request);
    }

    private ResponseEntity<Object> handleMethodArgumentTypeMismatch(MethodArgumentTypeMismatchException ex,
            HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        var message = String.format("O parâmetro de URL '%s' recebeu o valor '%s'. Informe um valor compat\u00EDvel com o tipo %s.",
            ex.getName(), ex.getValue(), ex.getRequiredType().getSimpleName());
        var response = buildResponse(message, status, null);
        return super.handleExceptionInternal(ex, response, headers, status, request);
    }

    private ResponseEntity<Object> handleInvalidFormatException(InvalidFormatException ex,
            HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        var path = ex.getPath().stream().map(ref -> ref.getFieldName()).collect(Collectors.joining("."));
        var message = String.format("A propriedade '%s' recebeu o valor '%s'. Informe um valor do tipo '%s'", 
            path, ex.getValue(), ex.getTargetType().getSimpleName());
        var response = buildResponse(message.toString(), status, null);
        
        return super.handleExceptionInternal(ex, response, headers, status, request);
    }

    private ExceptionResponse handleBindingResult(BindingResult bindingResult, HttpStatusCode status) {
        var fields = bindingResult.getAllErrors().stream().map((objectError) -> {
                var field = objectError.getObjectName();
                if (objectError instanceof FieldError) {
                    field = ((FieldError)objectError).getField();
                }
                return new ExceptionResponse.Field(field, messageSource.getMessage(objectError, LocaleContextHolder.getLocale()));
            })
            .collect(Collectors.toList());
        return buildResponse("Um ou campos estão inválidos. Corrija e tente novamente", status, fields);
    }

    private ExceptionResponse buildResponse(String message, HttpStatusCode status, List<ExceptionResponse.Field> fields) {
        return new ExceptionResponse(Instant.now(), status.value(), message, fields);
    }
}
