import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class Facebook_register {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		driver.findElement(By.partialLinkText("Create new account")).click();
		Thread.sleep(2000);
		driver.findElement(By.name("firstname")).sendKeys("Paramesh");
		Thread.sleep(2000);
		driver.findElement(By.name("lastname")).sendKeys("Waran");
		Thread.sleep(2000);
		driver.findElement(By.name("reg_email__")).sendKeys("paramesh1095@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.name("reg_passwd__")).sendKeys("Paramesh@4");
		Thread.sleep(2000);
		
		WebElement date = driver.findElement(By.id("day"));
		Select birthdate = new Select(date);
		birthdate.selectByIndex(11);
		
		WebElement mon = driver.findElement(By.id("month"));
		Select month = new Select(mon);
		month.selectByValue("5");
		
		WebElement birthyear = driver.findElement(By.id("year"));
		Select byear = new Select(birthyear);
		byear.selectByVisibleText("2002");
		
		driver.findElement(By.id("sex")).click();
		
		driver.findElement(By.partialLinkText("Sign Up")).click();
		
		
		}

}
