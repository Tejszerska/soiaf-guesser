package com.practice.soiafguesser;

import feign.codec.Decoder;
import feign.jackson.JacksonDecoder;
import org.springframework.context.annotation.Bean;

public class Config {
    @Bean
    public Decoder feignDecoder(){
        return new JacksonDecoder();
    }

}
