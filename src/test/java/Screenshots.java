import com.google.common.io.Files;
import net.bytebuddy.asm.Advice;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.logging.FileHandler;

public class Screenshots {
    public static void takeScreenshot(WebDriver driver, String status){
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        String datetimenow = LocalDateTime.now().format(DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss"));
        File destination = new File("C:\\Srivani_Java\\Amazon\\src\\test\\java\\Screenshots\\"+status+"_"+datetimenow+".png");
        try{
           Files.copy(src,destination);
            System.out.println("Screenshot created successfully");
        } catch (IOException e) {
            System.out.println("Failed to create screenshot");
            throw new RuntimeException(e);
        } catch (Exception e) {
            System.out.println("Failed to create screenshot");
            e.printStackTrace();
        }

    }
}
