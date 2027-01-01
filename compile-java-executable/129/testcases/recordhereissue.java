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
public class recordhereissue {

	@Test(retryAnalyzer = RetryFailedTestCases.class)
	public void recordhereissue() {
		tg.openDevice();
				tg.swipe(Direction.DOWN);
				tg.wait("ele_sectionclearButton1798614774520", ComparisonType.IS_VISIBLE);
				tg.click("ele_sectionclearButton1798614774520", 1);
				tg.wait("ele_fieldfullNameTextField1798614649132", ComparisonType.IS_VISIBLE);
				tg.click("ele_fieldfullNameTextField1798614649132", 1);
				tg.wait("ele_fieldfullNameTextField1798614649132", ComparisonType.IS_VISIBLE);
				tg.type("ele_fieldfullNameTextField1798614649132", "fjdfhdjfhdj", false);
				tg.wait("ele_fieldfirstNameTextField1798788547313", ComparisonType.IS_VISIBLE);
				tg.click("ele_fieldfirstNameTextField1798788547313", 1);
				tg.wait("ele_fieldfirstNameTextField1798788547313", ComparisonType.IS_VISIBLE);
				tg.type("ele_fieldfirstNameTextField1798788547313", "firsstttttt", false);
		// [DISABLED] 		tg.wait("ele_sectionclearButton1798614774520", ComparisonType.IS_VISIBLE);
		// [DISABLED] 		tg.click("ele_sectionclearButton1798614774520", 1);
		// [DISABLED] 		tg.wait("ele_DoneButton1798614700609", ComparisonType.IS_VISIBLE);
				tg.click("ele_DoneButton1798614700609", 1);
				tg.wait("ele_sectionclearButton1798614774520", ComparisonType.IS_VISIBLE);
				tg.click("ele_sectionclearButton1798614774520", 1);
		tg.close();
	}
}