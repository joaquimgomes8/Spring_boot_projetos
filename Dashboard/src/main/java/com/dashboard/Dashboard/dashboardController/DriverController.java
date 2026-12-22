package com.dashboard.Dashboard.dashboardController;
import com.dashboard.Dashboard.dashboardModel.Driver;
import com.dashboard.Dashboard.dashboardService.DriverService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/driver")
@Validated
@CrossOrigin(origins = "*")
public class DriverController {
    private final DriverService driverService;

    public DriverController(DriverService driverService){
        this.driverService = driverService;
    }

    @GetMapping("/findall")
    public List<Driver> findAll(){
        return driverService.findAll();
    }
}
