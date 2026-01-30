package org.TMDB.fragments;

import com.codeborne.selenide.SelenideElement;
import lombok.AllArgsConstructor;
import org.TMDB.utils.CommonActions;

public class SeriesDropdownFragment extends CommonActions {

    @AllArgsConstructor
    public enum SeriesCategory {
        POPULAR("Популярні"),
        TODAY_ON_THE_AIR("Сьогодні в ефірі"),
        NOW_ON_TV("Зараз на ТБ"),
        RATING("Рейтингові");

        private final String name;

        public SelenideElement getMovieCategory(SeriesCategory category) {
            return $ariaLabel(category.name);
        }
    }
}