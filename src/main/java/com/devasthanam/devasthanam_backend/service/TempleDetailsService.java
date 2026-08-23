package com.devasthanam.devasthanam_backend.service;

import com.devasthanam.devasthanam_backend.entity.TempleDetails;
import com.devasthanam.devasthanam_backend.repository.TempleDetailsRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TempleDetailsService {


    @Autowired
    private TempleDetailsRepository repository;


    public List<TempleDetails> getAllTemples() {

        return repository.findAll();

    }


    public TempleDetails getTempleById(Long id){

        return repository.findById(id)
                .orElseThrow(() -> 
                new RuntimeException("Temple not found"));

    }


    public TempleDetails saveTemple(TempleDetails temple){

        return repository.save(temple);

    }

    public TempleDetails updateTemple(Long id, TempleDetails temple){

    TempleDetails existing = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Temple not found"));

    existing.setDescription(temple.getDescription());
    existing.setHistory(temple.getHistory());
    existing.setArchitecture(temple.getArchitecture());
    existing.setMythology(temple.getMythology());
    existing.setRituals(temple.getRituals());
    existing.setSignificance(temple.getSignificance());

    return repository.save(existing);
}


    public void deleteTemple(Long id){

        repository.deleteById(id);

    }

}