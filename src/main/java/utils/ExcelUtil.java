package utils;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {
	public static Object[][] getExcelData(String fileName, String sheetName){
		String path = System.getProperty("user.dir") + "\\src\\test\\resources\\testdata\\" + fileName + ".xlsx";
		try (FileInputStream fis = new FileInputStream(path);
				Workbook workbook = new XSSFWorkbook(fis)) {
			Sheet sheet = workbook.getSheet(sheetName);
			
			int noOfRows = sheet.getPhysicalNumberOfRows();
			int noOfColumns = sheet.getRow(0).getPhysicalNumberOfCells();
			
			Object[][] data = new Object[noOfRows-1][noOfColumns];
			
			for (int i=1; i<noOfRows; i++) {
				Row row = sheet.getRow(i);
				
				for (int j=0; j< noOfColumns; j++) {
					Cell cell = row.getCell(j, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
					data[i-1][j] = getCellValue(cell);
				}
			}
			return data;
		} catch (Exception e) {
			throw new RuntimeException("No able to Load Excel File from path" + path, e);
		}
	}
	
	private static Object getCellValue(Cell cell) {
		if (cell == null) return "";
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case BOOLEAN:
                return cell.getBooleanCellValue();
            case NUMERIC:
                return String.valueOf((long) cell.getNumericCellValue());
            case BLANK:
                return "";
            default:
                return "";
        }
    }
}
