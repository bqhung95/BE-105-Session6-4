package com.example.transactionservice.client;

import com.example.transactionservice.dto.AccountResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Component
public class AccountClient {

    private static final Logger log = LoggerFactory.getLogger(AccountClient.class);

    private final RestTemplate restTemplate;
    private final String accountServiceUrl;

    public AccountClient(RestTemplate restTemplate,
                         @Value("${account.service.url}") String accountServiceUrl) {
        this.restTemplate = restTemplate;
        this.accountServiceUrl = accountServiceUrl;
    }

    /**
     * Gọi account-service qua DNS nội bộ Docker: http://account-service:8080
     * Trả về AccountResponse nếu tồn tại, null nếu 404.
     */
    public AccountResponse getAccountById(Long id) {
        String url = accountServiceUrl + "/api/accounts/" + id;
        log.info("[AccountClient] Calling account-service: GET {}", url);
        try {
            ResponseEntity<AccountResponse> response =
                    restTemplate.getForEntity(url, AccountResponse.class);
            log.info("[AccountClient] Response status: {}, body: {}",
                    response.getStatusCode(), response.getBody());
            return response.getBody();
        } catch (HttpClientErrorException.NotFound e) {
            log.warn("[AccountClient] Account id={} not found (404)", id);
            return null;
        }
    }
}