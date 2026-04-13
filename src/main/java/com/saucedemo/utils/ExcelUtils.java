package com.saucedemo.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Utility class for reading Excel files using Apache POI.
 * Supports reading data from .xlsx files and converting them to Maps for data-driven testing.
 */
public class ExcelUtils {

    private static final Logger logger = LogManager.getLogger(ExcelUtils.class);

    /**
     * Reads data from an Excel file and returns as a list of maps.
     * First row is assumed to be headers.
     *
     * @param filePath the path to the Excel file
     * @param sheetName the name of the sheet to read
     * @return List of Maps where each map represents one row
     */
    public static List<Map<String, String>> readExcelData(String filePath, String sheetName) {
        logger.debug("Reading Excel data from: " + filePath + ", sheet: " + sheetName);
        List<Map<String, String>> dataList = new ArrayList<>();

        try {
            File file = new File(filePath);
            FileInputStream fis = new FileInputStream(file);
            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                logger.error("Sheet not found: " + sheetName);
                fis.close();
                workbook.close();
                throw new IllegalArgumentException("Sheet '" + sheetName + "' not found in workbook");
            }

            Row headerRow = sheet.getRow(0);
            List<String> headers = new ArrayList<>();

            if (headerRow != null) {
                for (Cell cell : headerRow) {
                    headers.add(getCellValue(cell));
                }
            }

            for (int rowNum = 1; rowNum <= sheet.getLastRowNum(); rowNum++) {
                Row row = sheet.getRow(rowNum);
                if (row == null || row.getCell(0) == null || row.getCell(0).toString().trim().isEmpty()) {
                    continue;
                }

                Map<String, String> rowData = new HashMap<>();
                for (int colNum = 0; colNum < headers.size(); colNum++) {
                    Cell cell = row.getCell(colNum);
                    String value = getCellValue(cell);
                    rowData.put(headers.get(colNum), value);
                }
                dataList.add(rowData);
            }

            fis.close();
            workbook.close();
            logger.info("Excel data read successfully. Total rows: " + dataList.size());

        } catch (IOException e) {
            logger.error("Error reading Excel file: " + e.getMessage(), e);
            throw new RuntimeException("Failed to read Excel file: " + e.getMessage());
        }

        return dataList;
    }

    /**
     * Reads data for all sheets and returns as a map of sheet name to data list.
     *
     * @param filePath the path to the Excel file
     * @return Map where key is sheet name and value is list of row data maps
     */
    public static Map<String, List<Map<String, String>>> readAllSheets(String filePath) {
        logger.debug("Reading all sheets from Excel file: " + filePath);
        Map<String, List<Map<String, String>>> allSheetsData = new HashMap<>();

        try {
            File file = new File(filePath);
            FileInputStream fis = new FileInputStream(file);
            Workbook workbook = new XSSFWorkbook(fis);

            for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
                Sheet sheet = workbook.getSheetAt(i);
                String sheetName = sheet.getSheetName();
                List<Map<String, String>> sheetData = readExcelData(filePath, sheetName);
                allSheetsData.put(sheetName, sheetData);
            }

            fis.close();
            workbook.close();
            logger.info("All sheets read successfully. Total sheets: " + allSheetsData.size());

        } catch (IOException e) {
            logger.error("Error reading Excel sheets: " + e.getMessage(), e);
            throw new RuntimeException("Failed to read Excel file: " + e.getMessage());
        }

        return allSheetsData;
    }

    /**
     * Gets the string value from a cell, handling different cell types.
     *
     * @param cell the Cell to read from
     * @return the cell value as String
     */
    private static String getCellValue(Cell cell) {
        if (cell == null) {
            return "";
        }

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                double numericValue = cell.getNumericCellValue();
                if (numericValue == (long) numericValue) {
                    return String.valueOf((long) numericValue);
                } else {
                    return String.valueOf(numericValue);
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case BLANK:
                return "";
            default:
                return cell.toString();
        }
    }

    /**
     * Gets the number of rows in a sheet (excluding header).
     *
     * @param filePath the path to the Excel file
     * @param sheetName the sheet name
     * @return the row count
     */
    public static int getRowCount(String filePath, String sheetName) {
        try {
            File file = new File(filePath);
            FileInputStream fis = new FileInputStream(file);
            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheet(sheetName);
            int rowCount = sheet.getLastRowNum();
            fis.close();
            workbook.close();
            return rowCount;
        } catch (IOException e) {
            logger.error("Error getting row count: " + e.getMessage(), e);
            return 0;
        }
    }
}
