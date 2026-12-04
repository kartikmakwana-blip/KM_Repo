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
public class netwassert {

	@Test(retryAnalyzer = RetryFailedTestCases.class)
	public void netwassert() {
		tg.openDevice();
		tg.alertButton("OK");
		tg.wait(1);
		tg.alertButton("Allow");
		tg.wait("ele_mainmenurefreshTextView1796364665173", ComparisonType.IS_VISIBLE);
		tg.click("ele_mainmenurefreshTextView1796364665173", 1);
		tg.swipe(Direction.DOWN);
		tg_Double var_dbl = 51.5;
		tg.networkAssert("CallAPI", var_dbl);
		tg.close();
	}
}