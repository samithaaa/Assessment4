package utility;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	
	Properties pro;
	static FileReader fle;
	static XSSFWorkbook workbook;
	static XSSFSheet sheet;
	
	public static String readExcel(int rows,int cols) throws IOException
	{
		fle=new FileReader("C:\\Users\\Samitha Fathima\\OneDrive\\Pictures\\Desktop\\SDET\\Assessment4\\AssessmentSamitha\\src\\test\\resources\\Demoblaze.xlsx");
		workbook=new XSSFWorkbook();
		sheet=workbook.getSheetAt(0);
		return sheet.getRow(rows).getCell(cols).getStringCellValue();
		
		
	}

}
