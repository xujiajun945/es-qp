package com.xujiajun.qp.configuration;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.xujiajun.core.config.*;
import com.xujiajun.core.constant.GlobalConstant;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.module.SimpleModule;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.TimeZone;

@Configuration
public class WebMvcConfiguration implements WebMvcConfigurer {

    @Bean
    public JsonMapper jsonMapper() {
        SimpleModule jacksonModule = new SimpleModule();
        jacksonModule.addSerializer(LocalDateTime.class, new LocalDateTimeSerializer());
        jacksonModule.addDeserializer(LocalDateTime.class, new LocalDateTimeDeserializer());
        jacksonModule.addSerializer(LocalDate.class, new LocalDateSerializer());
        jacksonModule.addDeserializer(LocalDate.class, new LocalDateDeserializer());
        jacksonModule.addSerializer(BigDecimal.class, new BigDecimalSerializer());
        jacksonModule.addDeserializer(BigDecimal.class, new BigDecimalDeserializer());
        return JsonMapper.builder()
                .defaultDateFormat(new SimpleDateFormat(GlobalConstant.TIME_PATTERN))
                .defaultTimeZone(TimeZone.getDefault())
                .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                .changeDefaultPropertyInclusion(value -> JsonInclude.Value.ALL_NON_NULL)
                .addModule(jacksonModule)
                .build();
    }
}
