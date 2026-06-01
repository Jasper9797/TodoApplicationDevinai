package com.example.todo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class TodoRequest {

    @Schema(description = "Title of the todo item", example = "Buy groceries")
    @NotBlank(message = "title must not be blank")
    @Size(max = 255, message = "title must be at most 255 characters")
    private String title;

    @Schema(description = "Optional details about the todo item", example = "Milk, eggs, bread")
    @Size(max = 2000, message = "description must be at most 2000 characters")
    private String description;

    @Schema(description = "Whether the todo item is completed", example = "false")
    private boolean completed;

    public TodoRequest() {
    }

    public TodoRequest(String title, String description, boolean completed) {
        this.title = title;
        this.description = description;
        this.completed = completed;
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

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
