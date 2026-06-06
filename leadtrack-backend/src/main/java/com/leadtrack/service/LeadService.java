package com.leadtrack.service;

import com.leadtrack.model.Lead;
import com.leadtrack.model.LeadDTO;
import com.leadtrack.model.LeadStatus;
import com.leadtrack.repository.LeadRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LeadService {

    private final LeadRepository leadRepository;

    // ── CREATE ──────────────────────────────────────────────────────────
    public LeadDTO createLead(LeadDTO dto) {
        Lead lead = Lead.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .source(dto.getSource())
                .status(dto.getStatus() != null ? dto.getStatus() : LeadStatus.NEW)
                .notes(dto.getNotes())
                .build();

        Lead saved = leadRepository.save(lead);
        return toDTO(saved);
    }

    // ── READ ALL ─────────────────────────────────────────────────────────
    public List<LeadDTO> getAllLeads() {
        return leadRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // ── READ ONE ─────────────────────────────────────────────────────────
    public LeadDTO getLeadById(Long id) {
        Lead lead = leadRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Lead not found with id: " + id));
        return toDTO(lead);
    }

    // ── UPDATE (full) ────────────────────────────────────────────────────
    public LeadDTO updateLead(Long id, LeadDTO dto) {
        Lead lead = leadRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Lead not found with id: " + id));

        lead.setName(dto.getName());
        lead.setEmail(dto.getEmail());
        lead.setSource(dto.getSource());
        if (dto.getStatus() != null) lead.setStatus(dto.getStatus());
        lead.setNotes(dto.getNotes());

        return toDTO(leadRepository.save(lead));
    }

    // ── UPDATE STATUS ONLY ───────────────────────────────────────────────
    public LeadDTO updateStatus(Long id, LeadStatus newStatus) {
        Lead lead = leadRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Lead not found with id: " + id));
        lead.setStatus(newStatus);
        return toDTO(leadRepository.save(lead));
    }

    // ── ADD / UPDATE NOTES ───────────────────────────────────────────────
    public LeadDTO updateNotes(Long id, String notes) {
        Lead lead = leadRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Lead not found with id: " + id));
        lead.setNotes(notes);
        return toDTO(leadRepository.save(lead));
    }

    // ── DELETE ───────────────────────────────────────────────────────────
    public void deleteLead(Long id) {
        if (!leadRepository.existsById(id)) {
            throw new EntityNotFoundException("Lead not found with id: " + id);
        }
        leadRepository.deleteById(id);
    }

    // ── STATS ────────────────────────────────────────────────────────────
    public Map<String, Long> getStats() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("total",     leadRepository.count());
        stats.put("new",       leadRepository.countByStatus(LeadStatus.NEW));
        stats.put("contacted", leadRepository.countByStatus(LeadStatus.CONTACTED));
        stats.put("converted", leadRepository.countByStatus(LeadStatus.CONVERTED));
        return stats;
    }

    // ── MAPPER ───────────────────────────────────────────────────────────
    private LeadDTO toDTO(Lead lead) {
        return LeadDTO.builder()
                .id(lead.getId())
                .name(lead.getName())
                .email(lead.getEmail())
                .source(lead.getSource())
                .status(lead.getStatus())
                .notes(lead.getNotes())
                .createdAt(lead.getCreatedAt())
                .updatedAt(lead.getUpdatedAt())
                .build();
    }
}
