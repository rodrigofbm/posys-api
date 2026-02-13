package br.com.posys.api.infra.usecase;

import br.com.posys.api.domain.usecase.HttpClient;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class RemoteHttpClient implements HttpClient {
    private RestTemplate restTemplate;
    private HttpHeaders headers;
    private HttpEntity httpEntity;

    public RemoteHttpClient() {
        this.restTemplate = new RestTemplate();
    }

    public RemoteHttpClient addHeaders(HttpHeaders headers) {
        this.headers = headers;
        return this;
    }

    public <B> RemoteHttpClient request(B body) {
        httpEntity = new HttpEntity<B>(body, headers);
        return this;
    }

    @Override
    public <R> ResponseEntity<R> post(String url, Class<R> response) {
        return restTemplate.postForEntity(url, httpEntity, response);
    }

    @Override
    public <R> ResponseEntity<R> get(String url, Class<R> response) {
        return restTemplate.exchange(url, HttpMethod.GET, httpEntity, response);
    }
}
