package com.st_rtp.st_rtp.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "line_status")
public class LineStatus {

    @Id
    private String lineId; // ex: "1", "13", "A", "63"
    private String type;   // "metro", "bus", "rer"
    private String status; // "normal", "incident", "delayed"
    private Integer delay; // minutes de retard (optionnel)
    private LocalDateTime lastUpdate;
}
