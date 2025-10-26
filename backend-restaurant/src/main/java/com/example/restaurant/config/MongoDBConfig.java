package com.example.restaurant.config;

import com.example.restaurant.converter.LocalDateToStringConverter;
import com.example.restaurant.converter.StringToLocalDateConverter;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.convert.MongoCustomConversions;

import java.util.Arrays;

@Configuration
public class MongoDBConfig {
    @Bean
    public MongoTemplate mongoTemplate(@Value("${spring.data.mongodb.uri}") String mongoURI) {
        MongoClient mongoClient = MongoClients.create(mongoURI);
        return new MongoTemplate(mongoClient, "restaurants-basic");
    }

    @Bean
    public MongoCustomConversions mongoCustomConversions(LocalDateToStringConverter localDateToStringConverter,
                                             StringToLocalDateConverter stringToLocalDateConverter) {
        return new MongoCustomConversions(Arrays.asList(
                localDateToStringConverter,
                stringToLocalDateConverter
        ));
    }
}
