import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.IOException;
import java.io.Reader;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class BaseTest {
    // dèdine địa chỉ appium server localhost
    private static final String APPIUM_SERVER = "http://127.0.0.1:4723";

    //appium ẻerver của browner stack
    private static  final String BROWERSTACK_SERVER = "https://hub.browserstack.com/wd/hub";


    private static final String APP_PATH = Paths.get("apps","Android.SauceLabs.Mobile.Sample.app.2.7.1.apk")
            .toAbsolutePath().toString();
    // đọc cấu hòinh từ config.propetrs
    private static final Properties CONFIG = loadConfig();

    protected AndroidDriver driver;

    private static Properties loadConfig() {
        Properties properties = new Properties();
        // load file phair dùng try-catch
        try (Reader reader = Files.newBufferedReader(Path.of("config.properties"), StandardCharsets.UTF_8)) {
            properties.load(reader);
        } catch (IOException e) {
            throw new IllegalStateException("không đọc đợc file config.properties");
        }
        return properties;
    }

    // tạo hàm để sử dụng các biến môi trường
    private static String config(String key) {
        String value = CONFIG.getProperty(key, CONFIG.getProperty(key));
        if(value.isEmpty()) {
            throw new IllegalStateException("Không có dữ liệu cho key: " + key);
        }
        return value;
    }

    @BeforeMethod
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
 //               .setDeviceName("emulator")
 //               .setApp(APP_PATH)
                .setAppWaitActivity("*")
                .setAppWaitDuration(Duration.ofSeconds(60))
                .setNewCommandTimeout(Duration.ofSeconds(120));


        String server;
        if (config("run.on").equalsIgnoreCase("browserstack")) {
            options.setDeviceName(config("browserstack.device")) // tên điẹn thoại trong config.properties
                    .setPlatformVersion(config("browserstack.os.version")) // phiên bản android
                    .setApp("browserstack.app");  //URL của app

            // cần thêm thông tin để connect tới brower stack
            Map<String, String> bstackOptions = new HashMap<>();
            bstackOptions.put("userName", config("browserstack.username"));
            bstackOptions.put("accessKey", config("browserstack.access.key"));
            bstackOptions.put("projectName", config("Appium Testing 18"));
            bstackOptions.put("buildName", config("Appium test"));
            bstackOptions.put("sessionName", config("Test SauceLab"));

            options.setCapability("bstackOptions", bstackOptions);
        } else if (config("run.on").equalsIgnoreCase("lambdatest")) {
            final String LAMBDATEST_HUB = "mobie-hub.lambdatest.com/wd/hub";

            Map<String, Object> ltOptions = new HashMap<>();


            ltOptions.put("deviceName", config("lambdatest.device"));
            ltOptions.put("platformVersion", config("lambdatest.os.version"));
            ltOptions.put("app", config("lambdatest.app"));
            ltOptions.put("project", "Appium Testing 18"); // lấy teen project trên lambdatest
            ltOptions.put("build", "Appium Test"); // giả lập sau sẽ lấy là build test hay build dev
            ltOptions.put("name", "Test SauceLab");
            ltOptions.put("w3c", true); // chuẩn bắt bộc của appium


            options.setCapability("lt:options", options);
            server = "https://" + config("lambdatest.username") + ":" + config("lambdatest.access.key")
                                    + "@" + LAMBDATEST_HUB;

        }
        else { //run localhost
            options.setDeviceName("emulator").setApp(APP_PATH);
            server = APPIUM_SERVER;

        }

        driver = new AndroidDriver(new URL(APPIUM_SERVER), options);

    }

    @AfterMethod (alwaysRun = true)
    public void tearDown() throws MalformedURLException {
        if (driver != null) {
            driver.quit();
        }
    }
}
