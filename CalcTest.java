package Appium.final_test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;




public class CalcTest {

    @Test
    public void calcu() {
    	
    	//AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), opts);

    	//AndroidDriver<WebElement> driver = null; 
    	//AndroidDriver<WebElement> driver = null;
        try {
            // 1) اختبار السيرفر
            URL status = new URL("http://127.0.0.1:4723/wd/hub/status");
            HttpURLConnection c = (HttpURLConnection) status.openConnection();
            c.setRequestMethod("GET");
            System.out.println("Status HTTP = " + c.getResponseCode()); // لازم 200

            // 2) Capabilities
            UiAutomator2Options opts = new UiAutomator2Options()
                    .setPlatformName("Android")
                    .setAutomationName("UiAutomator2")
                    .setDeviceName("emulator-5554")
                    .amend("udid", "emulator-5554")
                    .setAppPackage("com.google.android.calculator")   // لو الجهاز مختلف راجعي السطر ده
                    .setAppActivity("com.android.calculator2.Calculator")
                    .amend("noReset", true)
                    .amend("newCommandTimeout", 120);

            // 3) إنشاء السيشن
            AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), opts);
            Assert.assertNotNull(driver.getSessionId(), "Session not created");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // 4) خطوات التيست: 2 + 3 =
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.id("digit_2"))).click();
            driver.findElement(AppiumBy.id("op_add")).click();
            driver.findElement(AppiumBy.id("digit_3")).click();
            driver.findElement(AppiumBy.id("eq")).click();

            // 5) قراءة النتيجة (جرّبي IDs مختلفة حسب الجهاز)
            String resultText = "";
            String[] possibleResultIds = new String[] {
                    "com.android.calculator2:id/result",
                    "com.android.calculator2:id/formula",
                    "result",                 // بعض الرومات
                    "result_final",           // بعض الأجهزة المعدلة
                    "com.sec.android.app.popupcalculator:id/txtCalc" // سامسونج
            };

            for (String id : possibleResultIds) {
                try {
                    WebElement resEl = driver.findElement(AppiumBy.id(id));
                    resultText = resEl.getText();
                    if (resultText != null && !resultText.isEmpty()) break;
                } catch (Exception ignore) { }
            }

            System.out.println("Result: " + resultText);
            // أحيانًا الآلة الحاسبة بتعرض "2+3=5" أو مسافات، فنظّفي النص لو لزم:
            resultText = resultText.replaceAll("\\s+", "").replace("=", "");

            Assert.assertTrue(resultText.contains("5"), "Calculation is incorrect! Actual: " + resultText);

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Failed: " + e.getMessage());
        } finally {
           
        	//if (driver != null) driver.quit();
        }
    }
}
