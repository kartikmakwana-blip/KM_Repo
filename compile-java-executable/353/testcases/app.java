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
public class app {

	@Test(retryAnalyzer = RetryFailedTestCases.class)
	public void app() {
		tg.openDevice();
		// Verify Android older version warning alert
		tg.clearAppData(var_AppPackage);
		tg.activateApp(var_AppPackage);
		tg.wait(2);
		tg.check.isVisible("ele_alert");
		if(tg.performAssert("ele_alert", ComparisonType.IS_VISIBLE)){
		tg.alertButton("OK");
		}
		tg.wait(2);
		tg.check.isVisible("ele_Homescreen");
		tg.printLogs("Dissmiss alert");
		tg.testFunction("LaunchWeatherApp", new Object[]{});
		// [DISABLED] START_CUSTOM_SCRIPT;
		// [DISABLED] System.out.println("Welcome to Good Weather App");
		// [DISABLED] END_CUSTOM_SCRIPT;
		// [DISABLED] tg.printLogs("custom expression run");
		// [DISABLED] tg.testFunction("SearchWeatherCity", new Object[]{});
		// [DISABLED] tg.wait(2);
		// [DISABLED] tg.tapByImage("https://production.testgrid.io/drive/file/55?user_token=5xkamnnzbiva1nrl2qd04mhz8ckwd09d", 0.65);
		// [DISABLED] tg.wait(2);
		// [DISABLED] tg.check.isVisible("ele_header");
		// [DISABLED] tg.click("ele_drawer", 1);
		// [DISABLED] tg.click("ele_GraphsCheckedTextView1796281111256", 1);
		// [DISABLED] tg.scroll("ele_Snowmm", Direction.DOWN);
		// [DISABLED] tg.wait(2);
		// [DISABLED] tg.swipe("ele_Snowmm", Direction.UP);
		// [DISABLED] tg.printLogs("swipe and scroll");
		// [DISABLED] tg.tapByImage("https://production.testgrid.io/drive/file/55?user_token=5xkamnnzbiva1nrl2qd04mhz8ckwd09d", 0.65);
		// [DISABLED] tg.check.isVisible("ele_header");
		// [DISABLED] tg.click("ele_CurrentWeatherCheckedTextView1796282062953", 1);
		// [DISABLED] tg.wait(2);
		tg.pageLoadStart("search");
		tg.startSecureBlock();
		tg.click("ele_SearchCity", 1);
		tg.type("ele_typein", var_alternateCity, true);
		tg.declare("ele_Result", "//android.widget.TextView[@text='Sūrat']");
		tg.click("ele_Result");
		tg.endSecureBlock();
		tg.pageLoadEnd("search");
		tg_String var_city = "Surat";
		var_city = tg.getElementAttribute("ele_temprature", "text", var_city);
		tg.printLogs("text");
		tg_int var_counter = 0;
		while(tg.verify.isLessThan(var_counter, var_maxRetryCount)){
		tg.printLogs("Loop Running");
		var_counter = tg.increments(var_counter, 1);
		}
		tg.printLogs("Less Than");
		// [DISABLED] while(tg.verify.isLessThanOrEqualTo(var_counter, 0)){
		// [DISABLED] tg.printLogs("Loop Running");
		// [DISABLED] var_counter = tg.increments(var_counter, 1);
		// [DISABLED] }
		// [DISABLED] tg.printLogs("Less Than or equal to");
		// [DISABLED] var_counter = tg.saveToVariable(5, var_counter);
		// [DISABLED] while(tg.verify.isGreaterThanOrEqualTo(var_counter, 2)){
		// [DISABLED] tg.printLogs("Loop Running");
		// [DISABLED] var_counter = tg.increments(var_counter, -1);
		// [DISABLED] }
		// [DISABLED] tg.printLogs("Greater than");
		// [DISABLED] tg_String var_status = "wait";
		// [DISABLED] while(tg.verify.isEqualTo(var_status, "wait")){
		// [DISABLED] tg.printLogs("waiting");
		// [DISABLED] var_counter = tg.increments(var_counter, 1);
		// [DISABLED] }
		// [DISABLED] tg.printLogs("Equal To");
		// [DISABLED] while(tg.verify.isNotEqualTo(var_counter, 3)){
		// [DISABLED] tg.printLogs("Loop Running");
		// [DISABLED] var_counter = tg.increments(var_counter, 1);
		// [DISABLED] }
		// [DISABLED] tg.printLogs("Not Equal to");
		// [DISABLED] tg_String var_city = "Ahmdabad";
		// [DISABLED] var_city = tg.getElementAttribute("Surat", "text", var_city);
		// [DISABLED] while(tg.verify.contains(var_city, "loading")){
		// [DISABLED] tg.printLogs("Loop Runnig");
		// [DISABLED] }
		tg_String var_CNAME = "Surat";
		tg_String var_heading = "City Name";
		tg_String var_CNAME1 = "Mumbai";
		tg_String var_heading1 = "City Name1";
		tg.writeToCSV("var_heading", var_heading, var_CNAME);
		tg.writeToCSV("var_heading1", var_heading1, var_CNAME1);
		// csv file created
		// csv file created succsessfully
		tg.printLogs("cvs file");
		tg.printPageSource();
		tg.wait(2);
		tg.setOrientation("LANDSCAPE");
		tg.check.isVisible("ele_Landscape1");
		tg.setOrientation("PORTRAIT");
		tg.check.isVisible("ele_protrait");
		tg_String var_Date = "2026-12-3";
		var_Date = tg.dateUtilities("{DATE[][+1d][yyyy-MM-dd]}");
		tg.printLogs(var_Date);
		tg_String var_CityName = "Surat";
		tg.printLogs("String Utility");
		tg_String var_calculation = "";
		var_calculation = tg.performCalculations("{MATH[2 + 3 ]}").toString();
		tg_String var_Cityn = "Surat";
		tg.networkAssert("apicall", var_Cityn);
		tg.clearNetworkLog();
		// [DISABLED] JSONObject var_json = tg.getJsonData("");
		// [DISABLED] 		tg.readFromAPI("json_str_api.json", var_json);
		tg.deactivateApp(var_AppPackage);
		tg.close();
	}
}