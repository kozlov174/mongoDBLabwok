package com.university.dblabwork2.services;

import com.university.dblabwork2.model.Server;
import com.university.dblabwork2.repository.ServerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServerService {

    private final ServerRepository repository;

    public ServerService(ServerRepository repository) {
        this.repository = repository;
    }

    public Server createServer(Server server) {
        return repository.save(server);
    }

    public List<Server> getAllServers() {
        return repository.findAll();
    }

    public List<Server> getServersByPurpose(String purpose) {
        return repository.findByPurpose(purpose);
    }

    public List<Server> getFastServers(String processor, double minSpeed) {
        return repository.findFastServersByProcessor(processor, minSpeed);
    }
}
