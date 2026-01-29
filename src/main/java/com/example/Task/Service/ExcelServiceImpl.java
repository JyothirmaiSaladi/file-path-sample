package com.example.Task.Service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

@Service
public class ExcelServiceImpl implements ExcelService{
	
//	@Autowired
//	private ExcelRepository excelRepository;
	
	public static XSSFWorkbook workbook;
	public static XSSFSheet sheet;
    static XSSFRow row;
    static XSSFCell cell;
    static CellType cell1;
    
    
//	public ExcelServiceImpl() {
//		super();
//		// TODO Auto-generated constructor stub
//		FileOutputStream out = new FileOutputStream(new File("ResultReport.xlsx"));
//	}

	@Override
	public Object[][] readExcel(String fileName, String sheetName) {
		// TODO Auto-generated method stub
	        String tabData[][] = null;
	        try {
	            FileInputStream file = new FileInputStream(fileName);
	            workbook = new XSSFWorkbook(file);
	            sheet = workbook.getSheet(sheetName);
	            Row nextRow = sheet.getRow(0);
	            int rowCount = sheet.getLastRowNum();
	            int columnCount = nextRow.getLastCellNum();
	            System.out.println("rowsize: "+rowCount);
	            System.out.println("columnSize: "+columnCount);
	            tabData= new String[rowCount][columnCount];
	            for(int i=1;i<=rowCount;i++) {
	                for(int j=0;j<columnCount-1;j++) {
	                    cell = sheet.getRow(i).getCell(j);
	                    cell.setCellType(CellType.STRING);
	                    tabData[i-1][j] = cell.getStringCellValue().trim();
	                }
	                
	                tabData[i-1][3] = sheet.getRow(i).getCell(3).toString();
//	                System.out.println(cv);
	            }
	            
	        }
	        catch(Exception e) {
	            e.printStackTrace();
	        }
	        return tabData;
	}
	
	@Override
	public Map<String, Object[]> classify(Object[][] tabdata, String response) {
		// TODO Auto-generated method stub
//		System.out.println("which data: "+response);
		Map<String,Object[]> classifiedData = new TreeMap<String,Object[]>();
		int j=0;
		 for(int i=0;i<tabdata.length;i++) {
			 int present =0;
//	        	System.out.println(tabdata[i][2]);
	        	if(tabdata[i][2].equals(response)) {
//	        		System.out.println("equals");
	        		for(String str:classifiedData.keySet()) {
//	        			System.out.println("classifiedData.get(str)[1]");
	        			if(classifiedData.get(str)[1].equals(tabdata[i][1]) && classifiedData.get(str)[3].equals(tabdata[i][3])) {
//	        				System.out.println("i value: "+i);
	        				present=1;
	        			}
	        		}
	        		if(present ==0)
	        			classifiedData.put(Integer.toString(j++), new Object[] {tabdata[i][0],tabdata[i][1],tabdata[i][2],tabdata[i][3]});
	        	}
	       }
		 return classifiedData;
	}

//	@Override
	public void saveInFile(Map<String, Object[]> classifiedData, String response) throws Exception  {
		// TODO Auto-generated method stub
		sheet= workbook.createSheet(response+" Data ");
		Set<String> keyid = classifiedData.keySet();
		int rowid = 0;
		for (String key : keyid) {
			row = sheet.createRow(rowid++);
			Object[] objectArr = classifiedData.get(key);
			int cellid = 0;

			for (Object obj : objectArr) {
				Cell cell = row.createCell(cellid++);
				cell.setCellValue((String)obj);
			}
		}
		FileOutputStream out = new FileOutputStream(new File("ResultReport.xlsx"));
		workbook.write(out);
	}

}
