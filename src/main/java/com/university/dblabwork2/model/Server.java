package com.university.dblabwork2.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

@Data
@Document(collection = "servers")
public class Server {
    @Id
    private String id;
    private String cpu;
    private int ram;
    private int storage;
    private int internetSpeedMbps;
    private String purpose;
}