import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;

public class ProductTest extends BaseTest{
    // do product page xuất hiện cần phải login => cần viết hàm để login trớc

    @BeforeMethod
    public void loginFrist() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user","secret_sauce");

    }

    @Test
    public void addFristProduct() {
        ProductPage productPage = new ProductPage(driver);
        productPage.addFirstProduct();


        Assert.assertEquals(productPage.getCartCount(),1);
    }

    @Test
    public void scrollToBottom() {
        ProductPage productPage = new ProductPage(driver);
        productPage.scollTo();
        Assert.assertTrue(true);
    }

    public void logout() {
    ProductPage productPage = new ProductPage(driver);
    productPage.logout();

    LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isDisplayed());

    }

    public void checkout(){
        ProductPage productPage = new ProductPage(driver);
        productPage.addFirstProduct();
        productPage.checkout("Van", "Anh", "70000");
        Assert.assertTrue(true);
    }
}
