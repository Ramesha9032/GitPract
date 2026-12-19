import java.sql.Connection;

import java.sql.DriverManager;

import java.sql.SQLException;

import java.sql.Connection;

import java.sql.DriverManager;

import java.sql.ResultSet;

import java.sql.SQLException;

import java.sql.Statement;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class jdbc_connection {

public static void main(String[] args) throws SQLException, ClassNotFoundException {

// TODO Auto-generated method stub

String host="localhost";

String port= "3306";

Connection con=DriverManager.getConnection("jdbc:mysql://" + host + ":" + port + "/qadb", "root", "GithubJenkins@123");

Statement s=con.createStatement();

ResultSet rs=s.executeQuery("select * from employeeinfo where name ='Alice'");

while(rs.next())

{

	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();

driver.get("https://login.salesforce.com");

driver.findElement(By.xpath(".//*[@id='username']")).sendKeys(rs.getString("location"));

driver.findElement(By.xpath(".//*[@id='password']")).sendKeys(rs.getString("age"));

}

}

}