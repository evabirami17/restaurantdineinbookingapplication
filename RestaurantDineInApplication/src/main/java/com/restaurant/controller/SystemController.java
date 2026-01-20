package com.restaurant.controller;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/system")
public class SystemController {
   // 2App health
   @GetMapping("/health")
   public String health() {
       return "Application is healthy";
   }
   //  App version
   @GetMapping("/version")
   public String version() {
       return "v1.0.0";
   }
   // API check
   @GetMapping("/check")
   public String check() {
       return "API is working";
   }
   // System ping
   @GetMapping("/ping")
   public String ping() {
       return "System service is running";
   }
}