package com.stateinfo.dto;

public class StateNameDto {

    private Long id;
    private String stateName;

    public StateNameDto(Long id, String stateName) {
        this.id = id;
        this.stateName = stateName;
    }

    public Long getId() {
        return id;
    }

    public String getStateName() {
        return stateName;
    }
}