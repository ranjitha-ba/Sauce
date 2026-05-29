package Practice;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo1Test {
	
	@Test(groups = "regression")
	public void demo1Test()
	{
		Reporter.log("nanna",true);
	}

}
