package com.stateinfo.repository;

import com.stateinfo.domain.StateDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StateDetailsRepository extends JpaRepository<StateDetails, Long> {
}