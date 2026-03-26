package com.app.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import com.app.component.Address;

@Configuration
@PropertySource(value = {"classpath:Employee.properties", "classpath:Address.properties", "classpath:Student.properties", "classpath:Computer.properties"})
@EnableConfigurationProperties(value = {Address.class})
public class AppConfig {

}
