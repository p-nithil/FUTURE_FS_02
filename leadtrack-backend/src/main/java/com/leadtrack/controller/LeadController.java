package com.leadtrack.controller;

import com.leadtrack.model.LeadDTO;
import com.leadtrack.model.LeadStatus;
import com.leadtrack.service.LeadService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller — exposes all CRUD endpoints for Lead management.
 *
 * Base URL: http://localhost:8080/api/leads
 */
@RestController
@RequestMapping("/api/leads")
@CrossOrigin(origins = "*")   // Allow frontend (file:// or localhost) to call this API
@RequiredArgsConstructor
public class LeadController {

    private final LeadService leadService;

    // ── POST /api/leads ──────────────────────────────────────────────────
    // Create a new lead
    @PostMapping
    public ResponseEntity<LeadDTO> createLead(@Valid @RequestBody LeadDTO dto) {
        LeadDTO created = leadService.createLead(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // ── GET /api/leads ───────────────────────────────────────────────────
    // Get all leads
    @GetMapping
    public ResponseEntity<List<LeadDTO>> getAllLeads() {
        return ResponseEntity.ok(leadService.getAllLeads());
    }

    // ── GET /api/leads/{id} ──────────────────────────────────────────────
    // Get a single lead by ID
    @GetMapping("/{id}")
    public ResponseEntity<LeadDTO> getLeadById(@PathVariable Long id) {
        return ResponseEntity.ok(leadService.getLeadById(id));
    }

    // ── PUT /api/leads/{id} ──────────────────────────────────────────────
    // Update a lead (full update)
    @PutMapping("/{id}")
    public ResponseEntity<LeadDTO> updateLead(
            @PathVariable Long id,
            @Valid @RequestBody LeadDTO dto) {
        return ResponseEntity.ok(leadService.updateLead(id, dto));
    }

    // ── PATCH /api/leads/{id}/status ─────────────────────────────────────
    // Update status only — body: { "status": "CONTACTED" }
    @PatchMapping("/{id}/status")
    public ResponseEntity<LeadDTO> updateStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {

        LeadStatus newStatus = LeadStatus.valueOf(body.get("status").toUpperCase());
        return ResponseEntity.ok(leadService.updateStatus(id, newStatus));
    }

    // ── PATCH /api/leads/{id}/notes ──────────────────────────────────────
    // Add/update notes — body: { "notes": "Called today, follow up Friday" }
    @PatchMapping("/{id}/notes")
    public ResponseEntity<LeadDTO> updateNotes(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {

        return ResponseEntity.ok(leadService.updateNotes(id, body.get("notes")));
    }

    // ── DELETE /api/leads/{id} ───────────────────────────────────────────
    // Delete a lead
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLead(@PathVariable Long id) {
        leadService.deleteLead(id);
        return ResponseEntity.noContent().build();
    }

    // ── GET /api/leads/stats ─────────────────────────────────────────────
    // Dashboard counts: total, new, contacted, converted
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Long>> getStats() {
        return ResponseEntity.ok(leadService.getStats());
    }
}
