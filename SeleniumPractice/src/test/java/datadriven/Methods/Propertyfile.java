package datadriven.Methods;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Propertyfile {
	public String readData(String key) throws IOException {
		FileInputStream f=new FileInputStream("./src/test/resources/testdata/commondata.property");
		Properties p=new Properties();
		p.load(f);
		String data = p.getProperty(key);
		return data;
	}

}
