package org.TMDB.fragments;

import com.codeborne.selenide.ElementsCollection;
import org.TMDB.utils.CommonActions;

import static com.codeborne.selenide.Selenide.$$x;

public class SearchResultsFragment extends CommonActions {
    public static final ElementsCollection searchResultsCard = $$x("//*[@class='card style_1']");

}
