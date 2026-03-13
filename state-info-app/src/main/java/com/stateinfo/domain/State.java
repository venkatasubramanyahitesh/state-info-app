package com.stateinfo.domain;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "states")
public class State {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "state_name")
    private String stateName;

    @OneToOne(mappedBy = "state")
    @JsonIgnore
    private StateDetails stateDetails;

    public Long getId() {
        return id;
    }

    public String getStateName() {
        return stateName;
    }

    public StateDetails getStateDetails() {
        return stateDetails;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setStateName(String stateName) {
        this.stateName = stateName;
    }

    public void setStateDetails(StateDetails stateDetails) {
        this.stateDetails = stateDetails;
    }
}