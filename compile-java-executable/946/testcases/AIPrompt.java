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
public class aiprompt {

	@Test(retryAnalyzer = RetryFailedTestCases.class)
	public void aiprompt() {
		tg.openDevice();
		tg.wait(2);
		tg.aiPrompt("- Wait for the visibility of email field\n- Type in demotest in emailfield");
		tg.wait(1);
		tg.aiPrompt("- Tap on Sign up");
		tg.wait(1);
		tg.aiPrompt("- Fill the all fields data accordingly.\n");
		tg.close();
	}
}