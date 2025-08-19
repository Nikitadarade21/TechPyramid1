package ApachePoi;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class Sample {
	@Test
	public void Excelfile() throws EncryptedDocumentException, IOException
	{
		String path ="./Test_Data/DWS_Testdata.xlsx";
		FileInputStream fis = new FileInputStream(new File(path));
		Workbook workbook =WorkbookFactory.create(fis);
		org.apache.poi.ss.usermodel.Sheet sheet= workbook.getSheet("Name");
		
		String data=sheet.getRow(1).getCell(1).toString();
		System.out.println(data);
		
		int rowsNo=sheet.getPhysicalNumberOfRows();
		int cellNo=sheet.getRow(0).getPhysicalNumberOfCells();
		System.out.println(rowsNo);
		System.out.println(cellNo);
		
//		for (int i = 0; i < rowsNo; i++) {
//			String cellvalue=sheet.getRow(i).getCell(0).toString();
//			System.out.println(cellvalue);
//		}
		
		for (int i = 0; i < rowsNo; i++) {
			for (int j = 0; j < cellNo; j++) {
				System.out.print(sheet.getRow(i).getCell(j).toString()+" ");
			}
			System.out.println(" ");
		}
	}
}
