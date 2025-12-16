package sel;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class App {
	public static WebDriver driver;
	public static JavascriptExecutor js;

	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		String url = "https://demoqa.com/automation-practice-form";
		driver.get(url);

		//js for scrolling
		js = (JavascriptExecutor) driver;
		
		Thread.sleep(1000);
		
		fillForm();
		driver.close();
	
	}
	
	public static void fillForm() throws InterruptedException {

		js.executeScript("window.scrollBy(0, 350)", "");
		

		Thread.sleep(4000);
		
		//input first name
		driver.findElement(By.id("firstName")).sendKeys("Ghosha");
		Thread.sleep(1000);

		//input last name
		driver.findElement(By.id("lastName")).sendKeys("Shah");
		Thread.sleep(1000);

		//input email address
		driver.findElement(By.id("userEmail")).sendKeys("ghoshar99@gmail.com");
		Thread.sleep(3000);

		//select gender: radio button
		driver.findElement(By.xpath("//label[text()=\"Female\"]")).click();
		Thread.sleep(2000);
		
		js.executeScript("window.scrollBy(0, 150)", "");
		
		//input mobile number
		driver.findElement(By.id("userNumber")).sendKeys("1234567890");
		Thread.sleep(2000);

		//select DOB: Calendar Datepicker dropdown
		driver.findElement(By.id("dateOfBirthInput")).click();
		Thread.sleep(2000);
		WebElement year = driver.findElement(By.xpath("//select[@class=\"react-datepicker__year-select\"]"));
		year.click();
		Select yearOption = new Select(year);
		yearOption.selectByValue("1999");
		Thread.sleep(2000);
		WebElement month = driver.findElement(By.xpath("//select[@class=\"react-datepicker__month-select\"]"));
		month.click();
		Select monthOption = new Select(month);
		monthOption.selectByVisibleText("October");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[@class=\"react-datepicker__day react-datepicker__day--001\"]")).click();
		Thread.sleep(3000);

		//select Subjects: dropdown
		// WebElement subjects = driver.findElement(By.xpath("//div[@id=\"subjectsContainer\"]"));
		// Thread.sleep(2000);
		// subjects.click();
		// Thread.sleep(2000);

		//Search for subjects and select from dropdown
		//JavascriptExecutor js = (JavascriptExecutor) driver;

// locate the "Subjects" input element
WebElement subjectInput = driver.findElement(By.xpath("//div[@id=\"subjectsContainer\"]"));
 
subjectInput.click();
Thread.sleep(2000);
// focus, type 'Eng', and press Enter using JS

//JavascriptExecutor js = (JavascriptExecutor) driver;

// Type 'Eng' into the active element and trigger input events
js.executeScript(
    "const el = document.activeElement;" +
    "el.value = 'Eng';" +
    "el.dispatchEvent(new Event('input', { bubbles: true }));"
);

// Wait a bit for the dropdown suggestions to appear
Thread.sleep(500);

// Press Enter to select the first suggestion
js.executeScript(
    "const el = document.activeElement;" +
    "el.dispatchEvent(new KeyboardEvent('keydown', { key: 'Enter', code: 'Enter', bubbles: true }));" +
    "el.dispatchEvent(new KeyboardEvent('keyup', { key: 'Enter', code: 'Enter', bubbles: true }));"
);


	// 	Thread.sleep(2000);

		//select Hobby: Checkbox
		driver.findElement(By.xpath("//label[text()=\"Sports\"]")).click();
		Thread.sleep(500);
		driver.findElement(By.xpath("//label[text()=\"Music\"]")).click();
		Thread.sleep(2000);
		
		js.executeScript("window.scrollBy(0, 250)", "");
		
		//upload file
		WebElement uploadPicture = driver.findElement(By.xpath("//input[@id=\"uploadPicture\"]"));
//		//js.executeScript("arguments[0].style.display = 'block';",uploadPicture);
		Thread.sleep(2000);
		// uploadPicture.click();
		// Thread.sleep(2000);
		uploadPicture.sendKeys("D:/Desktop/Desktop/today.txt");
		Thread.sleep(2000);


		//Input Address: Textarea
		driver.findElement(By.xpath("//textarea[@id=\"currentAddress\"]")).sendKeys("Vasna Bhayli, Vadodara");
		Thread.sleep(2000);

		//select State: dropdown
		WebElement state = driver.findElement(By.xpath("//div[@id=\"state\"]"));
		state.click();
	js.executeScript(
    "Array.from(document.querySelectorAll('*')).forEach(el => {" +
    "  if (el.textContent && el.textContent.trim() === 'Rajasthan') {" +
    "    el.click();" +
    "  }" +
    "});"
);


		Thread.sleep(2000);
			WebElement city = driver.findElement(By.xpath("//div[@id=\"city\"]"));
		city.click();
		js.executeScript(
    "Array.from(document.querySelectorAll('*')).forEach(el => {" +
    "  if (el.textContent && el.textContent.trim() === 'Jaiselmer') {" +
    "    el.click();" +
    "  }" +
    "});"
);
        Thread.sleep(2000);
		// state.sendKeys(Keys.ARROW_DOWN);
		// Thread.sleep(1000);
		// state.sendKeys(Keys.ENTER);
		// Thread.sleep(2000);

		//select City: dropdown
		// WebElement city = driver.findElement(By.id("city"));
		// city.click();
		// city.sendKeys(Keys.ARROW_DOWN);
		// city.sendKeys(Keys.ARROW_DOWN);
		// Thread.sleep(1000);
		// city.sendKeys(Keys.ENTER);
		
		Thread.sleep(2000);

		//Submit form
		driver.findElement(By.id("submit")).click();
		Thread.sleep(6000);

		// driver.findElement(By.xpath("//button[@id=\"closeLargeModal\"]")).click();
		// Thread.sleep(2000);

	}

}
