package com.dashboard.Dashboard.dashboardService;
import com.dashboard.Dashboard.dashboardModel.Driver;
import com.dashboard.Dashboard.dashboardRepository.DriverRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class DriverService {
    private final DriverRepository driverRepository;

    public DriverService(DriverRepository driverRepository){
        this.driverRepository = driverRepository;
    }

    //FINDALL
    public List<Driver> findAll(){
        return driverRepository.findAll();
    }

    //FIND BY ID
    public Driver findById(Long id){
        return driverRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                        "ID não encontrado. ID: " + id
                        ));
    }


}
