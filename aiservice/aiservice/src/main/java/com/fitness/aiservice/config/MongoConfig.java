package com.fitness.aiservice.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableMongoAuditing;
import org.springframework.data.mongodb.core.convert.DefaultMongoTypeMapper;
import org.springframework.data.mongodb.core.convert.MappingMongoConverter;

@Configuration
@EnableMongoAuditing
public class MongoConfig {

//    @Autowired
//    public void configureTypeMapper(MappingMongoConverter converter) {
//        // Modifies the auto-configured converter instead of replacing it
//        // This disables the _class field without touching MongoDatabaseFactory
//        converter.setTypeMapper(new DefaultMongoTypeMapper(null));
//    }
}