package _4.mr.backend.model;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;

import lombok.AccessLevel;
import lombok.Data;
import lombok.Setter;
@Entity
@Data

public class Document {
    @Id

    @GeneratedValue
    @Column(nullable = false, updatable = false,length = 100)
    private UUID id;

    private String name;
    private String type;



    private String FileSize;

   @ManyToOne
   @JoinColumn(name = "category_id")
   private Category category;
    private LocalDateTime uploadDate;
    @Lob
    private byte[] data;



    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getFileSize() {
        return FileSize;
    }

    public void setFileSize(String fileSize) {
        FileSize = fileSize;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public byte[] getData() {
        return data;
    }

    public void setData(byte[] data) {
        this.data = data;
    }

    public LocalDateTime getUploadDate() {
        return uploadDate;
    }

    public void setUploadDate(LocalDateTime uploadDate) {
        this.uploadDate = uploadDate;
    }
// Getters, Setters, and Constructors
public static String formatFileSize(long sizeInBytes) {
    if (sizeInBytes < 1024) {
        return sizeInBytes + " B"; // Bytes
    } else if (sizeInBytes < 1024 * 1024) {
        return String.format("%.2f KB", sizeInBytes / 1024.0); // Kilobytes
    } else if (sizeInBytes < 1024 * 1024 * 1024) {
        return String.format("%.2f MB", sizeInBytes / (1024.0 * 1024)); // Megabytes
    } else {
        return String.format("%.2f GB", sizeInBytes / (1024.0 * 1024 * 1024)); // Gigabytes
    }
}
}