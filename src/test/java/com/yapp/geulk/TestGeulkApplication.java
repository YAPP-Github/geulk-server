package com.yapp.geulk;

import org.springframework.boot.SpringApplication;

public class TestGeulkApplication {

  public static void main(String[] args) {
    SpringApplication.from(GeulkApplication::main)
        .with(TestcontainersConfiguration.class)
        .run(args);
  }
}
