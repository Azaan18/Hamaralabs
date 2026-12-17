package com.azaan.hamaralabs.dto;

public class ActivityRequest {

    private String title;

    private String introduction;

    private String goals;

    private String materials;

    private Long createdById;

    private String instructions;

    private String observations;

    private String tips;

    private String extensions;

    private String resources;

    private String comments;

    public ActivityRequest() {
    }

    public ActivityRequest(String title,
                           String introduction,
                           String goals,
                           String materials,
                           Long createdById,
                           String instructions,
                           String observations,
                           String tips,
                           String extensions,
                           String resources,
                           String comments) {

        this.title = title;
        this.introduction = introduction;
        this.goals = goals;
        this.materials = materials;
        this.createdById = createdById;
        this.instructions = instructions;
        this.observations = observations;
        this.tips = tips;
        this.extensions = extensions;
        this.resources = resources;
        this.comments = comments;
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
}