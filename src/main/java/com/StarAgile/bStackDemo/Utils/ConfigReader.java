package com.StarAgile.bStackDemo.Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	private Properties prop;
	private static ConfigReader configReader;
	
	private ConfigReader(){
		prop = new Properties();
		try {
			FileInputStream fis =new FileInputStream("src/test/resources/Config.properties");
			prop.load(fis);
			fis.close();
		}catch(IOException e) {
			e.printStackTrace();
		}	
	}
	
	public static ConfigReader getInstace(){
		if(configReader==null)
		{
			configReader=new ConfigReader();
		}
		return configReader;
	}
	
	public String getBrowser(){
		return prop.getProperty("browser");
	}
	
	public String getSigninUrl(){
		return prop.getProperty("signinurl");
	}

	public String getProductPageUrl(){
		return prop.getProperty("productpageurl");
	}
	
	public String getValidUsername1(){
		return prop.getProperty("validusername1");
	}
	
	public String getvalidpassword1(){
		return prop.getProperty("validpassword1");
	}
	
	public String getemptyusername(){
		return prop.getProperty("emptyusername");
	}
	
	public String getemprtypassword(){
		return prop.getProperty("emptypassword");
	}
	
	public String getinvalidusername1(){
		return prop.getProperty("invalidusername1");
	}
	
	public String getinvalidpassword1() {
		return prop.getProperty("invalidpassword1");
	}
	
	public String getsingleproductname1() {
		return prop.getProperty("singleproductname1");
	}
	
	public String getmultipleproductname1() {
		return prop.getProperty("multipleproductname1");
	}
	
	public String getmultipleproductname2() {
		return prop.getProperty("multipleproductname2");
	}
	
	public String getnoofproducts() {
		return prop.getProperty("noofproducts");
	}
	
	public String getvalidfirstame(){
		return prop.getProperty("validfirstname1");
	}
	
	public String getvalidlastname(){
		return prop.getProperty("validlastname1");
	}
	
	public String getvalidaddress(){
		return prop.getProperty("validaddress1");
	}
	
	public String getvalidstate() {
		return prop.getProperty("validstate1");
	}
	
	public String getvalidpostalcode() {
		return prop.getProperty("validpostalcode");
	}
	
	public String getemptyfirstname() {
		return prop.getProperty("emptyfirstname");
	}
	
	public String getemptylastname() {
		return prop.getProperty("emptylastname");
	}
	
	public String getemptyaddress() {
		return prop.getProperty("emotyaddress");
	}
	
	public String getemptystate() {
		return prop.getProperty("emptystate");
	}
	
	public String getemptypostalcode() {
		return prop.getProperty("emptypostalcode");
	}
}
