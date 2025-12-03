import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BoardGameGeekTest {

    //Navigera till sidan boardgamegeek.com - Done
    //I sökfältet sök efter Things in Rings
    //Öppna sidan för Things in Rings
    //Klicka på ”Images”
    //Verifiera titeln på sidan
    @Test
    public void testThingsInRings(){
        WebDriver driver = new ChromeDriver();
        driver.get("http://www.boardgamegeek.com");
        driver.findElement(By.cssSelector("button.fc-cta-consent")).click();
    }
}
