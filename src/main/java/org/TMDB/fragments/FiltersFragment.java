package org.TMDB.fragments;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.TMDB.utils.CommonActions;

import static com.codeborne.selenide.Selenide.$x;

public class FiltersFragment extends CommonActions {
    private final SelenideElement searchButton = $text("Шукати");
    private final SelenideElement disableSearchButton = $x("//*[@class='apply small background_color light_blue disabled']");

    @AllArgsConstructor
    public enum GenreFilter {
        HISTORICAL("Історичний"),
        ACTION_MOVIE("Бойовик"),
        WESTERN("Вестерн"),
        MILITARY("Військовий"),
        DETECTIVE("Детектив"),
        DOCUMENTARY("Документальний"),
        DRAMA("Драма"),
        HORRORS("Жахи"),
        COMEDY("Комедія"),
        CRIMINAL("Кримінал"),
        MELODRAMA("Мелодрама"),
        MUSIC("Музика"),
        CARTOON("Мультфільм"),
        ADVENTURES("Пригоди"),
        FAMILY("Сімейний"),
        TV_MOVIE("Телефільм"),
        THRILLER("Трилер"),
        SCI_FI("Фантастика"),
        FANTASY("Фентезі");

        @Getter
        private final String name;

        public SelenideElement getFilterElement() {
            return $text(name);
        }

        public static GenreFilter getRandom() {
            return values()[(int) (Math.random() * values().length)];
        }
    }

    public void applyFilter(GenreFilter filter) {
        filter.getFilterElement().scrollTo().click();
        searchButton.click();
        disableSearchButton.shouldBe(Condition.visible);
    }
}