package com.xujiajun.qp.configuration;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.xujiajun.qp.model.constant.GlobalConstant;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.*;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.module.SimpleModule;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.TimeZone;

@Configuration
public class WebMvcConfiguration implements WebMvcConfigurer {

    @Bean
    public JsonMapper jsonMapper() {
        SimpleModule jacksonModule = new SimpleModule();
        jacksonModule.addSerializer(LocalDateTime.class, new ValueSerializer<>() {
            @Override
            public void serialize(LocalDateTime value, JsonGenerator gen, SerializationContext ctxt) throws JacksonException {
                String format = value.format(GlobalConstant.TIME_FORMATTER);
                gen.writeString(format);
            }
        });
        jacksonModule.addDeserializer(LocalDateTime.class, new ValueDeserializer<>() {
            @Override
            public LocalDateTime deserialize(JsonParser p, DeserializationContext ctxt) throws JacksonException {
                return LocalDateTime.parse(p.getValueAsString(), GlobalConstant.TIME_FORMATTER);
            }
        });
        jacksonModule.addSerializer(LocalDate.class, new ValueSerializer<>() {
            @Override
            public void serialize(LocalDate value, JsonGenerator gen, SerializationContext ctxt) throws JacksonException {
                gen.writeString(value.format(GlobalConstant.DATE_FORMATTER));
            }
        });
        jacksonModule.addDeserializer(LocalDate.class, new ValueDeserializer<>() {
            @Override
            public LocalDate deserialize(JsonParser p, DeserializationContext ctxt) throws JacksonException {
                return LocalDate.parse(p.getValueAsString(), GlobalConstant.DATE_FORMATTER);
            }
        });
        return JsonMapper.builder()
                .defaultDateFormat(new SimpleDateFormat(GlobalConstant.TIME_PATTERN))
                .defaultTimeZone(TimeZone.getDefault())
                .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                .changeDefaultPropertyInclusion(value -> JsonInclude.Value.ALL_NON_NULL)
                .addModule(jacksonModule)
                .build();
    }
}
