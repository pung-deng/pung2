package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.data.redis.core.StringRedisTemplate;

@RestController
public class UserController2 {

   @Autowired
   private JdbcTemplate jdbcTemplate;

   @GetMapping("/")
   public String hello() {
       return "Spring Boot Start Page!!";
   }

   @GetMapping("/mysql")
   public String dbTest() {
       try {
            String sql = "SELECT NOW()";
            String result = jdbcTemplate.queryForObject(sql, String.class);
            return "Now is" + result;
       } catch (Exception e) {
           e.printStackTrace();
           return "Database connection failed! Error: " + e.getMessage();
       }
   }
}
