package com.example.digital_heroes.page_pulse.service;

import com.example.digital_heroes.page_pulse.dto.AuditResponse;
import org.jsoup.Jsoup;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;
import java.net.SocketTimeoutException;
import java.io.IOException;

import org.jsoup.nodes.Document;
import java.net.URI;
import org.jsoup.nodes.Element;

import java.io.IOException;

@Service
public class AuditService {

    public AuditResponse auditWebsite(String url) {

        // Validate URL
        try {
            URI.create(url);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid URL");
        }

        try {

            long startTime = System.currentTimeMillis();

            Document document = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0")
                    .timeout(5000)
                    .get();

            long endTime = System.currentTimeMillis();

            long responseTime = endTime - startTime;

            // HTTP Status
            int statusCode = document.connection().response().statusCode();

            // Check Content Type
            String contentType = document.connection().response().contentType();
            if (contentType == null || !contentType.contains("text/html")) {
                throw new IllegalArgumentException("URL does not point to an HTML page.");
            }

            // Title
            String title = document.title();

            // Meta Description
            Element meta = document.selectFirst("meta[name=description]");
            String metaDescription = meta != null
                    ? meta.attr("content")
                    : "No meta description found";

            // H1 Count
            int h1Count = document.select("h1").size();

            // Images without alt
            Elements images = document.select("img");

            int missingAltImages = 0;

            for (Element image : images) {

                if (!image.hasAttr("alt") || image.attr("alt").isBlank()) {
                    missingAltImages++;
                }

            }

            // Word Count
            String text = document.body().text().trim();

            int wordCount = text.isBlank()
                    ? 0
                    : text.split("\\s+").length;

            return AuditResponse.builder()
                    .status(statusCode)
                    .responseTime(responseTime)
                    .title(title)
                    .metaDescription(metaDescription)
                    .h1Count(h1Count)
                    .missingAltImages(missingAltImages)
                    .wordCount(wordCount)
                    .build();

        }
        catch(SocketTimeoutException e)
        {
            throw new RuntimeException("Website request timed out.");
        }

        catch (IOException e) {
            throw new RuntimeException("Unable to fetch website. Please check the URL and try again.");
        }
    }
}
