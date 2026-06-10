package com.loangenius.document.controller;

import com.loangenius.document.dto.DocumentRequest;
import com.loangenius.document.dto.DocumentResponse;
import com.loangenius.document.service.DocumentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/documents")
@RequiredArgsConstructor
public class DocumentController {

    private final DocumentService documentService;

    @PostMapping
    public ResponseEntity<DocumentResponse> registerDocument(@Valid @RequestBody DocumentRequest request) {
        return ResponseEntity.ok(documentService.registerDocument(request));
    }

    @GetMapping
    public ResponseEntity<List<DocumentResponse>> getDocuments(@RequestParam String loanReference) {
        return ResponseEntity.ok(documentService.getDocuments(loanReference));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DocumentResponse> getDocument(@PathVariable Long id) {
        return ResponseEntity.ok(documentService.getDocument(id));
    }
}
