package com.example.restaurant.converter;

import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Component
@ReadingConverter
public class StringToLocalDateConverter implements Converter<String, LocalDate> {
    public static final String MONGO_DATE_PATTERN = "yyyy-MM-dd";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern(MONGO_DATE_PATTERN);

    @Override
    public LocalDate convert(String source) {
        return LocalDate.parse(source, FORMATTER);
    }
}
