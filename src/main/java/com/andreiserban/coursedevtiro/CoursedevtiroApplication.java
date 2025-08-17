package com.andreiserban.coursedevtiro;


import lombok.extern.java.Log;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@SpringBootApplication
@Log
public class CoursedevtiroApplication implements CommandLineRunner {

    private final DataSource dataSource;

    public CoursedevtiroApplication(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public static void main(String[] args) {
        SpringApplication.run(CoursedevtiroApplication.class, args);
    }

    @Override
    public void run(String... args) {
        log.info("DataSource: " + dataSource);
        final JdbcTemplate restTemplate = new JdbcTemplate(dataSource);
        restTemplate.execute("select 1");
    }
}
