package com.akp.area.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.akp.area.Dtos.WeatherDtos;
import com.akp.area.Service.weatherService;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

	@Autowired
	private weatherService weatherService;
	
	@PostMapping("/add")
	public ResponseEntity<WeatherDtos> addWeather(@RequestBody WeatherDtos weatherDto){
		return new ResponseEntity<WeatherDtos>(weatherService.addWeather(weatherDto),HttpStatus.CREATED);
	}

	
	@GetMapping("/getWeather/{city}")
	public ResponseEntity<String> getWeather(@PathVariable String city){
		return new ResponseEntity<String>(weatherService.getWeather(city),HttpStatus.OK);
	}
	
}
