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
public class Tc1 {

	@Test(retryAnalyzer = RetryFailedTestCases.class)
	public void tc1() {
		tg.openDevice();
				tg.swipe(Direction.DOWN);
				tg.pageLoadStart("Pg1");
				tg.wait("ele_fieldfullNameTextField1798614649132", ComparisonType.IS_VISIBLE);
				tg.check.isVisible("ele_fieldfullNameTextField1798614649132");
				tg.click("ele_fieldfullNameTextField1798614649132", 1);
				tg.pageLoadEnd("Pg1");
				tg.wait("ele_fieldfullNameTextField1798614649132", ComparisonType.IS_VISIBLE);
				tg.type("ele_fieldfullNameTextField1798614649132", "#TGITVAR.FirstName", false);
				tg.wait("ele_fieldlastNameTextField1798614681081", ComparisonType.IS_VISIBLE);
				tg.check.isVisible("ele_fieldlastNameTextField1798614681081");
				tg.click("ele_fieldlastNameTextField1798614681081", 1);
				tg.wait("ele_fieldlastNameTextField1798614681081", ComparisonType.IS_VISIBLE);
				tg.type("ele_fieldlastNameTextField1798614681081", "#TGITVAR.LastName", false);
				tg.wait("ele_DoneButton1798614700609", ComparisonType.IS_VISIBLE);
				tg.click("ele_DoneButton1798614700609", 1);
				tg.wait("ele_sectionclearButton1798614774520", ComparisonType.IS_VISIBLE);
		tg.close();
	}
}