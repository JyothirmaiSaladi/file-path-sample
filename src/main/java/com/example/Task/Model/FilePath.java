package com.example.Task.Model;

public class FilePath {
	
	private String fileName;
	private String sheetName;
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public String getSheetName() {
		return sheetName;
	}
	public void setSheetName(String sheetName) {
		this.sheetName = sheetName;
	}
	public FilePath(String fileName, String sheetName) {
		super();
		this.fileName = fileName;
		this.sheetName = sheetName;
	}
	public FilePath() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "FilePath [fileName=" + fileName + ", sheetName=" + sheetName + "]";
	}
}
