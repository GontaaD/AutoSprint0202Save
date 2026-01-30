package org.TMDB.utils;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import java.util.Random;

import static com.codeborne.selenide.Selenide.$x;

public class CommonActions {

    public static SelenideElement $ariaLabel(String value) {
        return $x("//*[@aria-label='" + value + "']");
    }

    public static SelenideElement $text(String value) {
        return $x("//*[text()='" + value + "']");
    }

    public static int getRandom(ElementsCollection elements) {
        return new Random().nextInt(elements.size());
    }
}
