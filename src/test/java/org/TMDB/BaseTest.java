package org.TMDB;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverRunner;
import org.TMDB.utils.CommonActions;
import org.TMDB.utils.SecretsManager;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

public class BaseTest extends CommonActions {
    @BeforeMethod(alwaysRun = true)
    public void startBrowser(){
        Configuration.browser = "chrome";

        open(SecretsManager.get("URL"));

        WebDriverRunner.getWebDriver().manage().window().maximize();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        closeWebDriver();
    }
}
