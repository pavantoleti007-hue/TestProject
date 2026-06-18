package MavenProj.MavenProj;
 
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
 
import java.time.Duration;
import java.util.List;
 
public class SpiceJetExample {
 
    public static void main(String[] args) throws InterruptedException {
 
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.spicejet.com/");
 
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
 
        Thread.sleep(5000); // allow full page load
 
        //FROM CITY
        wait.until(ExpectedConditions.elementToBeClickable(
        		By.xpath("//div[@data-testid='to-testID-origin']")
        )).click();
 
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(text(),'Hyderabad')]")
        )).click();
 
        Thread.sleep(2000);
        
        //TO CITY
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@data-testid='to-testID-destination']")
        )).click();
 
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(text(),'Delhi')]")
        )).click();
 
        
        Thread.sleep(2000);
        
        //OPEN DATE CALENDAR
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@data-testid,'departure-date')]")
        )).click();
 
        
        
        //SELECT ANY AVAILABLE DATE (DYNAMIC)
        List<WebElement> dates = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.xpath("//div[@role='gridcell' or @tabindex='0']")
                )
        );

        for (WebElement d : dates) {
            if (d.isDisplayed() && d.isEnabled()) {
                try {
                    d.click();
                    break;
                } catch (Exception ignored) {}
            }
        }
 
        Thread.sleep(2000);
        
        //PASSENGERS
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@data-testid='home-page-travellers']")
        )).click();      
 
        
        
        //DONE BUTTON (FIXED)
        WebElement done = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@data-testid='home-page-travellers-done-cta']")
        ));
 
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", done);
 
        
        
        //FORCE CLOSE POPUP (important fix)
        driver.findElement(By.xpath("//body")).click();
        Thread.sleep(2000);
 
        
        //SEARCH BUTTON (FINAL FIX)
        WebElement search = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//div[contains(text(),'Search Flights')]")
        ));
 
        // scroll + JS click
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", search);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", search);
 
        System.out.println("✅ FINAL SUCCESS: Full automation completed");
    }
}