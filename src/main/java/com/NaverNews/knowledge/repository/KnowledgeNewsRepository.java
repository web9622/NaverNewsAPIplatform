package com.NaverNews.knowledge.repository;
import com.NaverNews.knowledge.domain.KnowledgeNews;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
public interface KnowledgeNewsRepository extends JpaRepository<KnowledgeNews, Long> {
    List<KnowledgeNews> findByKeywordOrderByPubDateDesc(String keyword);
}
