/*
 * Brief: Small utility used by mappers to format and parse dates consistently.
 * Notes: Keeps formatting logic out of mapping interfaces for clarity.
 */
package com.muhikira.mapstruct.hrms.mapper.support;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.mapstruct.Named;
import org.springframework.stereotype.Component;

@Component
public class DateFormatMapper {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MMM-yyyy");

    @Named("dateToString")
    public String dateToString(LocalDate date) {
        return date == null ? null : date.format(FORMATTER);
    }

    @Named("stringToDate")
    public LocalDate stringToDate(String date) {
        return date == null ? null : LocalDate.parse(date, FORMATTER);
    }
}
