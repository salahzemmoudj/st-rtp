package com.st_rtp.st_rtp.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "line_status")
public class LineStatus {
    @Id
    @Column(name = "line_id")
    private String lineId;  // "1", "13", "A", "63"

    @Column(nullable = false)
    private String type; // "metro", "bus", "rer"

    @Column(nullable = false)
    private String status; // "normal", "incident", "delayed"

    private Integer delay; // minutes de retard (optionnel)

    @Column(name = "last_update")
    private LocalDateTime lastUpdate;
}
