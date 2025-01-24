package _4.mr.backend.service;

import _4.mr.backend.model.Document;
import _4.mr.backend.repository.DocumentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DocumentService {

    @Autowired
    private DocumentRepository documentRepository;

    public Document saveFile(MultipartFile file, String category) throws IOException {
        Document document = new Document();
        document.setName(file.getOriginalFilename());
        document.setType(file.getContentType());
        document.setCategory(category);

        document.setUploadDate(LocalDateTime.now());
        try (InputStream inputStream = file.getInputStream()) {
            // Read file content in chunks (if needed, save it directly to the database or disk)
            byte[] buffer = inputStream.readAllBytes(); // Use streaming libraries for large files
            document.setData(buffer);
        }
        return documentRepository.save(document);
    }

    public List<Map<String, Object>> getDocumentsFieldsAsKeyValue() {
        List<Object[]> documents = documentRepository.findAllDocumentsFields();
        List<Map<String, Object>> result = new ArrayList<>();

        for (Object[] document : documents) {
            Map<String, Object> map = new HashMap<>();
            String name = document[1].toString(); // Get the name value
            String type = ""; // Initialize type

            // Extract file extension from the name
            int dotIndex = name.lastIndexOf('.');
            if (dotIndex != -1 && dotIndex < name.length() - 1) {
                type = name.substring(dotIndex + 1); // Get the part after the last dot
            }

            map.put("id", document[0]);
            map.put("name", name);
            map.put("category", document[2]);
            map.put("type", type); // Use the extracted file extension
            map.put("uploadDate", document[4]);
            result.add(map);
        }

        return result;
    }

    // Méthode pour retourner List<Map<String, Object>>
    public List<Map<String, Object>> getDocumentFieldsById(Long id) {
        List<Object[]> rows = documentRepository.getDocumentById(id);
        List<Map<String, Object>> result = new ArrayList<>();

        if (rows == null || rows.isEmpty()) {
            throw new ResourceNotFoundException("Document not found with id: " + id);
        }

        for (Object[] row : rows) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", row[0]);
            map.put("name", row[1]);
            map.put("category", row[2]);
            map.put("type", row[3]);
            map.put("uploadDate", row[4]);
            result.add(map);
        }

        return result;
    }
    public Document getDocumentById(Long id) {
        return documentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Document not found with id: " + id));
    }
    public void deleteDocumentById(Long id) {
        if (!documentRepository.existsById(id)) {
            throw new IllegalArgumentException("Document with ID " + id + " does not exist.");
        }
        try {
            documentRepository.deleteById(id);
        } catch (EmptyResultDataAccessException e) {
            throw new IllegalStateException("Failed to delete the document with ID " + id + ". It might not exist.", e);
        } catch (Exception e) {
            throw new RuntimeException("An error occurred while deleting the document with ID " + id + ".", e);
        }
    }



}
