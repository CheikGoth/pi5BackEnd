package _4.mr.backend.repository;

import _4.mr.backend.model.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DocumentRepository extends JpaRepository<Document, UUID> {

    // Fetch document details by ID as a list of selected fields
    @Query("SELECT d.id, d.name, d.category, d.type, d.uploadDate FROM Document d WHERE d.id = :id")
    List<Object[]> getDocumentById(@Param("id") UUID id);

    // Override findById for String ID (optional, since JpaRepository already provides this)
    Optional<Document> findById(UUID id);

    // Fetch all documents with selected fields, ordered by uploadDate in descending order
    @Query("SELECT d.id, d.name, d.category, d.type, d.uploadDate FROM Document d ORDER BY d.uploadDate DESC")
    List<Object[]> findAllDocumentsFields();
}
