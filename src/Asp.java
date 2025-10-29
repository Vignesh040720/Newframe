import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.time.Duration;

public class Asp {

 public static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException, IOException {
		 
	   System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\vigne\\chromedriver-win64 (2)\\chromedriver-win64\\chromedriver.exe");
		
	  driver = new ChromeDriver();
	  
	  
	  String Serialno = null;
	   int totalsum =0;
		
		
		// login credentials
		try {
			driver.get("http://lcovsapp93.enterprise.borgwarner.net/EwQIMS/Common/EwIMSNew/Index/Index");
			driver.manage().window().maximize();

			// USername and password
			driver.findElement(By.id("txtUsername")).sendKeys("vsathiyanarayanan@omnex.com");
			driver.findElement(By.id("txtPassword")).sendKeys("v1");
			driver.findElement(By.xpath("//div/button[@onclick='CheckLogin();']")).click();

			try {
				Thread.sleep(3000);
				if (driver.findElement(By.xpath("//div[@class='modal-body']")).isDisplayed()) {
					driver.findElement(By.xpath("//button[@id='popup_ok']")).click();
					
				} 
			} catch (Exception e) {
				System.out.println("NOSuch ElemenetException: " + e.getMessage());
				e.printStackTrace();
			}
			
		} catch (NoSuchElementException e) {
			System.out.println("NOSuch ElemenetException: " + e.getMessage());
			e.printStackTrace();
		}
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		// Navigate to Aspice OBOT menu
		 
		driver.findElement(By.xpath("//li/a/div[text()='ASPICE OBOT']")).click();
		driver.findElement(By.xpath("//ul[@id='submenu']/li/a/span[text()='Dashboard']")).click();
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='Detailview']")));
		WebElement search = driver.findElement(By.xpath("//input[@type='search']")); 
		search.sendKeys("VOLVO 2");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button/a[contains(text(),'View')]")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//div[@class='arrow-steps clearfix']/a/span[text()='SYS.5']")).click();// process xapth
		
		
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
		
		driver.switchTo().window(parentWindow);
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='Detailview']")));
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		  
		 
		// dynamic xpath of BP's name
		try {
			List <WebElement> bpCount = driver.findElements(By.xpath("//div/ul[@class='nav nav-tabs ppap-tabs']/li"));
			int bpSize= bpCount.size();
			System.out.println("Number of BP present in Porcess="+bpSize);
		 
			for (int i = 1; i <= bpSize; i++) {
				
				WebElement bpLink = driver.findElement(By.xpath("//div/ul[@class='nav nav-tabs ppap-tabs']/li["+i+"]"));
				
				bpLink.click();
				wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[text()=\"Loading...\"]")));

				System.out.println("BP."+i);
				
				// if the Bp is related to Document analysis 
				try {
					if(driver.findElement(By.xpath("//button[contains(@onclick,\"UploadStartegyDoc('BP"+i+"')\")]")).isDisplayed()) {
						System.out.println("BP"+i+" is Document Analysis ");
						continue;
					}
				}catch(Exception e) {
					System.out.println("BP"+i+" is Not Document Analysis");
				}
				
				try {

					 if (driver.findElement(By.xpath("//div[@id=\"divfindingslist\"]")).isDisplayed()) {
						 
						List<WebElement> criTeria =  driver.findElements(By.xpath("//div[@id=\"divfindingslist\"]/table/tbody/tr"));
						int noofRules = criTeria.size();
						System.out.println("Number of rules present in Bp's="+noofRules );
						
						for (int j = 1; j < noofRules; j++) {
							
						 Serialno = driver
									.findElement(By.xpath("//div[@id=\"divfindingslist\"]/table/tbody/tr[" + j + "]/td[1]")).getText();
							System.out.println(Serialno);
							String Criteria = driver
									.findElement(By.xpath("//div[@id=\"divfindingslist\"]/table/tbody/tr[" + j + "]/td[2]")).getText();
							System.out.println(Criteria);
							String Samples = driver
									.findElement(By.xpath("//div[@id=\"divfindingslist\"]/table/tbody/tr[" + j + "]/td[3]")).getText();
							System.out.println(Samples);
							String Findings = driver
									.findElement(By.xpath("//div[@id=\"divfindingslist\"]/table/tbody/tr[" + j + "]/td[4]")).getText();
							System.out.println(Findings);
							
//							 WritetoExcel.writeExcel(i ,Serialno, Criteria, Samples, Findings, totalsum );
							
							int name;

							if (Findings.contains("No Findings")) {
								System.out.println("No Findings");
								WritetoExcel.writeExcel(i ,Serialno,j, Criteria, Samples, Findings, totalsum );
							}
							  else if (Integer.parseInt(Findings) > 300) {
						        driver.switchTo().defaultContent();
						        driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='Detailview']")));
						        Thread.sleep(3000);
								driver.findElement(By.xpath("//div[@id=\"divfindingslist\"]/table/tbody/tr[" + j + "]/td[5]/a/b")).click();
								Thread.sleep(5000); 
								String Entries = driver.findElement(By.xpath("//div[@id='JiraIdsTable_info']")).getText(); // showing of entries
								System.out.println(Entries);
								String split[] = Entries.split(" ");
								System.out.println(split[5]);
								int polarionCount = Integer.parseInt(split[5]);
								
								
							  
								int currentPage = 1;
								
								// Get the count from Polarion 
								for (int k = 1; k <= polarionCount; k++) {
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
										System.out.println("Findings:"+totalsum);
										driver.close();
										driver.switchTo().window(parentWindow); 
										driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='Detailview']")));
										Thread.sleep(30000);
										
										
										
										 
										
				 				//} catch (ElementNotInteractableException e) {ss
									//	System.out.println("Element not interactable: " + e.getMessage());
								//	} 

								} int	pagesofPolarion =  driver.findElements(By.xpath("//div[@id='JiraIdsTable_paginate']/span/a")).size();
								   for (int p = 1; p < pagesofPolarion; p++) {
										
									driver.findElement(By.xpath("//div[@id='JiraIdsTable_paginate']/span/a["+p+"]")).click();
									WritetoExcel.writeExcel(i ,Serialno,j, Criteria, Samples, Findings, totalsum );
									
								
								
							}								 		
								//view button close X
								driver.findElement(By.xpath("(//div/div/button[contains(text(),'X')])[2]")).click();
							} else {
								driver.findElement(By.xpath("//div[@id=\"divfindingslist\"]/table/tbody/tr[" + j + "]/td[5]/a/b")).click();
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
								WritetoExcel.writeExcel(i ,Serialno, j, Criteria, Samples, Findings, totalsum );

							}
							
						}
						 
					}
				} catch (ElementClickInterceptedException e) {
					System.out.println(" it is not Validation rules ");
				}
				
				 Questionnaire();
				
			}
		} catch ( ElementClickInterceptedException e) {
			e.printStackTrace();
		}
		

	}

	 
	public static void Questionnaire() {
		
		String qstr =  driver.findElement(By.xpath("//a[@class='nav-link parent-link active']")).getText();
		System.out.println(qstr);
		try {
			
			if (driver.findElement(By.xpath("//tr/td[contains(text(),"+qstr+".Q')]")).isDisplayed()) {
				
				List<WebElement> qRules = driver.findElements(By.xpath("//tr/td[contains(text(),"+qstr+".Q')]"));
				int noofQRules =  qRules.size();
				
			}
			
		} catch (Exception e) {
			 System.out.println("not a questionnaire");
		}
	}

	 
}
