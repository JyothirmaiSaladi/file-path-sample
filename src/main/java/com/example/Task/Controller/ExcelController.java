package com.example.Task.Controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Task.Model.FilePath;
//import com.example.Task.Model.Path;
import com.example.Task.Service.ExcelService;
 
@RestController
public class ExcelController {

	static Object[][] tabData = null;
	static Map<String,Object[]> data = null;
	
	@Autowired
	private ExcelService excelService;
	
	@PostMapping("excel")
	public String readData(@RequestBody FilePath filePath) {
		tabData=excelService.readExcel(filePath.getFileName(),filePath.getSheetName());
		System.out.println(tabData[1][1]);
		System.out.println(filePath.toString());
		return "success";
	}
	
//	@ModelAttribute
	@GetMapping("excel/{response}")
	public String getData(@RequestBody FilePath filePath,@PathVariable String response) {
		String msg= readData(filePath);
		System.out.println("[0][0] value:"+tabData[0][0]);
		System.out.println("[0][1] value:"+tabData[0][1]);
		System.out.println("[0][2] value:"+tabData[0][2]);
		System.out.println("[1][0] value:"+tabData[1][0]);
		data= excelService.classify(tabData, response);
		System.out.println(data.size());
		return "success";
	}
	
	@PostMapping("excel/{response}/file")
	public String saveFile(@RequestBody FilePath filePath,@PathVariable String response) throws Exception {
		String msg = getData(filePath,response);
		excelService.saveInFile(data, response);
		return "success";
		
	}
}
