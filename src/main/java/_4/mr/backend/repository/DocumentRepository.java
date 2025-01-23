package _4.mr.backend.repository;

import _4.mr.backend.model.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DocumentRepository extends JpaRepository<Document, Long> {
    @Query("SELECT d.id, d.name, d.category, d.type, d.uploadDate FROM Document d WHERE d.id = :id")
    List<Object[]> getDocumentById(@Param("id") Long id);
    Optional<Document> findById(Long id);


    @Query("SELECT d.id, d.name, d.category, d.type,d.uploadDate FROM Document d order by d.uploadDate desc")
    List<Object[]> findAllDocumentsFields();


}
