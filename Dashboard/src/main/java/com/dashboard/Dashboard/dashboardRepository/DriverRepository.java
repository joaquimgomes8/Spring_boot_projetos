package com.dashboard.Dashboard.dashboardRepository;
import com.dashboard.Dashboard.dashboardModel.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {

}
