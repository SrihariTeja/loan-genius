package com.loangenius.document;

import com.loangenius.document.dto.DocumentRequest;
import com.loangenius.document.model.DocumentMetadata;
import com.loangenius.document.repository.DocumentRepository;
import com.loangenius.document.service.DocumentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

class DocumentServiceTest {

    private DocumentService documentService;

    @Mock
    private DocumentRepository documentRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        documentService = new DocumentService(documentRepository);
    }

    @Test
    void shouldMapDocumentMetadataCorrectly() {
        DocumentRequest request = new DocumentRequest();
        request.setLoanReference("LN123");
        request.setFileName("agreement.pdf");
        request.setContentType("application/pdf");

        DocumentMetadata metadata = DocumentMetadata.builder()
                .id(1L)
                .loanReference(request.getLoanReference())
                .fileName(request.getFileName())
                .contentType(request.getContentType())
                .uploadedAt(Instant.now())
                .build();

        when(documentRepository.save(org.mockito.ArgumentMatchers.any(DocumentMetadata.class))).thenReturn(metadata);

        var response = documentService.registerDocument(request);

        assertThat(response.getLoanReference()).isEqualTo("LN123");
        assertThat(response.getFileName()).isEqualTo("agreement.pdf");
    }
}
