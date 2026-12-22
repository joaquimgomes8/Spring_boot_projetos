package com.dashboard.Dashboard.dashboardModel;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_dashboard")
public class Dashboard {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

}
