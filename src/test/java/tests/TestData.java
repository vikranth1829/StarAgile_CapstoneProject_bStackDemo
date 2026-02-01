package tests;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;

import com.StarAgile.bStackDemo.Utils.BaseTest;
import com.StarAgile.bStackDemo.Utils.ConfigReader;

public class TestData extends BaseTest{
	
	private static Properties prop;
	
	@BeforeClass
	public void loadConfig()
	{
		prop = new Properties();
		try {
			FileInputStream fis =new FileInputStream("src/test/resources/Config.properties");
			prop.load(fis);
			fis.close();
		}catch(IOException e) {
			e.printStackTrace();
		}	
	}
	
	@DataProvider(name="ValidLoginTestData")
	public Object[][] validLoginCredentials()
	{
		ConfigReader config=ConfigReader.getInstace();
		return new Object[][] {{config.getValidUsername1(),config.getvalidpassword1()}};
	}
	
	@DataProvider(name="InvalidUsernameLoginTestData")
	public Object[][] ivalidUsernameLoginCredentials()
	{
		ConfigReader config=ConfigReader.getInstace();
		return new Object[][] {{config.getinvalidusername1(),config.getvalidpassword1()}};
	}
	
	@DataProvider(name="InvalidPasswordLoginTestData")
	public Object[][] ivalidPasswordLoginCredentials()
	{
		ConfigReader config = ConfigReader.getInstace();
		return new Object[][] {{config.getValidUsername1(),config.getinvalidpassword1()}};
	}
	
	@DataProvider(name="SingleProductName")
	public Object[][] singleProductSelect()
	{
		ConfigReader config = ConfigReader.getInstace();
		return new Object[][] {{config.getValidUsername1(),config.getvalidpassword1(),config.getsingleproductname1(),
								config.getvalidfirstame(),config.getvalidlastname(),config.getvalidaddress(),
								config.getvalidstate(),config.getvalidpostalcode()}};
	}
	
	
	@DataProvider(name="multipleproductadd")
	public Object[][] multipleprodcutadd()
	{
		ConfigReader config = ConfigReader.getInstace();
		return new Object[][] {{config.getValidUsername1(),config.getvalidpassword1(),
								config.getmultipleproductname1(),config.getmultipleproductname2(),config.getnoofproducts()}};
	}
	
	@DataProvider(name="completevalidtestdate")
	public Object[][] completevalidtestdata()
	{
		ConfigReader config = ConfigReader.getInstace();
		return new Object[][]  {{config.getValidUsername1(),config.getvalidpassword1(),config.getsingleproductname1(),
								config.getvalidfirstame(),config.getvalidlastname(),config.getvalidaddress(),config.getvalidstate(),config.getvalidpostalcode()}};
	}
	
	@DataProvider(name="OnlySingleProductName")
	public Object[][]OnlySingleProductName()
	{
		ConfigReader config = ConfigReader.getInstace();
		return new Object[][]  {{config.getValidUsername1(),config.getvalidpassword1(),config.getsingleproductname1()}};
	}
}
