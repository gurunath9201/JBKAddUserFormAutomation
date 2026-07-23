package com.pp;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AddUserForm {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://javabykiran.com/liveproject/pages/examples/add_user.html");
		
		driver.findElement(By.id("username")).sendKeys("Gurunath");
		driver.findElement(By.id("mobile")).sendKeys("7028858147");
		driver.findElement(By.id("email")).sendKeys("gurunath@gmail.com");
		driver.findElement(By.id("course")).sendKeys("Java");
		driver.findElement(By.xpath("//*[@id=\"Male\"]")).click();
		
		WebElement s1=driver.findElement(By.xpath("/html/body/div/div[1]/section[2]/div/div/div/form/div[1]/div[6]/div/select"));
		Select s=new Select(s1);
		
		List<WebElement> list=s.getOptions();
		System.out.println("State List:");
		for(WebElement e:list)
		{
			System.out.println(e.getText());
		}
		
		s.selectByVisibleText("Maharashtra");
		
		driver.findElement(By.id("password")).sendKeys("123456");
		
		driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
		
		Alert alert=driver.switchTo().alert();
		String text=alert.getText();
		System.out.println("Alert Message:"+text);
	}
}
