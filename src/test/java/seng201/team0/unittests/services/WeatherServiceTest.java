package seng201.team0.unittests.services;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.services.WeatherService;

import static org.junit.jupiter.api.Assertions.*;

public class WeatherServiceTest {

    private WeatherService weatherService;

    @BeforeEach
    void setUpTest(){
        weatherService = new WeatherService();
    }

    @Test
    void testCheckForHighWeatherMultiplier(){
        boolean result = weatherService.weatherBad(100);
        assertTrue(result);
    }

    @Test
    void testCheckForZeroWeatherMultiplier(){
        boolean result = weatherService.weatherBad(0);
        assertFalse(result);
    }
}
