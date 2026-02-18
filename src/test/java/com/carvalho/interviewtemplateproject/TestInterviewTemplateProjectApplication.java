package com.carvalho.interviewtemplateproject;

import org.springframework.boot.SpringApplication;

public class TestInterviewTemplateProjectApplication {

    public static void main(String[] args) {
        SpringApplication.from(InterviewTemplateProjectApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
