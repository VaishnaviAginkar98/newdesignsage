package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.ReadConfig;
import org.openqa.selenium.support.ui.Select;

public class TaskList {
	
    WebDriver driver;
    ReadConfig config = new ReadConfig();

    // ====== Locators from config ======
    By btnMyDelegatedTask = By.id(config.getLocator("MyDelegatedTaskFiledId"));
    By btnAddTaskList = By.linkText(config.getLocator("AddTasklistlinkText"));
    By txtAddTaskList = By.name(config.getLocator("AddTaskListFieldName"));
    By btnsaveTaskList = By.className(config.getLocator("SaveTaskList"));

    // Task locators
    By btnAddTask = By.linkText(config.getLocator("AddTaskField"));
    By dropdownTaskList = By.name(config.getLocator("TaskListDropdown"));
    By dropdownStatus = By.name(config.getLocator("StatusDropdown"));
    By dropdownPriority = By.name(config.getLocator("PriorityDropdown"));
    By txtTags = By.name(config.getLocator("TagsField"));
    By txtDescription = By.name(config.getLocator("DescriptionField"));
    By txtReminderTime = By.name(config.getLocator("ReminderTimeField"));
    By txtDate = By.name(config.getLocator("DateField"));
    By btnAdd = By.xpath(config.getLocator("AddButton"));

    // ====== Constructor ======
    public TaskList(WebDriver driver) {
        this.driver = driver;
    }

    // ====== Actions ======
    public void clickMyDelegatedTask() {
        driver.findElement(btnMyDelegatedTask).click();
    }

    public void clickAddTasklist() {
        driver.findElement(btnAddTaskList).click();
    }

    public void setAddTaskList(String tasklistname) {
        driver.findElement(txtAddTaskList).clear();
        driver.findElement(txtAddTaskList).sendKeys(tasklistname);
    }

    public void clickbtnSave() {
        driver.findElement(btnsaveTaskList).click();
    }

    public void clickAddTask() {
        driver.findElement(btnAddTask).click();
    }

   
    public void selectTaskList(String tasklistname) {
        Select select = new Select(driver.findElement(dropdownTaskList));
        select.selectByVisibleText(tasklistname);
    }

    public void selectStatus(String status) {
        Select select = new Select(driver.findElement(dropdownStatus));
        select.selectByVisibleText(status);
    }

    public void selectPriority(String priority) {
        Select select = new Select(driver.findElement(dropdownPriority));
        select.selectByVisibleText(priority);
    }

    public void setTags(String tags) {
        driver.findElement(txtTags).sendKeys(tags);
    }

    public void setDescription(String description) {
        driver.findElement(txtDescription).sendKeys(description);
    }

    public void setReminderTime(String time) {
        driver.findElement(txtReminderTime).sendKeys(time);
    }

    public void setDate(String date) {
        driver.findElement(txtDate).sendKeys(date);
    }

    public void clickAdd() {
        driver.findElement(btnAdd).click();
    }

    public String getErrorMessage(String errorId) {
        return driver.findElement(By.id(errorId)).getText();
    }

    // ====== Combined Actions ======
    public void createTaskList(String taskListName) {
        clickMyDelegatedTask();      
        clickAddTasklist();          
        setAddTaskList(taskListName);
        clickbtnSave();              // fixed
    }

    public void addTask(String taskList, String taskName, String status, String priority, String tags, String description, String reminderTime, String date) {
        clickAddTask();
        selectTaskList(taskList);
        setTaskName(taskName);
        selectStatus(status);
        selectPriority(priority);
        setTags(tags);
        setDescription(description);
        setReminderTime(reminderTime);
        setDate(date);
        clickAdd();
    }
}
