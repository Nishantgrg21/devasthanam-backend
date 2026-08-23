package com.devasthanam.devasthanam_backend.controller;

import com.devasthanam.devasthanam_backend.entity.TempleDetails;
import com.devasthanam.devasthanam_backend.service.TempleDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/temples")
@CrossOrigin(origins = "*")
public class TempleDetailsController {

    @Autowired
    private TempleDetailsService service;


    @GetMapping
    public List<TempleDetails> getAllTemples() {

        return service.getAllTemples();

    }


//Get Temple By ID
    @GetMapping("/{id}")
public TempleDetails getTempleById(
        @PathVariable Long id){

    return service.getTempleById(id);

}


//Add New Temple
@PostMapping
public TempleDetails createTemple(
        @RequestBody TempleDetails temple){

    return service.saveTemple(temple);

}

//Update Temple
@PutMapping("/{id}")
public TempleDetails updateTemple(
        @PathVariable Long id,
        @RequestBody TempleDetails temple){

    return service.updateTemple(id, temple);

}


//Delete Temple
@DeleteMapping("/{id}")
public String deleteTemple(
        @PathVariable Long id){

    service.deleteTemple(id);

    return "Temple deleted successfully";

}


}