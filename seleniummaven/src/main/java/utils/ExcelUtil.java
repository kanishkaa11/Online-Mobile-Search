package utils;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {

    private static Workbook workbook;
    private static Sheet sheet;

    public static void loadExcel(String path, String sheetName) throws Exception {
        FileInputStream fis = new FileInputStream(path);
        workbook = new XSSFWorkbook(fis);
        sheet = workbook.getSheet(sheetName);

        if (sheet == null) {
            throw new RuntimeException(
                "Sheet '" + sheetName + "' not found in Excel"
            );
        }
    }

    public static String getCellData(int row, int col) {
        return sheet.getRow(row).getCell(col).toString();
    }
}
