package com.devasthanam.devasthanam_backend.repository;

import com.devasthanam.devasthanam_backend.entity.TempleDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TempleDetailsRepository extends JpaRepository<TempleDetails, Long> {

}