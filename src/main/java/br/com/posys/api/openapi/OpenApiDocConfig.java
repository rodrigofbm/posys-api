package br.com.posys.api.openapi;

import br.com.posys.api.application.exceptionhanlder.ExceptionResponse;
import br.com.posys.api.openapi.model.OrderPageModelOpenApi;

import io.swagger.v3.core.converter.ModelConverters;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.tags.Tag;

import org.springdoc.core.models.GroupedOpenApi;
import org.springdoc.core.utils.SpringDocUtils;
import org.springdoc.core.customizers.OpenApiCustomizer;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.Page;

import java.util.Arrays;
import java.util.List;

@Configuration
public class OpenApiDocConfig {

    public OpenApiDocConfig() {
        SpringDocUtils.getConfig().replaceWithClass(Page.class, OrderPageModelOpenApi.class);
    }

    @Bean
    public GroupedOpenApi publicApi() {
        return GroupedOpenApi.builder()
                .group("posys-public")
                .pathsToMatch("/api/**")
                .addOpenApiCustomizer(customOpenApiCustomiser())
                .build();
    }

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info().title("posys API")
                    .description("Documentação para API da posys")
                    .version("v1.0.0"))
                .tags(makeTags());
    }

    @Bean
    public OpenApiCustomizer customOpenApiCustomiser() {
        var errorResponseSchema = new Schema();
        errorResponseSchema.setName("ExceptionResponse");
        errorResponseSchema.set$ref("ExceptionResponse");
        return openApi -> {
            openApi.getComponents().getSchemas().putAll(ModelConverters.getInstance().read(ExceptionResponse.class));
            openApi.getComponents().getSchemas().putAll(ModelConverters.getInstance().read(ExceptionResponse.Field.class));

            openApi.getPaths().values().forEach(pathItem -> {
                globalPostPutPatchResponseMessages(pathItem);

                pathItem.readOperations().forEach(operation -> {
                    var apiResponses = operation.getResponses();
                    apiResponses.addApiResponse("406", new ApiResponse().description("Recurso não possui representação aceita pelo cliente"));
                    apiResponses.addApiResponse("500", createApiResponse("Erro interno do servidor", null));
                });
            });
        };
    }

    private void globalPostPutPatchResponseMessages(PathItem pathItem) {
        var errorResponseSchema = new Schema();
        errorResponseSchema.setName("ExceptionResponse");
        errorResponseSchema.set$ref("ExceptionResponse");
        var postOperations = pathItem.getPost();
        var putOperations = pathItem.getPut();
        var patchOperations = pathItem.getPatch();
        var apiResponse = createApiResponse("Requisição inválida", errorResponseSchema);
        var status = "400";

        if(postOperations != null) {
            postOperations.getResponses().addApiResponse(status, apiResponse);
        }

        if(putOperations != null) {
            putOperations.getResponses().addApiResponse(status, apiResponse);
        }

        if(patchOperations != null) {
            patchOperations.getResponses().addApiResponse(status, apiResponse);
        }
    }

    private ApiResponse createApiResponse(String message, Schema schema) {
        var mediaType = new MediaType();
        mediaType.schema(schema);
        return new ApiResponse().description(message)
                .content(new Content().addMediaType(org.springframework.http.MediaType.APPLICATION_JSON_VALUE, mediaType));
    }

    private List<Tag> makeTags() {
        return Arrays.asList(
            new Tag().name("Affiliate"),
            new Tag().name("AffiliateProfitProfit"),
            new Tag().name("Group"),
            new Tag().name("GroupPermission"),
            new Tag().name("Order"),
            new Tag().name("PaymentForm"),
            new Tag().name("Permission"),
            new Tag().name("Raffle"),
            new Tag().name("RafflePaymentForm"),
            new Tag().name("RafflePrize"),
            new Tag().name("RaffleUser"),
            new Tag().name("SortNumber"),
            new Tag().name("User"),
            new Tag().name("UserGroup")
        );
    }
}
