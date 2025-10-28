package com.NaverNews.knowledge.controller;
import com.NaverNews.knowledge.domain.KnowledgeNews;
import com.NaverNews.knowledge.service.KnowledgeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/knowledge")
public class KnowledgeController {

    private final KnowledgeService knowledgeService;

    @PostMapping("/collect")
    public ResponseEntity<List<KnowledgeNews>> collectNews(@RequestParam String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(null);
        }

        try {
            List<KnowledgeNews> collectedNews = knowledgeService.collectAndSaveNewsKnowledge(keyword);
            return ResponseEntity.ok(collectedNews);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(null);
        }
    }
}