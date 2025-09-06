package com.asgardeo.admin.portal.backend.common.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static com.asgardeo.admin.portal.backend.common.constants.CommonConstants.DATE_TIME_PATTERN;
import static com.asgardeo.admin.portal.backend.common.constants.CommonConstants.DB_DATE_TIME_PATTERN;

public class CommonUtils {

    /**
     * Formats a LocalDateTime object into a string representation.
     *
     * @param dateTime the LocalDateTime object to format
     * @return the formatted string representation of the date and time
     */
    public static String formatDateTime(LocalDateTime dateTime) {

        return dateTime.format(DateTimeFormatter.ofPattern(DATE_TIME_PATTERN));
    }

    /**
     * Parses a string representation of a date and time into a LocalDateTime object.
     *
     * @param dateTimeString the string representation of the date and time
     * @return the parsed LocalDateTime object
     */
    public static String formatDateTime(String dateTimeString) {

        return LocalDateTime.parse(dateTimeString, DateTimeFormatter.ofPattern(DB_DATE_TIME_PATTERN))
                .format(DateTimeFormatter.ofPattern(DATE_TIME_PATTERN));
    }

    /**
     * Parses a string representation of a date and time into a LocalDateTime object.
     *
     * @param dateTimeString the string representation of the date and time
     * @return the parsed LocalDateTime object
     */
    public static LocalDateTime parseDateTime(String dateTimeString) {

        return LocalDateTime.parse(dateTimeString, DateTimeFormatter.ofPattern(DB_DATE_TIME_PATTERN));
    }
}

