import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AspiceMethods extends ASpice {

	public static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
	 
      
		// // Assessment Navigations
				Thread.sleep(5000);
				driver.findElement(By.xpath("//button/a[contains(text(),'View')]")).click();
				 
				
			// Dynamic xpath of BP's	 
			List<WebElement> noofBP = driver.findElements(By.xpath("//div[@id='tabsList']/ul/li"));// Bp's
			int bpCount = noofBP.size();
			System.out.println("total number of is - "+bpCount);
				  
	 			 
	
	}
	
	
	private static void Processname() {
		driver.findElement(By.xpath("//div[@class='arrow-steps clearfix']/a/span]"));//dynamic xpath of Process name
		
	}


	public static void  Vlaidationrules() {
		
		
		
		
	}
	

}
