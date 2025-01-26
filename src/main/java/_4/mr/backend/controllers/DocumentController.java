package _4.mr.backend.controllers;

import _4.mr.backend.model.Document;
import _4.mr.backend.service.DocumentService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("documents")
public class DocumentController {

    @Autowired
    private DocumentService documentService;

    @GetMapping
    public ResponseEntity<?> blockDocuments() {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access to this route is blocked.");
    }
    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("category") String category) {
        try {
            documentService.saveFile(file, category);
            return ResponseEntity.ok("File uploaded successfully.");
        } catch (IOException e) {
            return ResponseEntity.status(500).body("Failed to upload file.");
        }
    }

    @GetMapping("/All")
    public List<Map<String, Object>> getDocumentsFields() {
        return documentService.getDocumentsFieldsAsKeyValue();
    }
    @GetMapping("/{id}")
    public List<Map<String, Object>> getDocumentFieldsById(@PathVariable UUID id) {
        return documentService.getDocumentFieldsById(id);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDocumentById(@PathVariable UUID id) {
        try {
            documentService.deleteDocumentById(id);
            return ResponseEntity.ok("Document with ID " + id + " has been successfully deleted.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An unexpected error occurred: " + e.getMessage());
        }
    }

    @GetMapping("/download/{id}")
    @Transactional

    public ResponseEntity<byte[]> downloadFile(@PathVariable UUID id) {
        Document document = documentService.getDocumentById(id);

        String fileName = document.getName();
        String contentDisposition = getContentDispositionHeader(fileName);

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(document.getType()))
                .header(HttpHeaders.CONTENT_DISPOSITION, contentDisposition)
                .body(document.getData());
    }

    private String getContentDispositionHeader(String fileName) {
        try {
            // Check if the file name contains non-ASCII characters
            if (fileName.matches(".*[^\\x20-\\x7E].*")) {
                // Encode the filename for modern browsers
                String encodedFileName = java.net.URLEncoder.encode(fileName, "UTF-8").replace("+", "%20");
                return "attachment; filename*=UTF-8''" + encodedFileName;
            } else {
                // Use a simple filename for ASCII-only names
                return "attachment; filename=\"" + fileName + "\"";
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to encode filename", e);
        }
    }
}
