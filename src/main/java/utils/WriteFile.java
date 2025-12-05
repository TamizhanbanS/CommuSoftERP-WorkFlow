package utils;

import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {
	
	public FileWriter fw;
	
	public void enterFileName(String FileName) throws IOException {
		fw =  new FileWriter("./src/test/resources/" + FileName);
	}
	
	public void writeContent(String Content) throws IOException {
		fw.write(Content);
	}
	
	public void closeFile() throws IOException {
		fw.close();
	}

}
