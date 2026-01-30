package org.TMDB.fragments;

import com.codeborne.selenide.SelenideElement;
import lombok.AllArgsConstructor;
import org.TMDB.utils.CommonActions;

public class HeaderFragment extends CommonActions {

    private final SelenideElement movieCategoryLocator = $ariaLabel("Фільми");

    @AllArgsConstructor
    public enum MovieCategory {
        POPULAR("Популярні"),
        NOW_IN_THE_CINEMA("Зараз у кіно"),
        EXPECTED("Очікувані"),
        RATING("Рейтингові");

        private final String subCategoryLocator;

        public SelenideElement getSubCategoryLocator(){
            return $ariaLabel(subCategoryLocator);
        }
    }

    public void openMovieCategory(MovieCategory category) {
        movieCategoryLocator.hover();
        category.getSubCategoryLocator().click();
    }
}