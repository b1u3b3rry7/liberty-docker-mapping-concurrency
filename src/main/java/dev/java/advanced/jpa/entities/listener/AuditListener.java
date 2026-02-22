package dev.java.advanced.jpa.entities.listener;

import dev.java.advanced.jpa.entities.AbstractAuditEntity;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

import java.time.LocalDateTime;

public class AuditListener {

    @PrePersist
    public void setCreatedOn(Object entity) {
        if (entity instanceof AbstractAuditEntity) {
            AbstractAuditEntity auditEntity = (AbstractAuditEntity) entity;
            auditEntity.setCreatedAt(LocalDateTime.now());
            // Hier Zugriff auf Jakarta Security
            auditEntity.setCreatedBy(getCurrentUser());
        }
    }

    @PreUpdate
    public void setUpdatedOn(Object entity) {
        if (entity instanceof AbstractAuditEntity) {
            AbstractAuditEntity auditEntity = (AbstractAuditEntity) entity;
            auditEntity.setUpdatedAt(LocalDateTime.now());
            // auditEntity.setUpdatedBy(getCurrentUser());
        }
    }

    private String getCurrentUser() {
        return "User";
    }
}
