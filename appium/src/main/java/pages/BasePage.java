package pages;

//BasePage là class cha
//- tajo môi trường device ảo
// - setup driverdo Basetest tạo ra
// -tạo các hàm dùng chung
//  + đợi có điều kiện VD: đợi xâtst hiện element
//  + đợi element sẵn sàng rồi click
//  + nhập data vào ô input
//  + scoll đến element

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected AndroidDriver driver;

    public BasePage(AndroidDriver driver) {
        this.driver = driver;
    }

    // hàm đợi có đêufu kiện
    protected WebElement waitFor(String accId) {
        return new WebDriverWait(driver, Duration.ofSeconds(60))
        .until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId(accId)));
    }

    // âmf nhập dữ liệu vào ô input
    protected  void typeText(String accID, String text) {
        WebElement element = waitFor(accID);
        //clear các giá trị cũ
        element.clear();
        element.sendKeys(text);
    }
    // hàm click, trong appium, hay dùng hàm tên là tab để nói về action click
    protected  void tap(String accId) {
        WebElement element = waitFor(accId);
        element.click();
    }
}
