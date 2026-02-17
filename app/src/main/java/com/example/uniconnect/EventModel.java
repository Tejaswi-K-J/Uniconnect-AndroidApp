package com.example.uniconnect;

public class EventModel {

    private String id;
    private String title;
    private String description;
    private String date;
    private String organizerId;

    public EventModel() {}

    public EventModel(String id, String title, String description, String date, String organizerId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.date = date;
        this.organizerId = organizerId;
    }

    // Getters & Setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getOrganizerId() {
        return organizerId;
    }

    public void setOrganizerId(String organizerId) {
        this.organizerId = organizerId;
    }
}
