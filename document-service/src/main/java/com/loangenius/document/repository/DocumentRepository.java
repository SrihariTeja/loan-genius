package com.loangenius.document.repository;

import com.loangenius.document.model.DocumentMetadata;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DocumentRepository extends JpaRepository<DocumentMetadata, Long> {
    List<DocumentMetadata> findByLoanReference(String loanReference);
}
