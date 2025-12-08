package com.example.demo.repository;

import com.example.demo.entity.Location;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RepositoryRestResource(collectionResourceRel = "locations", path = "locations")
public interface LocationRepository extends JpaRepository<Location, Long> {

    Page<Location> findByNameContainingIgnoreCase(String name, Pageable pageable);

    List<Location> findByNameContainingIgnoreCase(String name);

    Optional<Location> findByName(String name);
}
