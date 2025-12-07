package com.st_rtp.st_rtp.services;

import com.st_rtp.st_rtp.entities.LineStatus;
import com.st_rtp.st_rtp.repositories.LineStatusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LineStatusService {

    @Autowired
    private LineStatusRepository repository;

    public void updateIncident(String lineId, String type) {
        LineStatus status = repository.findById(lineId)
                .orElse(new LineStatus());

        status.setLineId(lineId);
        status.setType(type);
        status.setStatus("incident");
        status.setDelay(null);
        status.setLastUpdate(LocalDateTime.now());

        repository.save(status);
    }

    public void updateDelay(String lineId, String type, int delay) {
        LineStatus status = repository.findById(lineId)
                .orElse(new LineStatus());

        status.setLineId(lineId);
        status.setType(type);
        status.setStatus("delayed");
        status.setDelay(delay);
        status.setLastUpdate(LocalDateTime.now());

        repository.save(status);
    }

    public List<LineStatus> getAll() {
        return repository.findAll();
    }
}
