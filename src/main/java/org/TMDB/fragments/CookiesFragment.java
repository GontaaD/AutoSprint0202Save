package org.TMDB.fragments;

import com.codeborne.selenide.SelenideElement;
import org.TMDB.utils.CommonActions;

import static com.codeborne.selenide.Selenide.$x;

public class CookiesFragment extends CommonActions {
    public static final SelenideElement closeCookieButton = $x("//*[@id='onetrust-close-btn-container']");
}
