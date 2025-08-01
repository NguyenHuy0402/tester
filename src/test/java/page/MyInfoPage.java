package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class MyInfoPage {
    private WebDriver driver;
    public MyInfoPage (WebDriver driver){
        this.driver=driver;
    }
    public String  fullNameForm(){
        WebElement firstName = driver.findElement(By.name("firstName"));
        WebElement lastName = driver.findElement(By.name("lastName"));
        return firstName.getAttribute("value").trim() + "" + lastName.getAttribute("value").trim();
    }
    public String geDisplayFullName(){
        return driver.findElement(By.cssSelector(".oxd-userdropdown-name")).getText().trim();
    }

    public boolean verifyMyInfo(String expectedFirstName,String expectedLastName){
        String actualFirstName = driver.findElement(By.name("firstName")).getAttribute("value").trim();
        String actualLastName = driver.findElement(By.name("lastName")).getAttribute("value").trim();
        return expectedFirstName.equals(actualFirstName) && expectedLastName.equals(actualLastName);
    }

}
