package com.capgemini.rag.adapter.out.db.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(
        basePackages = {
                "com.capgemini.rag",
        })
@EntityScan(
        basePackages = {
                "com.capgemini.rag",
        })

@EnableJpaAuditing
public class DbConfig {
}
