package genericUtility;

import java.io.FileInputStream;
import java.util.Properties;

public class FileUtility 
{
	public String propertyData(String key) throws Exception
	{
		 Properties p=new Properties();
		 	FileInputStream fis=new FileInputStream("C:\\Users\\veena\\Downloads\\Shopersstack_git\\ShoppersStack\\src\\main\\resources\\CommonData.properties");
			p.load(fis);
			String value=p.getProperty(key);
			return value;
			
	}

	

}
