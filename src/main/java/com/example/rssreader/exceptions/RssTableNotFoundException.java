package com.example.rssreader.exceptions;

public class RssTableNotFoundException extends RuntimeException {
    public RssTableNotFoundException(String id) {
        super("Rss table with id " + " not found");
    }
}
