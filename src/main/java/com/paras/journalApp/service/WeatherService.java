package com.paras.journalApp.service;

import com.paras.journalApp.api.response.WeatherResponse;
//import com.paras.journalApp.
import com.paras.journalApp.cache.AppCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class WeatherService {
    private static final String apikey = "d3841f69808d0fdd9d21d1f3e4df560e";

    private static final String endpoint = "http://api.weatherstack.com/current?access_key=d3841f69808d0fdd9d21d1f3e4df560e&query=CITY";

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private AppCache appCache;

    @Autowired
    private RedisService redisService;

    public WeatherResponse getWeather(String city){
        WeatherResponse weatherResponse = redisService.get("Weather_Of_" + city, WeatherResponse.class);
        if(weatherResponse!=null)return weatherResponse;
        String url = appCache.APP_CACHE.get("weather_api").replace("<city>", city).replace("<apiKey>", apikey);
        ResponseEntity<WeatherResponse> response = restTemplate.exchange(url, HttpMethod.GET, null, WeatherResponse.class);
        WeatherResponse body = response.getBody();
        if(body!=null)redisService.set("Weather_Of_" + city, body, 300L);
        return body;
    }
}
