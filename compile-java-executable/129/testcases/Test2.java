import io.testgrid.listeners.TestListener;
import io.testgrid.listeners.RetryFailedTestCases;
import io.testgrid.tg;
import org.testng.annotations.*;
import app.getxray.xray.testng.annotations.XrayTest;
import io.testgrid.enums.ComparisonType;
import org.json.JSONObject;
import io.testgrid.enums.Direction;
import io.testgrid.enums.Size;
import io.testgrid.enums.Buttons;
import static io.testgrid.baseClass.driver;
import org.openqa.selenium.*;
import io.testgrid.enums.Alert;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.testng.annotations.Test;

@Listeners(TestListener.class);
public class Test2 {

	@Test(retryAnalyzer = RetryFailedTestCases.class)
    	@XrayTest(key = "TES-3")
	public void test2() {
		tg.openDevice();
				tg.wait("ele_FormNavigationBar1798785866496", ComparisonType.IS_VISIBLE);
				tg.wait("ele_fieldfullNameTextField1798614649132", ComparisonType.IS_VISIBLE);
				tg.click("ele_fieldfullNameTextField1798614649132", 1);
				tg.wait("ele_fieldfullNameTextField1798614649132", ComparisonType.IS_VISIBLE);
				tg.type("ele_fieldfullNameTextField1798614649132", "#TGITVAR.FirstName", false);
				tg.wait("ele_DoneButton1798614700609", ComparisonType.IS_VISIBLE);
				tg.click("ele_DoneButton1798614700609", 1);
				tg.wait("ele_sectionclearButton1798785918365", ComparisonType.IS_VISIBLE);
				tg.click("ele_sectionclearButton1798614774520", 1);
		tg.close();
	}
}