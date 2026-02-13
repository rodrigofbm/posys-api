package br.com.posys.api.application.exceptionhanlder;

import java.time.Instant;
import java.util.List;

import br.com.posys.api.application.common.BaseResponse;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "ExceptionResponse")
public class ExceptionResponse extends BaseResponse {
    List<Field> fields;

    public ExceptionResponse(Instant timestamps, int status, String message) {
        super(timestamps, status, message);
    }

    public ExceptionResponse(Instant timestamps, int status, String message, List<Field> fields) {
        super(timestamps, status, message);
        this.fields = fields;
    }

    public List<Field> getFields() {
        return fields;
    }
    
    public static class Field {
        private String field;
        private String message;
        
        public Field(String field, String message) {
            this.field = field;
            this.message = message;
        }

        public String getField() {
            return field;
        }

        public String getMessage() {
            return message;
        }
    }
}
