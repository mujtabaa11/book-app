package com.revature;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.revature")
public class AppConfig {
    // Component scanning will automatically find @Service, @Component, etc.
    // and create beans with dependency injection
}