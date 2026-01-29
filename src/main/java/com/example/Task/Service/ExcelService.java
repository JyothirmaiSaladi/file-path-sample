package com.example.Task.Service;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Map;

public interface ExcelService {

	Object[][] readExcel(String fileName,String sheetName);
	Map<String,Object[]> classify(Object[][] data, String response);
	void saveInFile(Map<String,Object[]> classifiedData,String response) throws FileNotFoundException, Exception;
}
