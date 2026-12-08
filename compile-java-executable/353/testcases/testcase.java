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
public class testcase {

	@Test(retryAnalyzer = RetryFailedTestCases.class)
	public void testcase() {
		tg.openDevice();
		tg.setOrientation("LANDSCAPE");
		tg.check.isVisible("ele_Landscape1");
		tg.setOrientation("PORTRAIT");
		tg.check.isVisible("ele_protrait");
		tg.networkAssert("apicall1");
		tg.check.isVisible("ele_cloudbehaviour");
		tg.close();
	}
}