package swaglabs;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintAllProducts {

	
	public static WebDriver dr;
	public static void main(String[] args) throws InterruptedException {
		dr=new ChromeDriver ();
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		dr.manage().window().maximize();
		
		dr.get("https://www.saucedemo.com/");
		
	
	        

	        // Login first
	        dr.findElement(By.id("user-name")).sendKeys("standard_user");
	        dr.findElement(By.id("password")).sendKeys("secret_sauce");
	        dr.findElement(By.id("login-button")).click();

	        
	        // locate all product cards
	        List<WebElement> products = dr.findElements(By.className("inventory_item"));

	        System.out.println("Products available are \n");
	          for(WebElement product : products) {
	            String name = product.findElement(By.className("inventory_item_name")).getText();
	            String price = product.findElement(By.className("inventory_item_price")).getText(); // e.g. $7.99

	            
	            System.out.println(name + " - " + price);
	            
	            
	        
	              } 
	          Thread.sleep(5000);
		        dr.quit();
	        	}
	}

	