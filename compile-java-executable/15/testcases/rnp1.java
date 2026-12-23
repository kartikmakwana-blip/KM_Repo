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
public class rnp1 {

	@Test(retryAnalyzer = RetryFailedTestCases.class)
	public void rnp1() {
		tg.openDevice();
				tg.wait("ele_fieldfullNameTextField1798006617569", ComparisonType.IS_VISIBLE);
				tg.click("ele_fieldfullNameTextField1798006617569", 1);
				tg.pageLoadStart("FullName");
				tg.wait("ele_fieldfullNameTextField1798006617569", ComparisonType.IS_VISIBLE);
				tg.type("ele_fieldfullNameTextField1798006617569", "#TGITVAR.FirstName", false);
				tg.pageLoadEnd("FullName");
				tg.wait("ele_fieldlastNameTextField1798006634925", ComparisonType.IS_VISIBLE);
				tg.click("ele_fieldlastNameTextField1798006634925", 1);
				tg.pageLoadStart("LastName");
				tg.wait("ele_fieldlastNameTextField1798006634925", ComparisonType.IS_VISIBLE);
				tg.type("ele_fieldlastNameTextField1798006634925", "#TGITVAR.LastName", false);
				tg.pageLoadEnd("LastName");
				tg.wait("ele_sectionclearButton1798006688767", ComparisonType.IS_VISIBLE);
				tg.click("ele_sectionclearButton1798006688767", 1);
				tg.check.isVisible("ele_DoneButton1798007424946");
				tg.click("ele_DoneButton1798007424946", 1);
				tg.wait("ele_buttontogglePasswordButton", ComparisonType.IS_VISIBLE);
				tg.tapByImage("ele_buttontogglePasswordButton", 0.65, "1");
		tg.close();
	}
}