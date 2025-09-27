package TestCases;


	

import pages.LoginPage;
import pages.TaskList;
import base.BaseTest;

	import org.testng.annotations.Test;

	public class TaskListTest extends BaseTest {

	    @Test
	    public void testCreateTaskList() {
	        LoginPage loginPage = new LoginPage(driver);
	        loginPage.login(UserName, Password);  // login first
	        
	        

	        TaskList taskListPage = new TaskList(driver);
	        String taskListName = "AutoTask_" + System.currentTimeMillis();
	        taskListPage.createTaskList(taskListName);

	        System.out.println("TaskList created: " + taskListName);
	    }
	}



