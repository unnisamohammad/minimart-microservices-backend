package com.minimart.discovery.config;

import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableEurekaServer // ← This makes it a Eureka Server
public class EnableEurekaServerConfig {

}
