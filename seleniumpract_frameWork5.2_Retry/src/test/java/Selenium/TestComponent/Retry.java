package Selenium.TestComponent;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import Selenium.TestComponent.Retry;

public class Retry implements IRetryAnalyzer {
	int count = 0;
	int maxTry = 2;

	@Override
	public boolean retry(ITestResult result) {
		// TODO Auto-generated method stub
		if(count<maxTry) {
			count++;
			return true;
		}
		return false;
	}

}
