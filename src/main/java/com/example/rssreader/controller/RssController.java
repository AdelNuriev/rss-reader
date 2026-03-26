package com.example.rssreader.controller;

import com.example.rssreader.service.RssService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/rssTable")
public class RssController {

    private final RssService rssService;

    public RssController(RssService rssService) {
        this.rssService = rssService;
    }

    @GetMapping
    public String getRssTables(Model model) {
        model.addAttribute("rssTable", rssService.getRssTables());
        return "rssTable.jsp";
    }

    @PostMapping
    public String createRssTable(@RequestParam String title, @RequestParam String description, @RequestParam String link, @RequestParam String author) {
        rssService.createRssTable(title, description, link, author);
        return "redirect:/rssTable";
    }

    @PostMapping
    public String deleteRssTable(@PathVariable Integer id) {
        rssService.deleteRssTable(id);
        return "redirect:/rssTable";
    }
}
