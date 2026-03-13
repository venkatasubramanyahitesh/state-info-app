package com.stateinfo.controller;

import com.stateinfo.domain.StateDetails;
import com.stateinfo.dto.StateNameDto;
import com.stateinfo.service.StateService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/states")
public class StateController {

    private final StateService stateService;

    public StateController(StateService stateService) {
        this.stateService = stateService;
    }

    // API 1 — Get all state names
    @GetMapping
    public List<StateNameDto> getAllStates() {
        return stateService.getAllStates();
    }

    // API 2 — Get state details by id
    @GetMapping("/{id}")
    public StateDetails getStateDetails(@PathVariable Long id) {
        return stateService.getStateDetails(id);
    }
}