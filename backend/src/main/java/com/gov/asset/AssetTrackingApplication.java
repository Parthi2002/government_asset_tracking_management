package com.gov.asset;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
/*
 * [x] Final Error Clearance & Stability [x]
 * - [x] Terminated blocking port processes
 * - [x] Fixed API parameter mismatches
 * - [x] Standardized User ID handling
 */
public class AssetTrackingApplication {
    public static void main(String[] args) {
        SpringApplication.run(AssetTrackingApplication.class, args);
    }
}
