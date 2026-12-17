package com.javapractice.tests.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = "com.javapractice.tests", // Replace with your actual step definition package name
    plugin = {"pretty", "html:target/cucumber-reports.html"}
    //tags = "@smoke" // Optional: run only specific tags
)
public class RunCucumberTest extends AbstractTestNGCucumberTests {
    // The class body can remain empty; the parent class already handles TestNG integration logic
}