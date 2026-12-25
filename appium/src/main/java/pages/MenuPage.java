package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;
import java.util.concurrent.TimeoutException;

public class MenuPage extends BasePage{
    private static final String MENU_BTN ="test-Menu";
    private static final String CLOSE_BTN ="test-Close";
    private static final String GEO_LOCATION = "test-GEO LOCATION";

    //hộp thoại xin quyền
    private static final String ALLOW_BTN ="new UiSelector().textContains(\"While using\");";

    public MenuPage(AndroidDriver driver) {
        super(driver);
    }
    public void openGeoLocation(){
        tap(MENU_BTN);
        tap(GEO_LOCATION);
    }

    public void allowPermission(){
        // đợi tối đa 5s => nếu k xuất hiện hộp thoại thì báo lỗi
        try {
            By allowBtn = AppiumBy.androidUIAutomator(ALLOW_BTN);
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(allowBtn))
                    .click();
        } catch (Exception e) {
            System.out.println("không tìm thâ hộp thoại");

        }
    }

    public boolean checkLocation(){
        By latitudeEle = AppiumBy.accessibilityId("test-latitude");
        // vì toạ độ đợi 1 khoảng thjowuf gian => đợi đến khi xuất hiện toạ độ
        boolean latitude = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until( d -> waitFor("test-latitude").getText().startsWith("10.77"));

        boolean longitude = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until( d -> waitFor("test-longitude").getText().startsWith("106.70"));

        return latitude && longitude;

    }

    public void setLocation(double latitude, double longitude){
        driver.executeScript("mobile: setGeoLocation", Map.of("latitude", latitude, "longitude", longitude));
    }

}
