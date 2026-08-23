package com.devasthanam.devasthanam_backend.dto;


import jakarta.validation.constraints.NotBlank;


public class TempleDetailsRequestDTO {


    @NotBlank(message = "Description is required")
    private String description;


    private String history;

    private String architecture;

    private String mythology;

    private String rituals;

    private String significance;


    public String getDescription() {
        return description;
    }


    public void setDescription(String description) {
        this.description = description;
    }


    public String getHistory() {
        return history;
    }


    public void setHistory(String history) {
        this.history = history;
    }


    public String getArchitecture() {
        return architecture;
    }


    public void setArchitecture(String architecture) {
        this.architecture = architecture;
    }


    public String getMythology() {
        return mythology;
    }


    public void setMythology(String mythology) {
        this.mythology = mythology;
    }


    public String getRituals() {
        return rituals;
    }


    public void setRituals(String rituals) {
        this.rituals = rituals;
    }


    public String getSignificance() {
        return significance;
    }


    public void setSignificance(String significance) {
        this.significance = significance;
    }
}