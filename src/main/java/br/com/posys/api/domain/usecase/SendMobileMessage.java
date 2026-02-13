package br.com.posys.api.domain.usecase;

public interface SendMobileMessage {
    <Request, Response> Response sendMessage(Request request, Class<Response> response);
}
