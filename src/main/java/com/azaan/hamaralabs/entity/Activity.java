package com.azaan.hamaralabs.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "activities")
public class Activity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "introduction", nullable = false, columnDefinition = "TEXT")
    private String introduction;

    @Column(name = "goals", nullable = false, columnDefinition = "TEXT")
    private String goals;

    @Column(name = "materials", columnDefinition = "TEXT")
    private String materials;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "createdby", nullable = false)
    private User createdBy;

    @Column(name = "instructions", columnDefinition = "TEXT")
    private String instructions;

    @Column(name = "observations", columnDefinition = "TEXT")
    private String observations;

    @Column(name = "tips", columnDefinition = "TEXT")
    private String tips;

    @Column(name = "extensions", columnDefinition = "TEXT")
    private String extensions;

    @Column(name = "resources", columnDefinition = "TEXT")
    private String resources;

    @Column(name = "comments", columnDefinition = "TEXT")
    private String comments;

    @Column(name = "assignedon", insertable = false, updatable = false)
    private LocalDateTime assignedOn;

    public Activity() {
    }

    public Activity(Long id, String title, String introduction,
            String goals, String materials, User createdBy,
            String instructions, String observations,
            String tips, String extensions,
            String resources, String comments,
            LocalDateTime assignedOn) {

        this.id = id;
        this.title = title;
        this.introduction = introduction;
        this.goals = goals;
        this.materials = materials;
        this.createdBy = createdBy;
        this.instructions = instructions;
        this.observations = observations;
        this.tips = tips;
        this.extensions = extensions;
        this.resources = resources;
        this.comments = comments;
        this.assignedOn = assignedOn;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIntroduction() {
        return introduction;
    }

    public void setIntroduction(String introduction) {
        this.introduction = introduction;
    }

    public String getGoals() {
        return goals;
    }

    public void setGoals(String goals) {
        this.goals = goals;
    }

    public String getMaterials() {
        return materials;
    }

    public void setMaterials(String materials) {
        this.materials = materials;
    }

    public User getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(User createdBy) {
        this.createdBy = createdBy;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }

    public String getTips() {
        return tips;
    }

    public void setTips(String tips) {
        this.tips = tips;
    }

    public String getExtensions() {
        return extensions;
    }

    public void setExtensions(String extensions) {
        this.extensions = extensions;
    }

    public String getResources() {
        return resources;
    }

    public void setResources(String resources) {
        this.resources = resources;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public LocalDateTime getAssignedOn() {
        return assignedOn;
    }

    public void setAssignedOn(LocalDateTime assignedOn) {
        this.assignedOn = assignedOn;
    }
}