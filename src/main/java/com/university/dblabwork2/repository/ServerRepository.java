package com.university.dblabwork2.repository;

import com.university.dblabwork2.model.Server;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import java.util.List;

public interface ServerRepository extends MongoRepository<Server, String> {

    List<Server> findByPurpose(String purpose);

    List<Server> findByRamGreaterThan(int ram);


    @Query("{'processor': ?0, 'internetSpeed': {$gt: ?1}}")
    List<Server> findFastServersByProcessor(String processor, double minSpeed);
}

