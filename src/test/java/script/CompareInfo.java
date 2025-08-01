package script;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import page.DashboardPage;
import page.LoginPage;
import page.MyInfoPage;

public class CompareInfo {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        try{

            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            Thread.sleep(3000);

            //dang nhap
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login("Admin","admin123");
            Thread.sleep(4000);

            DashboardPage dashboardPage = new DashboardPage(driver);
            dashboardPage.gotoMyInfoPage();
            Thread.sleep(4000);

            MyInfoPage myInfoPage = new MyInfoPage(driver);
            String fullNameForm = myInfoPage.fullNameForm();
            String fullNameDisplay = myInfoPage.geDisplayFullName();

            if (fullNameDisplay.equalsIgnoreCase(fullNameDisplay)){
                System.out.println("Ket qua trung khop");
            }else {
                System.out.println("Ket qua khong trung khop");
            }


        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            driver.quit();
        }
    }
}
