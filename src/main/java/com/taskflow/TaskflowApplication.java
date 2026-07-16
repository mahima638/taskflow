package com.taskflow;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
	    "com.taskflow",
	    "com.taskflowcontroller",
	    "com.taskflowentity",
	    "com.taskflowrepository",
	    "com.taskflowservice",
	    "com.taskflowsecurity",
	    "com.taskflowexceptions"
	})
public class TaskflowApplication {

	public static void main(String[] args) {
		SpringApplication.run(TaskflowApplication.class, args);
	}

}
