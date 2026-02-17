package com.endava.xelerator.txn.config;

import com.endava.xelerator.service.Iso8583Service;
import com.endava.xelerator.service.Iso20022Service;
import com.endava.xelerator.service.TemplateService;
import com.endava.xelerator.service.TransformationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TransformerConfig {

    @Bean
    public TemplateService templateService() {
        return new TemplateService();
    }

    @Bean
    public Iso8583Service iso8583Service(ObjectMapper objectMapper) {
        return new Iso8583Service(objectMapper);
    }

    @Bean
    public Iso20022Service iso20022Service() {
        return new Iso20022Service();
    }

    @Bean
    public TransformationService transformationService(Iso8583Service iso8583Service,
                                                        Iso20022Service iso20022Service,
                                                        TemplateService templateService,
                                                        ObjectMapper objectMapper) {
        return new TransformationService(iso8583Service, iso20022Service, templateService, objectMapper);
    }
}
