package com.loangenius.document.service;

import com.loangenius.common.exception.ResourceNotFoundException;
import com.loangenius.document.dto.DocumentRequest;
import com.loangenius.document.dto.DocumentResponse;
import com.loangenius.document.model.DocumentMetadata;
import com.loangenius.document.repository.DocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DocumentService {

    private final DocumentRepository documentRepository;

    @Transactional
    public DocumentResponse registerDocument(DocumentRequest request) {
        DocumentMetadata metadata = DocumentMetadata.builder()
                .loanReference(request.getLoanReference())
                .fileName(request.getFileName())
                .contentType(request.getContentType())
                .uploadedAt(Instant.now())
                .build();
        DocumentMetadata saved = documentRepository.save(metadata);
        return mapToResponse(saved);
    }

    public List<DocumentResponse> getDocuments(String loanReference) {
        return documentRepository.findByLoanReference(loanReference).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public DocumentResponse getDocument(Long id) {
        return documentRepository.findById(id)
                .map(this::mapToResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Document metadata not found."));
    }

    private DocumentResponse mapToResponse(DocumentMetadata metadata) {
        return new DocumentResponse(metadata.getId(), metadata.getLoanReference(), metadata.getFileName(), metadata.getContentType(), metadata.getUploadedAt());
    }
}
