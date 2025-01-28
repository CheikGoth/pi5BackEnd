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
}