package com.dashboard.Dashboard.dashboardModel;

import jakarta.persistence.*;

@Entity
@Table(name = "driver")
public class Driver {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    public Driver(){}

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

}
