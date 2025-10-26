package com.example.restaurant.converter;

import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static com.example.restaurant.converter.StringToLocalDateConverter.MONGO_DATE_PATTERN;

@Component
@WritingConverter
public class LocalDateToStringConverter implements Converter<LocalDate, String> {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern(MONGO_DATE_PATTERN);

    @Override
    public String convert(LocalDate source) {
        return source.format(FORMATTER);
    }
}
