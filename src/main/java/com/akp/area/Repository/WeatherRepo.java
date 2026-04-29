package com.akp.area.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.akp.area.Entity.Weather;

public interface WeatherRepo extends JpaRepository<Weather, Long>{

	Optional<Weather> findByCity(String city);

}
