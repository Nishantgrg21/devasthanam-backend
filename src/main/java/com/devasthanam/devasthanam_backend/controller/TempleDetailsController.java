package com.devasthanam.devasthanam_backend.controller;


import com.devasthanam.devasthanam_backend.dto.TempleDetailsRequestDTO;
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



    // Get All Temples
    @GetMapping
    public List<TempleDetails> getAllTemples() {

        return service.getAllTemples();

    }



    // Get Temple By ID
    @GetMapping("/{id}")
    public TempleDetails getTempleById(
            @PathVariable Long id){

        return service.getTempleById(id);

    }



    // Add New Temple
    @PostMapping
public TempleDetails createTemple(
        @RequestBody TempleDetailsRequestDTO dto){

    return service.saveTemple(dto);

}



    // Update Temple
    @PutMapping("/{id}")
 public TempleDetails updateTemple(
        @PathVariable Long id,
        @RequestBody TempleDetailsRequestDTO dto){

    return service.updateTemple(id, dto);

}



    // Delete Temple
    @DeleteMapping("/{id}")
    public String deleteTemple(
            @PathVariable Long id){

        service.deleteTemple(id);

        return "Temple deleted successfully";

    }


}