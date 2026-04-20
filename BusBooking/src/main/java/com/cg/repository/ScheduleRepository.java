package com.cg.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.cg.entity.RouteSchedule;

public interface ScheduleRepository extends JpaRepository<RouteSchedule, Integer> {

    // By Source
    List<RouteSchedule> findByRouteSrc(String src);

    // By Destination
    List<RouteSchedule> findByRouteDest(String dest);

    // By Source AND Destination
    List<RouteSchedule> findByRouteSrcAndRouteDest(String src, String dest);
}