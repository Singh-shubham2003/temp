package com.cg.service;

import java.util.List;
import com.cg.entity.RouteSchedule;

public interface ScheduleService {

    List<RouteSchedule> getSchedules(String src, String dest);

}
