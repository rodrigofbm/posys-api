package br.com.posys.api.infra.usecase;

import br.com.posys.api.core.whatsapp.WhatsAppProperties;
import br.com.posys.api.domain.usecase.SendMobileMessage;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;

@Service
public class WhatsAppBusinessSendMessage implements SendMobileMessage {
    private final RemoteHttpClient httpClient;
    private final WhatsAppProperties whatsAppProperties;

    public WhatsAppBusinessSendMessage(RemoteHttpClient httpClient, WhatsAppProperties whatsAppProperties) {
        this.httpClient = httpClient;
        this.whatsAppProperties = whatsAppProperties;
    }

    public <Request, Response> Response sendMessage(Request request, Class<Response> response) {
        var headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(whatsAppProperties.getUserAccessToken());
        var url = String.format("https://graph.facebook.com/%s/%s/messages", whatsAppProperties.getVersion(),
                whatsAppProperties.getPhoneNumberId());
        return (httpClient.addHeaders(headers).request(request).post(url, response)).getBody();
    }
}
