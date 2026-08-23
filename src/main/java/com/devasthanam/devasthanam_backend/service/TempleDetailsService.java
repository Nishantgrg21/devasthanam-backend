package com.devasthanam.devasthanam_backend.service;

import com.devasthanam.devasthanam_backend.dto.TempleDetailsRequestDTO;
import com.devasthanam.devasthanam_backend.entity.TempleDetails;
import com.devasthanam.devasthanam_backend.repository.TempleDetailsRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TempleDetailsService {


    @Autowired
    private TempleDetailsRepository repository;


    // Get All Temples
    public List<TempleDetails> getAllTemples(){

        return repository.findAll();

    }


    // Get Temple By ID
    public TempleDetails getTempleById(Long id){

        return repository.findById(id)
                .orElseThrow(() ->
                new RuntimeException("Temple not found"));

    }


    // Create Temple using DTO
 public TempleDetails saveTemple(TempleDetailsRequestDTO dto){

    TempleDetails temple = new TempleDetails();

    temple.setDescription(dto.getDescription());
    temple.setHistory(dto.getHistory());
    temple.setArchitecture(dto.getArchitecture());
    temple.setMythology(dto.getMythology());
    temple.setRituals(dto.getRituals());
    temple.setSignificance(dto.getSignificance());

    temple.setCreatedAt(LocalDateTime.now());
    temple.setUpdatedAt(LocalDateTime.now());

    return repository.save(temple);

}



    // Update Temple
// Update Temple
public TempleDetails updateTemple(Long id, TempleDetailsRequestDTO dto){

    TempleDetails existing = repository.findById(id)
            .orElseThrow(() ->
            new RuntimeException("Temple not found"));


    existing.setDescription(dto.getDescription());
    existing.setHistory(dto.getHistory());
    existing.setArchitecture(dto.getArchitecture());
    existing.setMythology(dto.getMythology());
    existing.setRituals(dto.getRituals());
    existing.setSignificance(dto.getSignificance());

    existing.setUpdatedAt(LocalDateTime.now());

    return repository.save(existing);

}


    // Delete Temple
    public void deleteTemple(Long id){

        TempleDetails existing = repository.findById(id)
                .orElseThrow(() ->
                new RuntimeException("Temple not found"));

        repository.delete(existing);

    }

}