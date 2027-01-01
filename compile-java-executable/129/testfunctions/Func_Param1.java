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

class Func_Param1 {

	public static void func_param1() {
				tg.swipe(Direction.DOWN);
				tg.wait("ele_sectionclearButton1798614774520", ComparisonType.IS_VISIBLE);
				tg.click("ele_sectionclearButton1798614774520", 1);
				tg.wait(5);
				tg.wait(5);
				tg.wait(5);
	}
}