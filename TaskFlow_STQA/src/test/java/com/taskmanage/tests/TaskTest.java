
package com.taskmanage.tests;

import com.taskmanage.base.BaseTest;
import com.taskmanage.pages.LoginPage;
import com.taskmanage.pages.TaskPage;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class TaskTest extends BaseTest {

    String taskTitle = "Selenium Test Task";

    // COMMON LOGIN METHOD
    public void loginToApplication() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                properties.getProperty("email"),
                properties.getProperty("password"));

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(20));

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space()='My Tasks']")));

        driver.findElement(
                By.xpath("//*[normalize-space()='My Tasks']")).click();
    }

    // TEST 1: CREATE NEW TASK
    @Test(priority = 1)
    public void verifyCreateNewTask() {

        loginToApplication();

        // Open Create Task page
        driver.findElement(
                By.xpath("//*[normalize-space()='Create Task']")).click();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(20));

        // Generate a unique task title
        String newTaskTitle = "Selenium Created Task " + System.currentTimeMillis();

        // Enter task title
        WebElement titleField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("task-title")));

        titleField.sendKeys(newTaskTitle);

        // Enter description
        WebElement descriptionField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//label[normalize-space()='Description']/following::textarea[1]")));

        descriptionField.sendKeys(
                "Task created automatically using Selenium.");

        // Enter due date
        WebElement dateField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("task-due-date")));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "const input = arguments[0];" +
                        "const setter = Object.getOwnPropertyDescriptor(" +
                        "window.HTMLInputElement.prototype, 'value').set;" +
                        "setter.call(input, '2026-12-15');" +
                        "input.dispatchEvent(new Event('input', {bubbles:true}));" +
                        "input.dispatchEvent(new Event('change', {bubbles:true}));",
                dateField);

        // Submit task
        driver.findElement(
                By.xpath("//button[@type='submit' and normalize-space()='Create Task']")).click();

        // Verify task creation
        boolean created = wait.until(
                ExpectedConditions.textToBePresentInElementLocated(
                        By.tagName("body"), newTaskTitle));

        Assert.assertTrue(
                created,
                "New task was not created!");

        System.out.println(
                "TEST 1 PASSED: New task created successfully!");
    }

    // TEST 1: SEARCH TASK BY TITLE
    @Test(priority = 1)
    public void verifySearchTask() {

        loginToApplication();

        TaskPage taskPage = new TaskPage(driver);

        taskPage.searchTask(taskTitle);

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));

        boolean result = wait.until(
                ExpectedConditions.textToBePresentInElementLocated(
                        By.tagName("body"), taskTitle));

        Assert.assertTrue(
                result,
                "Task was not found in search results!");

        System.out.println("TEST 1 PASSED: Task search successful!");
    }

    // TEST 2: UPDATE TASK DETAILS
    @Test(priority = 2)
    public void verifyUpdateTaskDetails() {

        loginToApplication();

        TaskPage taskPage = new TaskPage(driver);

        taskPage.searchTask(taskTitle);

        taskPage.openEditTask(taskTitle);

        String updatedDescription = "Task description updated using Selenium automation.";

        taskPage.updateDescription(updatedDescription);

        taskPage.saveChanges();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(20));

        boolean updated = wait.until(
                ExpectedConditions.textToBePresentInElementLocated(
                        By.tagName("body"), updatedDescription));

        Assert.assertTrue(
                updated,
                "Task description was not updated!");

        System.out.println("TEST 2 PASSED: Task details updated!");
    }

    // TEST 3: ASSIGN TASK TO A USER
    @Test(priority = 3)
    public void verifyTaskAssignment() {

        loginToApplication();

        TaskPage taskPage = new TaskPage(driver);

        taskPage.searchTask(taskTitle);

        taskPage.openEditTask(taskTitle);

        String assignedUser = taskPage.assignAvailableUser();

        Assert.assertFalse(
                assignedUser.isEmpty(),
                "No user was selected!");

        taskPage.saveChanges();

        System.out.println(
                "TEST 3 PASSED: Task assigned/assignment verified for "
                        + assignedUser);
    }

    // TEST 4: UPDATE TASK STATUS
    @Test(priority = 4)
    public void verifyTaskStatus() {

        loginToApplication();

        TaskPage taskPage = new TaskPage(driver);

        taskPage.searchTask(taskTitle);

        taskPage.updateTaskStatus(
                taskTitle, "In Progress");

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));

        boolean statusUpdated = wait.until(
                ExpectedConditions.textToBePresentInElementLocated(
                        By.tagName("body"), "In Progress"));

        Assert.assertTrue(
                statusUpdated,
                "Task status was not updated!");

        System.out.println(
                "TEST 4 PASSED: Task status changed to In Progress!");
    }
}
