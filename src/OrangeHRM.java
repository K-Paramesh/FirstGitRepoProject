import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrangeHRM {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		
		//WebElement brand = driver.findElement(By.className("orangehrm-login-branding"));
		//if(brand.isDisplayed()) {
			//System.out.print("Brand name is displayed");
		//}
		
		//else {
		//	System.out.print("Brand name is not displayed");
		//}
		
		//Thread.sleep(5000);
		driver.findElement(By.name("username")).sendKeys("Admin");
		Thread.sleep(2000);
		
		driver.findElement(By.name("password")).sendKeys("admin123");
		Thread.sleep(2000);
		
		WebElement LoginButton = driver.findElement(By.className("orangehrm-login-button"));
		if(LoginButton.isEnabled()) {
			System.out.println("Login button is enabled");
			LoginButton.click();
		}
		
		else {
			System.out.println("Login button is not enabled");
		}
		
		Thread.sleep(5000);
		String url = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
		
		String current_url = driver.getCurrentUrl();
		if (url==current_url) {
			System.out.println("Dashboard page is landed");
			
		}
		else {
			System.out.println("Invalid page");
		}
		
		driver.findElement(By.linkText("Admin")).click();
		Thread.sleep(2000);
		
		WebElement Add_user = driver.findElement(By.className("oxd-button-icon"));
		if(Add_user.isDisplayed()) {
			System.out.println("Add User button is present");
			Add_user.click();
			Thread.sleep(2000);
		}
		else {
			System.out.println("Invalid page");
		}
		
		WebElement Add_user_text = driver.findElement(By.xpath("//h6[text()='Add User']"));
		
		if(Add_user_text.isDisplayed()) {
			System.out.println("Add User text is displayed");
			
		}
		else {
			System.out.println("Add User text is not displayed");
		}
		
		//normalize-space ----> use to ignore unwanted spaces
		driver.findElement(By.xpath("//div[normalize-space(text())='-- Select --']")).click();
		Thread.sleep(5);
		
		// if we use only //div[normalize-space()='Admin'] ----> Selenium searches everywhere in the DOM and might find "Enabled" outside the dropdown (if it exists elsewhere).
		// if we use //div[@role='listbox']//div[normalize-space()='Admin'] ----> It looks only inside the open dropdown container. More reliable and accurate.
		driver.findElement(By.xpath("//div[@role='listbox']//div[normalize-space()='Admin']")).click();
		
		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("Paramesh K K");
		Thread.sleep(2);
		
		driver.findElement(By.xpath("//div[normalize-space(text())='-- Select --']")).click();
		Thread.sleep(5);
		
		// if we use only //div[normalize-space()='Enabled'] ----> Selenium searches everywhere in the DOM and might find "Enabled" outside the dropdown (if it exists elsewhere).
		// if we use //div[@role='listbox']//div[normalize-space()='Enabled'] ----> It looks only inside the open dropdown container. More reliable and accurate.
		driver.findElement(By.xpath("//div[@role='listbox']//div[normalize-space()='Enabled']")).click();
		
		driver.findElement(By.xpath("//label[normalize-space()='Username']/ancestor::div[contains(@class,'oxd-input-group')]/div/input")).sendKeys("parameshk");
		Thread.sleep(2);
		
		//normalize-space() handles spaces around the label text.
        //ancestor::div[contains(@class,'oxd-input-group')] moves up to the nearest wrapper div for that label.
        ///div/input then navigates to the correct <input> inside that group.
		
		driver.findElement(By.xpath("//label[normalize-space()='Password']/ancestor::div[contains(@class,'oxd-input-group')]/div/input[@type='password']")).sendKeys("Paramesh@4");
		Thread.sleep(2);
		
		driver.findElement(By.xpath("//label[normalize-space()='Confirm Password']/ancestor::div[contains(@class,'oxd-input-group')]/div/input[@type='password']")).sendKeys("Paramesh@4");
		Thread.sleep(2);
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		

		
		
		
		

		
		
	}

}
