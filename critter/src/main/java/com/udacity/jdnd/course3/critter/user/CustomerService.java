package com.udacity.jdnd.course3.critter.user;
import com.udacity.jdnd.course3.critter.pet.PetDTO;
import com.udacity.jdnd.course3.critter.pet.PetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    PetRepository petRepository;

    public CustomerDTO createCustomer(CustomerDTO customerDTO){
        customerRepository.save(customerDTO);
        return customerDTO;
    }

    public List<CustomerDTO> getAllCustomers(){
        List<CustomerDTO> Customers = customerRepository.findAll();
        return Customers;
    }

    public CustomerDTO getCustomerById(long id){
        CustomerDTO customerDTO = customerRepository.findById(id).isPresent()?customerRepository.findById(id).get():null;
        return customerDTO;
    }

    public CustomerDTO getCustomerByPetId(long petId) {
        PetDTO pet = petRepository.findById(petId).orElse(null);
        if (pet == null) {
            return null;
        }
        return customerRepository.findById(pet.getOwnerId()).orElse(null);
    }
}
