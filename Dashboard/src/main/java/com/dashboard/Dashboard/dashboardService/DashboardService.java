package com.dashboard.Dashboard.dashboardService;
import com.dashboard.Dashboard.dashboardModel.Driver;
import com.dashboard.Dashboard.dashboardRepository.DashboardRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class DashboardService {
    private final DashboardRepository dashboardRepository;

    public DashboardService(DashboardRepository dashboardRepository){
        this.dashboardRepository = dashboardRepository;
    }

    public Driver findById(Long id){
        return dashboardRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                        "ID não encontrado. ID: " + id
                        ));
    }
}
