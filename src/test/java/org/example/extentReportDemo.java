package org.example;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class extentReportDemo {

    public ExtentReports extent;

    @BeforeTest
    public void reportconfig(){

        String path = System.getProperty("user.dir") + "//reports/index2.html";
        ExtentSparkReporter reporter = new ExtentSparkReporter(path);
        reporter.config().setReportName("ExtentReport");
        System.out.println(reporter.config().getReportName());
        reporter.config().setDocumentTitle("ExtentReportDemo");
        extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("Tester","Lavish Kumar");

    }

    @Test
    public void openbrowser() throws InterruptedException {
            // Optional. If not specified, WebDriver searches the PATH for chromedriver.
            // System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");

            ExtentTest test = extent.createTest("ExtentTest");
            WebDriver driver = new ChromeDriver();
            driver.get("http://www.google.com/");
            Thread.sleep(5000);  // Let the user actually see something!
            WebElement searchBox = driver.findElement(By.name("q"));
            searchBox.sendKeys("ChromeDriver");
            searchBox.submit();
            Thread.sleep(5000);  // Let the user actually see something!
            driver.quit();
            test.fail("result dont match");
            extent.flush();
        }
    }

