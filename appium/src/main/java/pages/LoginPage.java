package pages;

import io.appium.java_client.android.AndroidDriver;
import net.bytebuddy.asm.Advice;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static javax.swing.JOptionPane.ERROR_MESSAGE;

public class LoginPage extends BasePage {
    private static final String USERNAMEINPUT = "test-Username";
    private static final String PASSWORDINPUT = "test-Password";
    private static final String LOGINBUTTON = "test-LOGIN";
    private static final String ERROR_MESSAGE = "test-Error message";


    public LoginPage(AndroidDriver driver) {
        super(driver);
    }

    public void login(String username, String password) {
        typeText(USERNAMEINPUT, username);
        typeText(PASSWORDINPUT, password);
        tap(LOGINBUTTON);
    }

    public String getErrorMessage() {
        //B1: tìm locator cha: android.view.ViewGroups
        WebElement parent = waitFor(ERROR_MESSAGE);

        //B2 tìm textview con nằm trong locator cha: android.widget.TextView
        WebElement TextView = parent.findElement(By.className("android.widget.TextView"));
        //B3: lấy nội dung => getText()
        return TextView.getText();
    }

    // ha để kiểm tra 1 trong các locator xuất hện ( dùng cho flow logout)
    public boolean isDisplayed() {
        return waitFor(LOGINBUTTON).isDisplayed();
    }
}
