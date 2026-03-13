package com.stateinfo.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "state_details")
public class StateDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String capital;

    private Long population;

    private Double area;

    private String summary;

    @OneToOne
    @JoinColumn(name = "state_id")
    private State state;

    public Long getId() {
        return id;
    }

    public String getCapital() {
        return capital;
    }

    public Long getPopulation() {
        return population;
    }

    public Double getArea() {
        return area;
    }

    public String getSummary() {
        return summary;
    }

    public State getState() {
        return state;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCapital(String capital) {
        this.capital = capital;
    }

    public void setPopulation(Long population) {
        this.population = population;
    }

    public void setArea(Double area) {
        this.area = area;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public void setState(State state) {
        this.state = state;
    }
}