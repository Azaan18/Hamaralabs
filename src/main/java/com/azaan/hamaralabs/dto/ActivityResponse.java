package com.azaan.hamaralabs.dto;

import java.time.LocalDateTime;

public class ActivityResponse {

    private Long id;

    private String title;

    private String introduction;

    private String goals;

    private String materials;

    private Long createdById;

    private String createdByName;

    private String instructions;

    private String observations;

    private String tips;

    private String extensions;

    private String resources;

    private String comments;

    private LocalDateTime assignedOn;

    public ActivityResponse() {
    }

    public ActivityResponse(Long id,
                            String title,
                            String introduction,
                            String goals,
                            String materials,
                            Long createdById,
                            String createdByName,
                            String instructions,
                            String observations,
                            String tips,
                            String extensions,
                            String resources,
                            String comments,
                            LocalDateTime assignedOn) {

        this.id = id;
        this.title = title;
        this.introduction = introduction;
        this.goals = goals;
        this.materials = materials;
        this.createdById = createdById;
        this.createdByName = createdByName;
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

    public Long getCreatedById() {
        return createdById;
    }

    public void setCreatedById(Long createdById) {
        this.createdById = createdById;
    }

    public String getCreatedByName() {
        return createdByName;
    }

    public void setCreatedByName(String createdByName) {
        this.createdByName = createdByName;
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