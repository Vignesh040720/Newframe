import java.util.ArrayList;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class ASpice {

	public static WebDriver driver;

	public static void main(String[] args) throws Exception {

		// Launch Browser
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\vigne\\chromedriver-win64 (2)\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();

		try {
			driver.get("http://lcovsapp93.enterprise.borgwarner.net/EwQIMS/Common/EwIMSNew/Index/Index");
			driver.manage().window().maximize();

			// USername and password
			driver.findElement(By.id("txtUsername")).sendKeys("vsathiyanarayanan@omnex.com");
			driver.findElement(By.id("txtPassword")).sendKeys("v1");
			driver.findElement(By.xpath("//div/button[@onclick='CheckLogin();']")).click();

			if (driver.findElement(By.xpath("//div[@class='modal-body']")).isDisplayed()) {
				driver.findElement(By.xpath("//button[@id='popup_ok']")).click();
			}
		} catch (NoSuchElementException e) {
			System.out.println("NOSuch ElemenetException: " + e.getMessage());
		}
		
		// Hanlde Windows
				String parentWindow = driver.getWindowHandle();
				
				
			
		Thread.sleep(10000);

		// Login to Polarion
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("http://polarionprod2.enterprise.borgwarner.net/polarion");
		Thread.sleep(2000);
		driver.findElement(By.id("j_username")).sendKeys("VSathiyanara");
		driver.findElement(By.id("j_password")).sendKeys("Vikki@0407");
		driver.findElement(By.id("submitButton")).click();
		Thread.sleep(10000);
		driver.close();

	

		// Navigate Aspice OBOT menu

		Thread.sleep(10000);
		driver.switchTo().window(parentWindow); 
		Thread.sleep(20000);
		driver.findElement(By.xpath("//li/a/div[text()='ASPICE OBOT']")).click();
		driver.findElement(By.xpath("//ul[@id='submenu']/li/a/span[text()='Dashboard']")).click();
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='Detailview']")));
		Thread.sleep(10000);
		WebElement search = driver.findElement(By.xpath("//input[@type='search']"));
		Thread.sleep(3000);
		search.sendKeys("VOLVO 2");

		
		// Assessment Navigations
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button/a[contains(text(),'View')]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a/span[contains(text(),'SYS.2')]")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//a[contains(text(),'BP1')]")).click();
		Thread.sleep(10000);

		// Get all window handles
		//driver.findElement(By.xpath("//a[@id='a_BP105']")).click();
//		Set<String> allWindowHandles = driver.getWindowHandles();
		
		
		

		// Switch to the new window
		
//		  

		// Base practices and Criteria

		Thread.sleep(10000);
		driver.switchTo().window(parentWindow); 
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='Detailview']")));
		for (int i = 1; i <= 10; i++) {

			String Serialno = driver
					.findElement(By.xpath("//div[@id=\"divfindingslist\"]/table/tbody/tr[" + i + "]/td[1]")).getText();
			System.out.println(Serialno);
			String Criteria = driver
					.findElement(By.xpath("//div[@id=\"divfindingslist\"]/table/tbody/tr[" + i + "]/td[2]")).getText();
			System.out.println(Criteria);
			String Samples = driver
					.findElement(By.xpath("//div[@id=\"divfindingslist\"]/table/tbody/tr[" + i + "]/td[3]")).getText();
			System.out.println(Samples);
			String Findings = driver
					.findElement(By.xpath("//div[@id=\"divfindingslist\"]/table/tbody/tr[" + i + "]/td[4]")).getText();
			System.out.println(Findings);
			 

			int name;

			if (Findings.contains("No Findings")) {
				System.out.println("No Findings");
			}
			  else if (Integer.parseInt(Findings) > 300) {
		        driver.switchTo().defaultContent();
		        driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='Detailview']")));
		        Thread.sleep(3000);
				driver.findElement(By.xpath("//div[@id=\"divfindingslist\"]/table/tbody/tr[" + i + "]/td[5]/a/b")).click();
				Thread.sleep(5000); 
				String Entries = driver.findElement(By.xpath("//div[@id='JiraIdsTable_info']")).getText();
				System.out.println(Entries);
				String split[] = Entries.split(" ");
				System.out.println(split[5]);
				int polarionCount = Integer.parseInt(split[5]);
				int totalsum = 0;
				
				// Get the view table page numbers
				
				
				// Get the count from Polarion 
				for (int j = 1; j <= polarionCount; j++) {
					Thread.sleep(5000);
					//try {
						driver.switchTo().defaultContent();
						driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='Detailview']")));
						driver.findElement(By.xpath("//div/table[@id='JiraIdsTable']/tbody/tr[" + j + "]/td[3]/a/b")).click();
						ArrayList<String> windows = new ArrayList<>(driver.getWindowHandles());
						driver.switchTo().window(windows.get(1));
						Thread.sleep(10000);
						String polarionFindings = driver.findElement(By.xpath("//div[@id='DOM_136']//div[contains(text(),'found')]")).getText();
						String polarionCounts [] = polarionFindings.split(" ");
						System.out.println(polarionCounts [0]); 
						int Total = Integer.parseInt(polarionCounts [0]);
						totalsum += Total;
						System.out.println("Findigs:"+totalsum);
						driver.close();
						driver.switchTo().window(parentWindow); 
						driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='Detailview']")));
						Thread.sleep(30000);
						
					//} catch (ElementNotInteractableException e) {
					//	System.out.println("Element not interactable: " + e.getMessage());
				//	} 

				}
				
				//view button close X
				driver.findElement(By.xpath("(//div/div/button[contains(text(),'X')])[2]")).click();
			} else {
				driver.findElement(By.xpath("//div[@id=\"divfindingslist\"]/table/tbody/tr[" + i + "]/td[5]/a/b")).click();
				Thread.sleep(5000);

				ArrayList<String> windows = new ArrayList<>(driver.getWindowHandles());
				driver.switchTo().window(windows.get(1));
				Thread.sleep(10000);
				String polarionFindings = driver.findElement(By.xpath("//div[@id='DOM_136']//div[contains(text(),'found')]")).getText();
				String polarionCount [] = polarionFindings.split(" ");
				System.out.println(polarionCount[0]); 
				driver.close();
				driver.switchTo().window(parentWindow);
				driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='Detailview']")));

			}
		}System.out.println("Bp1 Completed");

	}

}
