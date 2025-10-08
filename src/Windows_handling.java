import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windows_handling {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://basel-testing.mallow-tech.net/login");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("parameshthatsmyname@gmail.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Paramesh@4");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Look into It']")).click();
		Thread.sleep(2000);
		driver.navigate().to("https://basel-testing.mallow-tech.net/sampling/masters/collections");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@title='Show Collection']")).click();
		Thread.sleep(2000);
		
		Set<String> win = driver.getWindowHandles();
		System.out.println(win);
		
		
		Iterator<String> itr = win.iterator();
		
		while(itr.hasNext()){
			
		driver.switchTo().window(itr.next());
		String title = driver.getTitle();
		System.out.println(title);

		}



	}

}