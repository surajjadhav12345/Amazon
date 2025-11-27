package utils;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    public static String[] getCredentials(String filePath, int rowIndex) throws IOException {
        FileInputStream fis = new FileInputStream(filePath);
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheetAt(0);
        Row row = sheet.getRow(rowIndex);

        String username = "";
        Cell userCell = row.getCell(0);
        if (userCell.getCellType() == CellType.STRING) {
            username = userCell.getStringCellValue();
        } else if (userCell.getCellType() == CellType.NUMERIC) {
            username = String.valueOf((long) userCell.getNumericCellValue());
        }

        String password = row.getCell(1).getStringCellValue();
        workbook.close();
        return new String[]{username, password};
    }
}