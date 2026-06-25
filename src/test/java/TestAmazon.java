import org.jspecify.annotations.Nullable;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.swing.*;
import java.time.Duration;
import java.util.Set;

public class TestAmazon {

    public static void main(String[] args){

        //Launch the browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));


        try{
            //navigate to amazon.in
            driver.navigate().to("https://www.amazon.in/");

            //Enter search text
            WebElement searchProduct = wait.until(ExpectedConditions.elementToBeClickable(By.id("twotabsearchtextbox")));
            System.out.println("Searching for Laptop");
            searchProduct.sendKeys("laptop"+ Keys.ENTER);

            //Scroll to first product
            WebElement results = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text() = 'Results']")));
            System.out.println("Results displayed");
            WebElement firstProduct = driver.findElement(By.xpath("//div[@data-cel-widget = 'search_result_3']"));
            //"//button[@name = 'submit.addToCart']"
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);",firstProduct);
            //Adding first product to cart
            System.out.println("Adding first product to cart");
            driver.findElement(By.xpath("//button[@name = 'submit.addToCart']")).click();

            js.executeScript("window.scrollTo(0,0)");C:\Srivani_Java\Amazon

            By cartCountLocator = By.id("nav-cart-count");
            Thread.sleep(5000);
//            WebElement cartCountElement = wait.until(ExpectedConditions.visibilityOfElementLocated(cartCountLocator));
            String cartCountStr = driver.findElement(cartCountLocator).getText();
            int cartCount = Integer.parseInt(cartCountStr);
            System.out.println("Number of items in the cart " + cartCount);

            Set<String> handles = driver.getWindowHandles();
            for(String handle: handles){
                System.out.println(handle);
            }
            if(cartCount == 1){
                System.out.println("Item added successfully into the cart");
                Screenshots.takeScreenshot(driver,"PASS");
            }
            else{
                System.out.println("Item not added into cart. Please retry");
                Screenshots.takeScreenshot(driver,"FAIL");
            }

        }
        catch (Exception e){
            e.printStackTrace();
        }
        finally{
            System.out.println("Test Completed");
        }


    }
}
