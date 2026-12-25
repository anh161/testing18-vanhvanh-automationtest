package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductPage extends BasePage{
    private static final String PRODUCT_SCROLL = "test-PRODUCTS";
    private static final String ADD_TO_CARD_BTN = "test-ADD TO CART";
    private static final String CART_ICON = "test-Cart";
    private static final String MENU_BTN = "test-Menu";
    private static final String LOGOUT_BTN = "test-LOGOUT";
    private static final String CHECKOUT_BTN = "test-CHECKOUT";
    private static final String FRISTNAME_INPUT = "test-First Name";
    private static final String LASTNAME_INPUT = "test-Last Name";
    private static final String ZIPCODE_INPUT = "test-Zip/Postal Code";
    private static final String CONTINUE_BTN = "test-CONTINUE";
    private static final String FINISH_BTN = "test-FINISH";
    private static final String FOOTER = "//android.widget.TextView[@text=\"© 2026 Sauce Labs. All Rights Reserved.\"]";


    //private static final String FOOTER

    public ProductPage(AndroidDriver driver) {
        super(driver);
    }

    public void checkout(String firstName,  String lastName, String zipCode) {
        tap(CART_ICON);
        tap(CHECKOUT_BTN);
        typeText(FRISTNAME_INPUT, firstName);
        typeText(LASTNAME_INPUT, lastName);
        typeText(ZIPCODE_INPUT, zipCode);
        tap(CONTINUE_BTN);
        // vì nút finish btn bị che lên cần scroll tới nút finish
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))"
                + ".scrollIntoView(new UiSelector().description(\"test-FINISH\"))"
        ));
        tap(FINISH_BTN);

    }

    public  void logout() {
        tap(MENU_BTN);
        tap(LOGOUT_BTN);
    }

    public  boolean isDisplayed() {
        By element = AppiumBy.accessibilityId(PRODUCT_SCROLL);
       WebElement producSroll = new WebDriverWait(driver, Duration.ofSeconds(30))
        .until(ExpectedConditions.visibilityOfElementLocated(element));

       return producSroll.isDisplayed();
    }

    // add sản phẩm đầu tiên vào giỏ hàng
    public void addFirstProduct() {
        tap(ADD_TO_CARD_BTN);
    }

    public int getCartCount() {
        WebElement cartIcon = waitFor(CART_ICON);
       // List<WebElement> badges = cartIcon.findElements(By.className("android.widget.TextView"));
        WebElement element = cartIcon.findElement(By.className("android.widget.TextView"));
        return Integer.parseInt(element.getText());

    }

    public void scollTo() { //hàm scroll xuống cuối cùng
        // B1: tìm vùng có thể scroll được => new UiScrollable(new UiSelection().scrollable(true))
        String scrollArea = "new UiScrollable(new UiSelection().scrollable(true))";

        String target =
                ".scrollIntoView(new UiSelector().text(\"© 2026 Sauce Labs. All Rights Reserved.\"))";

        String scrollCommand = scrollArea + target;

        driver.findElement(AppiumBy.androidUIAutomator(scrollCommand));

    }

}
