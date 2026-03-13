package com.stateinfo.service;

import com.stateinfo.domain.State;
import com.stateinfo.domain.StateDetails;
import com.stateinfo.dto.StateNameDto;
import com.stateinfo.exception.ResourceNotFoundException;
import com.stateinfo.repository.StateDetailsRepository;
import com.stateinfo.repository.StateRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StateServiceImpl implements StateService {

    private final StateRepository stateRepository;
    private final StateDetailsRepository stateDetailsRepository;

    public StateServiceImpl(StateRepository stateRepository,
                            StateDetailsRepository stateDetailsRepository) {
        this.stateRepository = stateRepository;
        this.stateDetailsRepository = stateDetailsRepository;
    }

    @Override
    public List<StateNameDto> getAllStates() {

        List<State> states = stateRepository.findAll();

        return states.stream()
                .map(state -> new StateNameDto(state.getId(), state.getStateName()))
                .collect(Collectors.toList());
    }

    @Override
    public StateDetails getStateDetails(Long id) {

        State state = stateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("State not found"));

        return state.getStateDetails();
    }
}