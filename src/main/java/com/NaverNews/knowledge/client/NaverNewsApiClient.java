package com.NaverNews.knowledge.client;
import com.NaverNews.knowledge.dto.NaverNewsResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
@Component
public class NaverNewsApiClient {

    private final WebClient webClient;
    private final String clientId;
    private final String clientSecret;

    public NaverNewsApiClient(WebClient.Builder webClientBuilder,
                              @Value("${naver.api.client-id}") String clientId,
                              @Value("${naver.api.client-secret}") String clientSecret,
                              @Value("${naver.api.news-url}") String newsUrl) {
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.webClient = webClientBuilder.baseUrl(newsUrl).build();
    }

    public Mono<NaverNewsResponse> searchNews(String keyword) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("query", keyword)
                        .queryParam("display", 10)
                        .build())
                .header("X-Naver-Client-Id", clientId)
                .header("X-Naver-Client-Secret", clientSecret)
                .retrieve()
                .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(),
                        clientResponse -> Mono.error(new RuntimeException("Naver API 호출 오류: " + clientResponse.statusCode())))
                .bodyToMono(NaverNewsResponse.class);
    }
}