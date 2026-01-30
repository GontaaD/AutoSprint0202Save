package org.TMDB.fragments;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;

public class MovieDescriptionFragment {
    public static final SelenideElement genres = $x("//*[@class='genres']");
}
