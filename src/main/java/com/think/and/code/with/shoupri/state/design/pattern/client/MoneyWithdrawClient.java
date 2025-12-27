package com.think.and.code.with.shoupri.state.design.pattern.client;

import com.think.and.code.with.shoupri.chain.of.responsibility.request.WithdrawRequest;
import com.think.and.code.with.shoupri.chain.of.responsibility.response.MoneyDenomination;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class MoneyWithdrawClient {

    private final WebClient webClient;

    public MoneyDenomination withdrawAmount(Long amount) {
       return webClient.post()
                .uri("/withdraw/money")
                .bodyValue(createRequest(amount))
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, clientResponse ->
                        Mono.error(new RuntimeException("Client Error during withdrawal")))
                .onStatus(HttpStatusCode::is5xxServerError, clientResponse ->
                        Mono.error(new RuntimeException("Server Error during withdrawal")))
                .bodyToMono(MoneyDenomination.class)
                .block();

    }
    private WithdrawRequest createRequest(Long amount) {
        WithdrawRequest request = new WithdrawRequest();
        request.setAmount(amount);
        return request;
    }

}
