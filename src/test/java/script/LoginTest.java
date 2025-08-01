package script;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import page.LoginPage;
import utils.ExcelReader;
import java.time.Duration;



public class LoginTest extends BaseTest{
    private static final Logger logger = LogManager.getLogger(LoginTest.class);
    @DataProvider(name="loginData")//cung cấp dữ liệu đầu vào cho các test
    public Object[][] loginData(){
        String filePath = "src/test/resources/loginData.xlsx";
        String sheetName="Sheet1";
        int rowCount= 4;

        //tạo mạng 2 chiều để lưu dữ liệu
        Object[][] data =new Object[rowCount][3];
        for(int i=0;i<rowCount;i++){
            //lay du lieu cho username
            data[i][0]= ExcelReader.getCellData(filePath,sheetName,i+1,0);

            //lay du lieu cho password
            data[i][1]= ExcelReader.getCellData(filePath,sheetName,i+1,1);

            //expectedRelt
            data[i][2]= ExcelReader.getCellData(filePath,sheetName,i+1,2);

        }
        //tra du lieu
        return data;
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username,String password,String expectedResult){
       try {
           logger.info("Đang test với username: ", username);
           LoginPage loginPage = new LoginPage(driver);
           loginPage.login(username,password);

           Thread.sleep(3000);

           Boolean isLogged = driver.getCurrentUrl().contains("dashboard");
           logger.info("Kết quả thực tế");
//           if(Boolean.parseBoolean(expectedResult) == isLogged){
//               System.out.println("test pass");
//           }else {
//               System.out.println("test fail");
//           }
           //assertion
           Assert.assertEquals(isLogged,Boolean.parseBoolean(expectedResult),"Sai kết quả mong muốn");
//           System.out.println("Test pass");
           logger.info("Test pass");
       } catch (Exception e) {
           throw new RuntimeException(e);
       }
    }
}

