import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class WritetoExcel {

	public static void writeExcel(int BP ,String rlcode, int rules  , String criteria , String Samples , String findings , int Polarioncount ) throws IOException {

	 FileInputStream fis = new FileInputStream(".\\Datafiles\\demoexcel.xlsx");

		XSSFWorkbook workBook = new XSSFWorkbook(fis);
		
		XSSFSheet sheets =  workBook.createSheet("BP"+BP);
		
		XSSFRow row = sheets.createRow(0);
		row.createCell(0).setCellValue("Rlcode");
		row.createCell(1).setCellValue("Criteria");
		row.createCell(2).setCellValue("Samples");
		row.createCell(3).setCellValue("Findings");
		row.createCell(4).setCellValue("Polarioncount");
		
		

		XSSFRow row2 = sheets.createRow(rules);
		
		row2.createCell(0).setCellValue(rlcode);
		row2.createCell(1).setCellValue(criteria);
		row2.createCell(2).setCellValue(Samples);
		row2.createCell(3).setCellValue(findings);
		row2.createCell(4).setCellValue(Polarioncount);
		
		for (int i = 0; i < 5; i++) {
            sheets.autoSizeColumn(i);
        }
		
		FileOutputStream fos = new FileOutputStream(".\\Datafiles\\demoexcel.xlsx");
		workBook.write(fos);
		fos.close();
		System.out.println("print 121");
		
	}

}
