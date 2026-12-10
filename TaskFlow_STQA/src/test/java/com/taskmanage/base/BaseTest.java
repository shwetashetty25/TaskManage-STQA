
package com.taskmanage.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.FileInputStream;
import java.util.Properties;

public class BaseTest {

    protected WebDriver driver;
    protected Properties properties;

    @BeforeMethod
    public void setUp() throws Exception {

        properties = new Properties();

        FileInputStream file = new FileInputStream(
                "src/test/resources/config.properties");

        properties.load(file);
        file.close();

        driver = DriverFactory.getDriver();

        driver.get(properties.getProperty("baseUrl"));

        System.out.println("CURRENT URL: " + driver.getCurrentUrl());
        System.out.println("PAGE TITLE: " + driver.getTitle());
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
