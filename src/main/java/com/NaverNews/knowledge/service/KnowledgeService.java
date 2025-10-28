package com.NaverNews.knowledge.service;
import com.NaverNews.knowledge.client.NaverNewsApiClient;
import com.NaverNews.knowledge.domain.KnowledgeNews;
import com.NaverNews.knowledge.dto.NaverNewsResponse;
import com.NaverNews.knowledge.repository.KnowledgeNewsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
@Service
@RequiredArgsConstructor
public class KnowledgeService {

    private final NaverNewsApiClient naverNewsApiClient;
    private final KnowledgeNewsRepository knowledgeNewsRepository;

    @Transactional
    public List<KnowledgeNews> collectAndSaveNewsKnowledge(String keyword) {

        NaverNewsResponse response = naverNewsApiClient.searchNews(keyword)
                .block();

        if (response == null || response.getItems() == null) {
            throw new IllegalStateException("Naver API 응답이 없거나 처리할 항목이 없습니다.");
        }

        List<KnowledgeNews> newsList = response.getItems().stream()
                .map(item -> convertToEntity(item, keyword))
                .collect(Collectors.toList());

        return knowledgeNewsRepository.saveAll(newsList);
    }

    private KnowledgeNews convertToEntity(NaverNewsResponse.Item item, String keyword) {
        LocalDateTime pubDate = parseNaverPubDate(item.getPubDate());

        return KnowledgeNews.builder()
                .title(removeHtmlTags(item.getTitle()))
                .originallink(item.getOriginallink())
                .link(item.getLink())
                .description(removeHtmlTags(item.getDescription()))
                .pubDate(pubDate)
                .keyword(keyword)
                .collectedAt(LocalDateTime.now())
                .build();
    }

    private String removeHtmlTags(String text) {
        if (text == null) return null;
        return text.replaceAll("<[^>]*>", "");
    }

    private LocalDateTime parseNaverPubDate(String pubDateString) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEE, dd MMM yyyy HH:mm:ss Z", Locale.ENGLISH);
            ZonedDateTime zonedDateTime = ZonedDateTime.parse(pubDateString, formatter);
            return zonedDateTime.toLocalDateTime();
        } catch (Exception e) {
            System.err.println("날짜 파싱 오류: " + pubDateString);
            return null;
        }
    }
}
