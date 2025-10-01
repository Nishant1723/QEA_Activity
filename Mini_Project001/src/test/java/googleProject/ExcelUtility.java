package googleProject;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;



public class ExcelUtility {
   
 
    
    public static void writeExcel(List<String> data){
        XSSFWorkbook workbook=new XSSFWorkbook();
        Sheet sheet=workbook.createSheet("Sheet1");
        Row row=sheet.createRow(0);
        row.createCell(0).setCellValue("Output");
        for (int i = 0; i < data.size() ; i++) {
            Row tempRow=sheet.createRow(i+1);
            tempRow.createCell(0).setCellValue(data.get(i));
        }
        try (FileOutputStream fis=new FileOutputStream("Output.xlsx")){
            workbook.write(fis);
            workbook.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    
}
    
 