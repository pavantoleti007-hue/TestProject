package MavenProj.MavenProj;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import Util.BaseClass;
public class PropertiesDemo extends BaseClass{

	public static void main(String[] args) throws IOException{
		FileInputStream fis=new FileInputStream("C:\\Users\\TO20695812\\eclipse-workspace\\MavenProj\\src\\main\\java\\Util\\DataProperties");
		Properties prop=new Properties();
		prop.load(fis);
		String browser=prop.getProperty("browser");
		System.out.println(browser);
	}

}
