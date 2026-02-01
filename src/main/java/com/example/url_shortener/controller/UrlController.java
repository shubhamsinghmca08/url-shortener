package com.example.url_shortener.controller;

import com.example.url_shortener.service.UrlService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/url")
public class UrlController {

    @Autowired
    private UrlService service;

    @PostMapping("/shorten")
    public String shorten(@RequestParam String longUrl) {
        return "http://localhost:8080/" + service.shortenUrl(longUrl);
    }

    @GetMapping("/{shortCode}")
    public void redirect(
            @PathVariable String shortCode,
            HttpServletResponse response) throws IOException {

        String longUrl = service.getLongUrl(shortCode);
        response.sendRedirect(longUrl);
    }
}
