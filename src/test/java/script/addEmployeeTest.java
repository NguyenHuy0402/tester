package script;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import page.AddEmployee;
import page.DashboardPage;
import page.LoginPage;
import utils.ExcelReader;
import utils.ScreenshotUtil;
import utils.DriverFactory;

import java.time.Duration;

public class addEmployeeTest extends BaseTest{
//    public static void main(String[] args) {
////        WebDriverManager.chromedriver().setup();
////        WebDriver driver = new ChromeDriver();
////        driver.manage().window().maximize();
//
//        WebDriver driver = DriverFactory.getDriver();
//
//        try {
//
//        } catch (Exception e) {
//            System.out.println("Loi: "+ e.getMessage());
//            ScreenshotUtil.captureScreenshot(driver,"addEmployeeTest");
//        } finally {
//            driver.quit();
//        }
//    }
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
@Test
    public void AddEmployee(){
        // lop loginpage
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//    wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin","admin123");

//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='PIM']")));(chuyen qua dashboard)
        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.gotoPimPage();
        System.out.println("chuyen huong sang PIM thanh cong");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Add Employee']")));
        AddEmployee addEmployee = new AddEmployee(driver);
        addEmployee.gotoAddEmployee();
        System.out.println("Chuyen huong thanh cong");

        String filePath ="src/test/resources/testdata.xlsx";
        String firstName = ExcelReader.getCellData(filePath, "sheet1", 1, 0);//dòng 2(có vị trí index 1)l; cột 1/A (vị trí index 0)
        String lastName = ExcelReader.getCellData(filePath, "sheet1", 1,1);//dòng 2(có vị trí index 1)l; cột 2/B (vị trí index 1)
        String EmpId = addEmployee.addNewEmployee(firstName,lastName);
        System.out.println("Them thanh cong");

        Boolean isVerify = addEmployee.verifyNewEmployee(firstName,lastName,EmpId);
        if(isVerify){
            System.out.println("Ket qua trung khop");
        }else {
            System.out.println("Ket qua khong trung khop");
        }
    }
}
