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
public class RNP1 {

	@Test(retryAnalyzer = RetryFailedTestCases.class)
	public void rnp1() {
		tg.openDevice();
				tg.swipe(Direction.DOWN);
				tg.wait("ele_fieldfullNameTextField1798552654100", ComparisonType.IS_VISIBLE);
				tg.click("ele_fieldfullNameTextField1798552654100", 1);
				tg.wait("ele_fieldfullNameTextField1798552654100", ComparisonType.IS_VISIBLE);
				tg.type("ele_fieldfullNameTextField1798552654100", "#TGITVAR.FirstName", false);
				tg.wait("ele_DoneButton1798552678972", ComparisonType.IS_VISIBLE);
				tg.click("ele_DoneButton1798552678972", 1);
				tg.wait("ele_sectionclearButton", ComparisonType.IS_VISIBLE);
				tg.click("ele_sectionclearButton", 1);
		// [DISABLED] 		tg.testFunction("convreplace", new Object[]{});
		tg.close();
	}
}