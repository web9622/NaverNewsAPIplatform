package com.NaverNews.knowledge.dto;
import lombok.Getter;
import lombok.Setter;
import java.util.List;
@Getter
@Setter
public class NaverNewsResponse {
    private List<Item> items;

    @Getter
    @Setter
    public static class Item {
        private String title;
        private String originallink;
        private String link;
        private String description;
        private String pubDate;
    }
}