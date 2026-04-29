package com.akp.area.Dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WeatherDtos {

	private Long id;
	private String city;
	private String foreCast;
}
