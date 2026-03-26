package com.example.rssreader.exceptions;

public class RssTableAlreadyExistsException extends RuntimeException {
    public RssTableAlreadyExistsException(String title) {
        super("Rss table with title " + title + " already exists");
    }
}
