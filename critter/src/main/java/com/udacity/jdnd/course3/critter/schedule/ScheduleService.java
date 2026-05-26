package com.udacity.jdnd.course3.critter.schedule;

import com.udacity.jdnd.course3.critter.pet.PetRepository;
import com.udacity.jdnd.course3.critter.user.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
public class ScheduleService {

    @Autowired
    private ScheduleRepository scheduleRepository;
    @Autowired
    private PetRepository petRepository;

    public ScheduleDTO createSchedule(ScheduleDTO scheduleDTO) {
        scheduleRepository.save(scheduleDTO);
        return scheduleDTO;
    }

    public List<ScheduleDTO> getAllSchedules() {

        List<ScheduleDTO> scheduleDTOS = scheduleRepository.findAll();
        return scheduleDTOS;
    }

    public List<ScheduleDTO> findScheduleByEmployeeId(long id) {
        List<ScheduleDTO> scheduleDTOS = getAllSchedules();
        scheduleDTOS.removeIf(scheduleDTO -> !scheduleDTO.getEmployeeIds().contains(id));
        return scheduleDTOS;
    }
    public List<ScheduleDTO> findScheduleByPetId(long id) {
        List<ScheduleDTO> scheduleDTOS = getAllSchedules();
        scheduleDTOS.removeIf(scheduleDTO -> !scheduleDTO.getPetIds().contains(id));
        return scheduleDTOS;
    }
    public List<ScheduleDTO> findScheduleByCustomerId(long id) {
        List<ScheduleDTO> scheduleDTOS = getAllSchedules();
        List<ScheduleDTO> result = new ArrayList<>();
        for (ScheduleDTO scheduleDTO : scheduleDTOS) {
            boolean isSchedule = false;
            List<Long> petIds = scheduleDTO.getPetIds();
            for (Long petId : petIds) {
                isSchedule = petRepository.findById(petId).isPresent()? petRepository.findById(petId).get().getOwnerId()==id: false;
                if(isSchedule){
                  break;
                }
            }
            if(isSchedule){
                result.add(scheduleDTO);
            }
        }
        return result;
    }
}
