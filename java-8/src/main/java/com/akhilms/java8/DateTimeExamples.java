package com.akhilms.java8;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * Java 8 - New Date/Time API (java.time)
 * Key feature: Immutable, thread-safe replacement for java.util.Date and Calendar.
 */
public class DateTimeExamples {

    public static void main(String[] args) {

        // LocalDate — date only, no time, no timezone
        LocalDate today = LocalDate.now();
        LocalDate birthday = LocalDate.of(1995, Month.JUNE, 15);
        System.out.println("Today: " + today);
        System.out.println("Birthday: " + birthday);

        // LocalTime — time only
        LocalTime now = LocalTime.now();
        LocalTime meetingTime = LocalTime.of(10, 30, 0);
        System.out.println("Now: " + now);
        System.out.println("Meeting at: " + meetingTime);

        // LocalDateTime — date + time, no timezone
        LocalDateTime dateTime = LocalDateTime.now();
        System.out.println("DateTime: " + dateTime);

        // ZonedDateTime — with timezone
        ZonedDateTime berlinTime = ZonedDateTime.now(ZoneId.of("Europe/Berlin"));
        ZonedDateTime istTime = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
        System.out.println("Berlin: " + berlinTime);
        System.out.println("IST:    " + istTime);

        // Arithmetic — immutable, returns new instance
        LocalDate nextWeek = today.plusWeeks(1);
        LocalDate lastYear = today.minusYears(1);
        System.out.println("Next week: " + nextWeek);
        System.out.println("Last year: " + lastYear);

        // Period — difference in days/months/years
        Period age = Period.between(birthday, today);
        System.out.println("Age: " + age.getYears() + " years, " + age.getMonths() + " months");

        // Duration — difference in hours/minutes/seconds
        LocalTime start = LocalTime.of(9, 0);
        LocalTime end = LocalTime.of(17, 30);
        Duration workDay = Duration.between(start, end);
        System.out.println("Work day: " + workDay.toHours() + "h " + workDay.toMinutesPart() + "m");

        // ChronoUnit
        long daysBetween = ChronoUnit.DAYS.between(birthday, today);
        System.out.println("Days since birthday: " + daysBetween);

        // Formatting
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm");
        System.out.println("Formatted: " + dateTime.format(formatter));

        // Parsing
        LocalDate parsed = LocalDate.parse("2024-06-15");
        System.out.println("Parsed: " + parsed);

        // Instant — machine time (epoch)
        Instant instant = Instant.now();
        System.out.println("Epoch millis: " + instant.toEpochMilli());
    }
}
