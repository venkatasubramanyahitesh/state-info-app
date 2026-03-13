package com.stateinfo.service;

import com.stateinfo.domain.StateDetails;
import com.stateinfo.dto.StateNameDto;

import java.util.List;

public interface StateService {

    List<StateNameDto> getAllStates();

    StateDetails getStateDetails(Long id);
}