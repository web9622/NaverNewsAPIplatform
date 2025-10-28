package com.NaverNews.knowledge.domain;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "knowledge_news")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KnowledgeNews {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String originallink;

    @Column(nullable = false)
    private String link;

    @Column(columnDefinition = "TEXT")
    private String description;

    private LocalDateTime pubDate;

    @Column(nullable = false)
    private String keyword;

    @Column(nullable = false)
    private LocalDateTime collectedAt;
}
