import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class Exceldriven {

	public static void main(String[] args) throws IOException {
		 
		FileInputStream fis = new FileInputStream("C://Users//vigne//Asp_Report///SYS2_ automation Report.xlsx");
		XSSFWorkbook WB = new XSSFWorkbook(fis);

		int sheets = WB.getNumberOfSheets();
		System.out.println(sheets);

		for (int i = 0; i < sheets; i++) {

			if (WB.getSheetName(i).equalsIgnoreCase("Bp1")) {
				XSSFSheet sheet = WB.getSheetAt(i);
				
			Iterator<Row>	row =sheet.iterator();
			Row firstrow = row.next();
			Iterator<Cell> cE =firstrow.cellIterator();
			 
			while (cE.hasNext()) {
				
				Cell valuE = cE.next();
				if (valuE.getStringCellValue().equalsIgnoreCase("Serial no")) {
					
				}
				
			}
			
				
			}
		}

	}

}
