package com.example.rssreader.service;

import com.example.rssreader.exceptions.RssTableAlreadyExistsException;
import com.example.rssreader.exceptions.RssTableNotFoundException;
import com.example.rssreader.model.RssTable;
import com.example.rssreader.repository.RssRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class RssService {

    private final RssRepository rssRepository;
    private static final String QUID_LINK_PATTERN = "^.*?/(\\d+)/?$";

    public RssService(RssRepository rssRepository) {
        this.rssRepository = rssRepository;
    }

    public List<RssTable> getRssTables() {
        return rssRepository.findAll();
    }

    public void createRssTable(String title, String description, String link, String author) {
        if (rssRepository.findByTitle(title).isPresent()) {
            throw new RssTableAlreadyExistsException(title);
        }

        String quid = "";
        Pattern pattern = Pattern.compile(QUID_LINK_PATTERN);
        Matcher matcher = pattern.matcher(link);
        if (matcher.find()) {
            quid = matcher.group(1);
        }

        RssTable rssTable = RssTable.builder()
                        .title(title)
                        .quid(quid)
                        .description(description)
                        .link(link)
                        .author(author)
                        .build();

        rssRepository.save(rssTable);
    }

    public void deleteRssTable(Integer id) {
        rssRepository.deleteById(id);
    }
}
