package com.akp.area.Service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.akp.area.Dtos.WeatherDtos;
import com.akp.area.Entity.Weather;
import com.akp.area.Repository.WeatherRepo;

@Service
public class weatherService {
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private WeatherRepo weatherRepo;
	
	public WeatherDtos addWeather(WeatherDtos dtos) {
		
		Weather weather=modelMapper.map(dtos, Weather.class);
		Weather savedWeather=weatherRepo.save(weather);
		return modelMapper.map(savedWeather, WeatherDtos.class);
	}
	
	@Cacheable(value = "weatherCache" ,key ="#city")
	public String getWeather(String city) {
		Weather weather=weatherRepo.findByCity(city).orElseThrow(
				()-> new RuntimeException(String.format("City Not Found", city)));
		return weather.getForeCast();
	}

}
