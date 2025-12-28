package quiz;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class App {

    public static void main(String[] args) {

        // ✅ Automatically setup ChromeDriver
        WebDriverManager.chromedriver().setup();

        // Launch browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Waits
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            // Open Quiz Application (Live Server URL)
            driver.get("file:///C:/Users/mjset/OneDrive/Desktop/QuizApp/frontend/index.html");

            System.out.println("=================================");
            System.out.println("Page URL   : " + driver.getCurrentUrl());
            System.out.println("Page Title : " + driver.getTitle());
            System.out.println("=================================");

            // Click Start Quiz
            WebElement startBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("startBtn"))
            );
            startBtn.click();
            System.out.println("Quiz Started");

            // Answer all questions
            for (int i = 1; i <= 2; i++) {

                WebElement question = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(By.id("question"))
                );
                System.out.println("Question " + i + ": " + question.getText());

                List<WebElement> options =
                        driver.findElements(By.cssSelector("#options button"));

                // Select first option
                options.get(0).click();
                System.out.println("Selected option for Question " + i);

                Thread.sleep(1500);
            }

            // Validate Result
            WebElement score = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("score"))
            );

            System.out.println("=================================");
            System.out.println("Final Result: " + score.getText());
            System.out.println("Quiz Automation Completed Successfully");
            System.out.println("=================================");

            Thread.sleep(5000);

        } catch (Exception e) {
            System.out.println("❌ Automation Failed");
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
