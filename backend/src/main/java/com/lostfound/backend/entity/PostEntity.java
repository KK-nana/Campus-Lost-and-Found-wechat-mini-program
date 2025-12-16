package com.lostfound.backend.entity;

import com.lostfound.backend.entity.enums.PostStatus;
import com.lostfound.backend.util.JsonStringListConverter;
import jakarta.persistence.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "posts")
public class PostEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @Column(name = "content", nullable = false, length = 300)
    private String content;

    @Convert(converter = JsonStringListConverter.class)
    @Column(name = "image_urls", nullable = false, columnDefinition = "text")
    private List<String> imageUrls = new ArrayList<>();

    @Convert(converter = JsonStringListConverter.class)
    @Column(name = "ai_tags", nullable = false, columnDefinition = "text")
    private List<String> aiTags = new ArrayList<>();

    @Column(name = "ai_tags_text", nullable = false, length = 500)
    private String aiTagsText = "";

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private PostStatus status = PostStatus.SEARCHING;

    @Column(name = "credit_granted", nullable = false)
    private boolean creditGranted = false;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt = Instant.now();

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public UserEntity getUser() {
        return user;
    }

    public void setUser(UserEntity user) {
        this.user = user;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public List<String> getImageUrls() {
        return imageUrls;
    }

    public void setImageUrls(List<String> imageUrls) {
        this.imageUrls = imageUrls;
    }

    public List<String> getAiTags() {
        return aiTags;
    }

    public void setAiTags(List<String> aiTags) {
        this.aiTags = aiTags;
        this.aiTagsText = String.join(" ", aiTags == null ? List.of() : aiTags);
    }

    public String getAiTagsText() {
        return aiTagsText;
    }

    public PostStatus getStatus() {
        return status;
    }

    public void setStatus(PostStatus status) {
        this.status = status;
    }

    public boolean isCreditGranted() {
        return creditGranted;
    }

    public void setCreditGranted(boolean creditGranted) {
        this.creditGranted = creditGranted;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
