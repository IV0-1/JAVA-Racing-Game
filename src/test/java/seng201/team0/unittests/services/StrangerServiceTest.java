package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.services.StrangerService;
import seng201.team0.services.WeatherService;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Test class for Stragner Service
 */
public class StrangerServiceTest {
    private StrangerService strangerService;

    @BeforeEach
    void setUpTest(){
        strangerService = new StrangerService();
    }

    @Test
    void testCheckForHighWeatherMultiplier(){
        boolean result = strangerService.pickedUpStranger(100);
        assertTrue(result);
    }

    @Test
    void testCheckForZeroWeatherMultiplier(){
        boolean result = strangerService.pickedUpStranger(0);
        assertFalse(result);
    }
}
