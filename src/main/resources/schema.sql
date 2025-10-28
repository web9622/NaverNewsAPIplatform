USE gogoon1;
-- Table: knowledge_news
-- Naver News API 응답을 저장하기 위한 테이블
CREATE TABLE IF NOT EXISTS knowledge_news (
    id BIGINT AUTO_INCREMENT PRIMARY KEY, -- 고유 ID
    title VARCHAR(255) NOT NULL,          -- 뉴스 제목
    originallink VARCHAR(255),            -- 원본 기사 링크
    link VARCHAR(255) NOT NULL,           -- 네이버 뉴스 링크
    description TEXT,                     -- 뉴스 내용 요약
    pubDate DATETIME,                     -- 발행일 (DATETIME으로 저장)
    keyword VARCHAR(100) NOT NULL,        -- 검색에 사용된 키워드 (활용을 위해 추가)
    collected_at DATETIME NOT NULL        -- 수집 시간 (언제 DB에 저장되었는지)
);
select * from knowledge_news;
-- 인덱스 추가 (검색 및 활용 효율성 증대)
CREATE INDEX idx_knowledge_news_keyword ON knowledge_news (keyword);