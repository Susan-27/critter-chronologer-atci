package com.udacity.jdnd.course3.critter.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.util.Collections;
import java.util.List;
import java.util.Set;

@Service
public class EmployeeService {
    @Autowired
    EmployeeRepository employeeRepository;

    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO){
        employeeRepository.save(employeeDTO);
        return employeeDTO;
    }

    public EmployeeDTO getEmployeebyId(long employeeId){
        return employeeRepository.findById(employeeId).isPresent()?employeeRepository.findById(employeeId).get():null;
    }

    public List<EmployeeDTO> findEmployeesForService(EmployeeRequestDTO employeeRequestDTO){
        List<EmployeeDTO> employeeDTOList = employeeRepository.findAll();
        employeeDTOList.removeIf(employeeDTO -> !employeeDTO.getSkills().containsAll(employeeRequestDTO.getSkills()) || !employeeDTO.getDaysAvailable().contains(employeeRequestDTO.getDate().getDayOfWeek()));
        return employeeDTOList;
    }

    public void setEmployeeAvailability(Set<DayOfWeek> daysAvailable, long employeeId){
        EmployeeDTO employeeDTO = getEmployeebyId(employeeId);
        if(employeeDTO != null){
            employeeDTO.setDaysAvailable(daysAvailable);
            employeeRepository.save(employeeDTO);
        }
    }
}
