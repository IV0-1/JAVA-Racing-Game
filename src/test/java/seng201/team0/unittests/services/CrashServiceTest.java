package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Car;
import seng201.team0.services.CrashService;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * JUnit Tests for CrashService class.
 */
public class CrashServiceTest {


    private Car reliableCar;
    private Car unreliableCar;
    private CrashService crashService;

    /**
     * Set up test for Crash Service with a 100 Percent reliable car and 0 reliability car.
     */
    @BeforeEach
    void setUpTest(){
        reliableCar = new Car("Test car", 100, 100, 100, 100, 100, "/images/sorts_car.png");
        unreliableCar = new Car("Test car", 100, 100, 0, 100, 100, "/images/sorts_car.png");
    }

    /**
     * Test for 100 Reliability Car. Should always be false
     */
    @Test
    void testCheckForReliableCar() {
        crashService = new CrashService(reliableCar);
        boolean result = crashService.checkForCrash(1.0);
        assertFalse(result);
    }

    /**
     * Test for 0 Reliability Car. Should always be true
     */
    @Test
    void testCheckForUnreliableCar() {
        crashService = new CrashService(unreliableCar);
        boolean result = crashService.checkForCrash(1.0);
        assertTrue(result);
    }
}
