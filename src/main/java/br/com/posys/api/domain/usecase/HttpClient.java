package br.com.posys.api.domain.usecase;

import org.springframework.http.ResponseEntity;

public interface HttpClient {
    <R> ResponseEntity<R> post(String url, Class<R> response);
    <R> ResponseEntity<R> get(String url, Class<R> response);
}
