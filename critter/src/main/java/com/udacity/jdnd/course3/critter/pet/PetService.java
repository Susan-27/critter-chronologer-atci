package com.udacity.jdnd.course3.critter.pet;

import com.udacity.jdnd.course3.critter.user.CustomerDTO;
import com.udacity.jdnd.course3.critter.user.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PetService {
    @Autowired
    PetRepository petRepository;

    @Autowired
    CustomerRepository customerRepository;

    public PetDTO addPet(PetDTO petDTO){
        try{
            PetDTO newPetDTO = new PetDTO();
            newPetDTO.setName(petDTO.getName());
            newPetDTO.setOwnerId(petDTO.getOwnerId());
            newPetDTO.setBirthDate(petDTO.getBirthDate());
            newPetDTO.setId(petDTO.getId());
            newPetDTO.setType(petDTO.getType());
            newPetDTO.setNotes(petDTO.getNotes());
            petRepository.save(newPetDTO);
            CustomerDTO  customerDTO = customerRepository.findById(petDTO.getOwnerId()).isPresent()?customerRepository.findById(petDTO.getOwnerId()).get():null;
            if(customerDTO.getPetIds()==null){
                ArrayList<Long> petIds = new ArrayList<>();
                petIds.add(newPetDTO.getId());
                customerDTO.setPetIds(petIds);
            }
            else{
                customerDTO.getPetIds().add(newPetDTO.getId());
            }
            customerRepository.save(customerDTO);
            return newPetDTO;
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }

    }

    public PetDTO getPetById(long petId){
        Optional<PetDTO> pet = petRepository.findById(petId);
        return pet.isPresent()?pet.get():null ;
    }

    public List<PetDTO> getPetsByOwner(long ownerId){
        try{
            List<PetDTO> pets = petRepository.getAllByOwnerId(ownerId);
            return pets;
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }
}
