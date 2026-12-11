package time;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TimeTest {

    @Test
    public void testGetTotalSecondsGood() {
        assertEquals(18305, Time.getTotalSeconds("05:05:05"));
    }

    @Test
    public void testGetTotalSecondsBad() {
        assertThrows(StringIndexOutOfBoundsException.class,
            () -> Time.getTotalSeconds("10:00"));
    }

    @Test
    public void testGetTotalSecondsBoundary() {
        assertEquals(0, Time.getTotalSeconds("00:00:00"));
        assertEquals(86399, Time.getTotalSeconds("23:59:59"));
    }

    @Test
    public void testGetSecondsGood() {
        assertEquals(25, Time.getSeconds("10:20:25"));
    }

    @Test
    public void testGetSecondsBad() {
        assertThrows(NumberFormatException.class,
            () -> Time.getSeconds("10:20:AB"));
    }

    @Test
    public void testGetSecondsBoundary() {
        assertEquals(0, Time.getSeconds("10:20:00"));
        assertEquals(59, Time.getSeconds("10:20:59"));
    }

    @Test
    public void testGetTotalMinutesGood() {
        assertEquals(30, Time.getTotalMinutes("10:30:20"));
    }

    @Test
    public void testGetTotalMinutesBad() {
        assertThrows(NumberFormatException.class,
            () -> Time.getTotalMinutes("10:AB:20"));
    }

    @Test
    public void testGetTotalMinutesBoundary() {
        assertEquals(0, Time.getTotalMinutes("10:00:20"));
        assertEquals(59, Time.getTotalMinutes("10:59:20"));
    }

    @Test
    public void testGetTotalHoursGood() {
        assertEquals(10, Time.getTotalHours("10:30:20"));
    }

    @Test
    public void testGetTotalHoursBad() {
        assertThrows(NumberFormatException.class,
            () -> Time.getTotalHours("AB:30:20"));
    }

    @Test
    public void testGetTotalHoursBoundary() {
        assertEquals(0, Time.getTotalHours("00:30:20"));
        assertEquals(23, Time.getTotalHours("23:30:20"));
    }

    @Test
    public void testGetMillisecondsGood() {
        assertEquals(25, Time.getMilliseconds("10:20:30:25"));
    }

    @Test
    public void testGetMillisecondsBad() {
        assertThrows(NumberFormatException.class,
            () -> Time.getMilliseconds("10:20:30:AB"));
    }

    @Test
    public void testGetMillisecondsBoundary() {
        assertEquals(0, Time.getMilliseconds("10:20:30:00"));
        assertEquals(99, Time.getMilliseconds("10:20:30:99"));
    }
}