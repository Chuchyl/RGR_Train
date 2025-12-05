package ua.railway;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ua.railway.exceptions.RailwaySystemException;
import ua.railway.models.Ticket;
import ua.railway.services.RailwaySystem;

import static org.junit.jupiter.api.Assertions.*;

class RailwaySystemTest {
    private RailwaySystem system;

    @BeforeEach
    void setUp() {
        system = RailwaySystem.getInstance();
    }

    @Test
    void testSingleton() {
        RailwaySystem s2 = RailwaySystem.getInstance();
        assertSame(system, s2);
    }

    @Test
    void testStudentDiscount() throws RailwaySystemException {
        Ticket t = system.buyTicket("IC705", "Student", "Doc", true);
        // Base 800 * 0.5 = 400
        assertTrue(t.toString().contains("Price=400.0"));
    }
}