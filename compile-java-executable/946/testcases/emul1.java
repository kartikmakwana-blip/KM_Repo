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
public class emul1 {

	@Test(retryAnalyzer = RetryFailedTestCases.class)
	public void emul1() {
		tg.openDevice();
				tg.swipe(Direction.DOWN);
				tg.wait("ele_EnteremailaddressEditText1796363237696", ComparisonType.IS_VISIBLE);
				tg.click("ele_EnteremailaddressEditText1796363237696", 1);
				tg.wait("ele_EnterpasswordEditText1796363251547", ComparisonType.IS_VISIBLE);
				tg.click("ele_EnterpasswordEditText1796363251547", 1);
				tg.wait("ele_EnterpasswordEditText1796363251547", ComparisonType.IS_VISIBLE);
				tg.type("ele_EnterpasswordEditText1796363251547", "password", true);
				tg.wait("ele_FrameLayout1796370936838", ComparisonType.IS_VISIBLE);
				tg.click("ele_FrameLayout1796370936838", 1);
				tg.wait("ele_WalkStepRunandEarnTextView1796370959371", ComparisonType.IS_VISIBLE);
		tg.close();
	}
}