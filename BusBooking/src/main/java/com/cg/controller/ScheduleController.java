package com.cg.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.cg.entity.RouteSchedule;
import com.cg.repository.ScheduleRepository;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class ScheduleController {

    @Autowired
    private ScheduleRepository scheduleRepo;

    @GetMapping("/schedules")
    public List<RouteSchedule> getSchedules(
            @RequestParam(required = false) String src,
            @RequestParam(required = false) String dest) {

        if (src != null && dest != null) {
            return scheduleRepo.findByRouteSrcAndRouteDest(src, dest);
        } 
        else if (src != null) {
            return scheduleRepo.findByRouteSrc(src);
        } 
        else if (dest != null) {
            return scheduleRepo.findByRouteDest(dest);
        } 
        else {
            return scheduleRepo.findAll();
        }
    }
} 