package org.example.hackathon_de08.controller;

import lombok.RequiredArgsConstructor;
import org.example.hackathon_de08.service.RagService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/document")
public class DocumentController {
    private final RagService ragService;

    @PostMapping("/upload")
    public String uploadDocument(@RequestParam MultipartFile file) {
        return ragService.loadAndSave(file);
    }
}