package com.udacity.jdnd.course3.critter.pet;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PetRepository  extends JpaRepository<PetDTO, Long> {
    List<PetDTO> getAllByOwnerId(Long ownerId);

}
