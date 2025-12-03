package com.university.dblabwork2.controller;

import com.university.dblabwork2.model.Server;
import com.university.dblabwork2.services.ServerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/servers")
public class ServerController {

    private final ServerService service;

    public ServerController(ServerService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public Server create(@RequestBody Server server) {
        return service.createServer(server);
    }

    @GetMapping("/all")
    public List<Server> all() {
        return service.getAllServers();
    }

    @GetMapping("/purpose/{purpose}")
    public List<Server> byPurpose(@PathVariable String purpose) {
        return service.getServersByPurpose(purpose);
    }

    @GetMapping("/fast")
    public List<Server> fastServers(@RequestParam String processor, @RequestParam double minSpeed) {
        return service.getFastServers(processor, minSpeed);
    }
}
