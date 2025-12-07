package com.st_rtp.st_rtp.controllers;

import com.st_rtp.st_rtp.entities.LineStatus;
import com.st_rtp.st_rtp.services.LineStatusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lines")
public class LineStatusController {

    @Autowired
    private LineStatusService service;

    @GetMapping
    public List<LineStatus> getAll() {
        return service.getAll();
    }
}
