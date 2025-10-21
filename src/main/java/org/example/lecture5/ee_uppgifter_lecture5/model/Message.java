package org.example.lecture5.ee_uppgifter_lecture5.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("messages")
public record Message(
        @Id Long id,
        String message,
        LocalDateTime createdAt,
        boolean pinned
) {}
