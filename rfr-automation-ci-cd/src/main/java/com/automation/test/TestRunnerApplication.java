package com.automation.test;

import com.automation.base.testng.TestRunner;

import java.io.IOException;


public class TestRunnerApplication {
    public  static void main(String[] args) throws IOException {
        System.out.println("Starting test");
        new TestRunner().runSuite("android.json");
        System.out.println("Test End");


    }
}
