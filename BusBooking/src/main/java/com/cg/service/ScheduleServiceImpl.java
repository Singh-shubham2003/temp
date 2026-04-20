package com.cg.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.entity.RouteSchedule;
import com.cg.repository.ScheduleRepository;

@Service
public class ScheduleServiceImpl implements ScheduleService {

    @Autowired
    private ScheduleRepository scheduleRepository;

    @Override
    public List<RouteSchedule> getSchedules(String src, String dest) {

        if (src != null && dest != null) {
            return scheduleRepository.findByRouteSrcAndRouteDest(src, dest);
        } 
        else if (src != null) {
            return scheduleRepository.findByRouteSrc(src);
        } 
        else if (dest != null) {
            return scheduleRepository.findByRouteDest(dest);
        } 
        else {
            return scheduleRepository.findAll();
        }
    }
}
