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

class searchweathercity {

	public static void searchweathercity() {
		tg.click("ele_SearchCity", 1);
		tg.wait(2);
		tg.type("ele_typein", var_weatherCity, true);
		tg.wait(2);
		tg.click("ele_Ahmedabad", 1);
		tg.wait(2);
		tg.check.isVisible("ele_AhmedabadIN");
		tg.printLogs("City search completed");
	}
}