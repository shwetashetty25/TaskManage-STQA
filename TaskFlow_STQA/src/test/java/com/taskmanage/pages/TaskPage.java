
package com.taskmanage.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class TaskPage {

    WebDriver driver;
    WebDriverWait wait;

    private By taskTitle = By.id("task-title");

    private By description = By.xpath(
            "//label[normalize-space()='Description']/following::textarea[1]");

    private By dueDate = By.id("task-due-date");

    private By assignedUser = By.xpath(
            "//label[normalize-space()='Assigned User']/following::select[1]");

    private By priority = By.xpath(
            "//label[normalize-space()='Priority']/following::select[1]");

    private By status = By.xpath(
            "//label[normalize-space()='Status']/following::select[1]");

    private By searchBox = By.cssSelector(
            "input[placeholder='Search tasks by title...']");

    public TaskPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // SEARCH TASK
    public void searchTask(String title) {

        WebElement search = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchBox));

        search.clear();
        search.sendKeys(title);
    }

    // FIND TASK CARD
    public WebElement getTaskCard(String title) {

        By cardLocator = By.xpath(
                "//article[.//a[normalize-space()='" + title + "']]");

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(cardLocator));
    }

    // OPEN EDIT TASK
    public void openEditTask(String title) {

        WebElement card = getTaskCard(title);

        WebElement editLink = card.findElement(
                By.cssSelector("a[title='Edit task']"));

        wait.until(
                ExpectedConditions.elementToBeClickable(editLink)).click();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(taskTitle));
    }

    // UPDATE TASK DESCRIPTION
    public void updateDescription(String newDescription) {

        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(description));

        field.clear();
        field.sendKeys(newDescription);
    }

    // UPDATE TASK TITLE
    public void updateTitle(String newTitle) {

        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(taskTitle));

        field.clear();
        field.sendKeys(newTitle);
    }

    // ASSIGN TASK TO USER
    public String assignAvailableUser() {

        Select select = new Select(
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(assignedUser)));

        List<WebElement> options = select.getOptions();

        for (WebElement option : options) {

            String value = option.getAttribute("value");

            if (option.isEnabled()
                    && value != null
                    && !value.isBlank()
                    && !option.getText().toLowerCase().contains("select")) {

                select.selectByVisibleText(option.getText());

                return option.getText();
            }
        }

        throw new RuntimeException("No assignable user found!");
    }

    // UPDATE TASK STATUS
    public void updateTaskStatus(String title, String newStatus) {

        WebElement card = getTaskCard(title);

        Select select = new Select(
                card.findElement(By.tagName("select")));

        select.selectByVisibleText(newStatus);
    }

    // SAVE EDITED TASK
    public void saveChanges() {

        By saveButton = By.xpath(
                "//button[contains(normalize-space(), 'Update') " +
                        "or contains(normalize-space(), 'Save Changes')]");

        wait.until(
                ExpectedConditions.elementToBeClickable(saveButton)).click();
    }
}
