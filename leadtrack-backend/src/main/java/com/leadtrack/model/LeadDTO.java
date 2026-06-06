package com.leadtrack.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Data Transfer Object — used for both incoming requests and outgoing responses.
 * Keeps the API layer clean and decoupled from the entity.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeadDTO {

    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Must be a valid email address")
    private String email;

    @NotBlank(message = "Source is required")
    private String source;

    private LeadStatus status;   // null = defaults to NEW in service

    private String notes;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
