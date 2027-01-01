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

class replacefunc {

	public static void replacefunc() {
				tg.wait(1);
				tg.wait("ele_fullnamefield1798607026152", ComparisonType.IS_VISIBLE, 30);
				tg.click("ele_fullnamefield1798607026152", 1);
				tg.type("ele_fullnamefield1798607026152", "DemoFull", false);
				tg.wait(2);
				tg.click("ele_firstnamefield1798607053547", 1);
				tg.type("ele_firstnamefield1798607053547", "DemoFirst", false);
				tg.wait("ele_donekeyboardbutton1798607063603", ComparisonType.IS_VISIBLE, 30);
				tg.click("ele_donekeyboardbutton1798607063603", 1);
				tg.wait("ele_clearbutton1798607591656", ComparisonType.IS_VISIBLE, 30);
				tg.click("ele_clearbutton1798607591656", 1);
				tg.wait("ele_controlstab1798609163136", ComparisonType.IS_VISIBLE, 30);
				tg.click("ele_controlstab1798609163136", 1);
				tg.wait("ele_maleoption1798609171694", ComparisonType.IS_VISIBLE, 30);
				tg.click("ele_femaleradiobutton1798609173879", 1);
				tg.wait("ele_femaleradiobutton1798609173879", ComparisonType.IS_VISIBLE, 30);
				tg.check.isVisible("ele_femaleradiobutton1798609173879");
	}
}