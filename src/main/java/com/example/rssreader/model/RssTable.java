package com.example.rssreader.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RssTable {
    private Integer id;
    private String title;
    private String quid;
    private String link;
    private String description;
    private LocalDateTime publishedDate;
    private String author;
    private List<String> categories;
}
