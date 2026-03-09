package automation_Excersisepage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class Signup_page {

	public static void main(String[] args) {
		WebDriver driver=new FirefoxDriver();
		driver.get("https://automationexercise.com/login");
		driver.findElement(By.name("name")).sendKeys("Dharanya");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.findElement(By.xpath("/html/body/section/div/div/div[3]/div/form/input[3]")).sendKeys("dharanyavhs@gmail.com");
		driver.findElement(By.xpath("/html/body/section/div/div/div[3]/div/form/button")).click();
		WebElement mrsradio= driver.findElement(By.id("id_gender2"));
		mrsradio.click();
		driver.findElement(By.id("password")).sendKeys("Demopass");
		Select day=new Select(driver.findElement(By.id("days")));
		day.selectByVisibleText("2");
		Select month=new Select(driver.findElement(By.id("months")));
		month.selectByVisibleText("May");
		Select year=new Select (driver.findElement(By.id("years")));
		year.selectByVisibleText("2020");
		driver.findElement(By.id("newsletter")).click();
		driver.findElement(By.id("first_name")).sendKeys("Dharanya");
		driver.findElement(By.id("last_name")).sendKeys("Vishnu");
		driver.findElement(By.id("company")).sendKeys("STC");
		driver.findElement(By.id("address1")).sendKeys("ABCD/M.7.24");
		driver.findElement(By.id("address2")).sendKeys("Calicut");
		Select country=new Select(driver.findElement(By.id("country")));
		country.selectByVisibleText("Israel");
		driver.findElement(By.id("state")).sendKeys("Kerala");
		driver.findElement(By.id("city")).sendKeys("Calicut");
		driver.findElement(By.id("zipcode")).sendKeys("673098");
		driver.findElement(By.id("mobile_number")).sendKeys("0987654321");
		driver.findElement(By.xpath("/html/body/section/div/div/div/div[1]/form/button")).click();
		
	

	}

}
