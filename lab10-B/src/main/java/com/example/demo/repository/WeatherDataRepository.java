package com.example.demo.repository;

import com.example.demo.entity.Location;
import com.example.demo.entity.WeatherData;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;

import java.time.Instant;

@Repository
@RepositoryRestResource(collectionResourceRel = "weatherData", path = "weather-data")
public interface WeatherDataRepository extends JpaRepository<WeatherData, Long> {

    Page<WeatherData> findByTimestampGreaterThanEqualAndLocation(Instant timestamp, Location location, Pageable pageable);

    Page<WeatherData> findByLocation(Location location, Pageable pageable);
}
