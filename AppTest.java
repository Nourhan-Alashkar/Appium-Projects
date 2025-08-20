package Appium.final_test;

//import io.appium.java_client.android.AndroidDriver;
//import io.appium.java_client.android.options.UiAutomator2Options;
//import org.testng.annotations.Test;

//import java.net.URL;

//public class AppTest {

 // @Test
 // public void openWhatsApp() throws Exception {
 //   UiAutomator2Options opts = new UiAutomator2Options()
  //      .setPlatformName("Android")
  //      .setAutomationName("UiAutomator2")
 //       .setDeviceName("Medium_Phone_API_36_0")      // عدّلي لاسم الـ AVD عندك
   //     .setAppPackage("com.whatsapp")
   //     .setAppActivity("com.whatsapp.Main");

    // Appium v2: من غير /wd/hub
  //  AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), opts);

    // TODO: تفاعلاتك…
//    driver.quit();
//  }
//}

//import io.appium.java_client.android.AndroidDriver;
//import io.appium.java_client.android.options.UiAutomator2Options;
//import org.testng.annotations.Test;
//import java.net.URL;

//public class AppTest {
//  @Test
 // public void launchSettings() throws Exception {
 //   UiAutomator2Options options = new UiAutomator2Options()
  //      .setPlatformName("Android")
  //      .setAutomationName("UiAutomator2")
  //      .setDeviceName("emulator-5554")
   //     .setAppPackage("com.android.settings")
   //     .setAppActivity(".Settings")
   //     .amend("appWaitActivity", "*")
    //    .amend("noReset", true)
    //    .amend("fullReset", false)
    //    .amend("newCommandTimeout", 120);

   // AndroidDriver driver = 
    //    new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), options);

    //Thread.sleep(4000);
 //   driver.quit();
 // }
//}

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.net.HttpURLConnection;
import java.net.URL;

public class AppTest {
  @Test
  public void launchSettings() {
    AndroidDriver driver = null;
    try {
      // اختبار الوصول للسيرفر قبل إنشاء السيشن
      URL status = new URL("http://127.0.0.1:4723/wd/hub/status");
      HttpURLConnection c = (HttpURLConnection) status.openConnection();
      c.setRequestMethod("GET");
      System.out.println("Status HTTP = " + c.getResponseCode()); // لازم 200

      UiAutomator2Options opts = new UiAutomator2Options()
          .setPlatformName("Android")
          .setAutomationName("UiAutomator2")
          .setDeviceName("emulator-5554")
          .amend("udid", "emulator-5554")
          .setAppPackage("com.android.settings")
          .setAppActivity(".Settings")
          .amend("appWaitActivity", "*")
          .amend("noReset", true)
          .amend("newCommandTimeout", 120)
          .amend("adbExecTimeout", 60000)
          .amend("ignoreHiddenApiPolicyError", true);

      driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), opts);
      System.out.println("Session: " + driver.getSessionId());   // لازم يطبع قيمة
      Assert.assertNotNull(driver.getSessionId(), "Session not created");
      Thread.sleep(4000);
    } catch (Exception e) {
      e.printStackTrace();                     // هتطلع الرسالة كاملة في الكونسل
      Assert.fail("Failed: " + e.getMessage());
    } finally {
      if (driver != null) driver.quit();
    }
  }
}


