package org.TMDB.tests;

import org.TMDB.BaseTest;
import org.TMDB.fragments.CookiesFragment;
import org.TMDB.fragments.FiltersFragment.GenreFilter;
import org.TMDB.pages.MainPage;
import org.TMDB.pages.MovieDescriptionPage;
import org.TMDB.pages.MoviesResultsPage;
import org.assertj.core.api.SoftAssertions;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Selenide.back;
import static org.TMDB.fragments.HeaderFragment.MovieCategory.POPULAR;

public class TestFilteringByMovieOrSeriesGenre extends BaseTest {

    @Test
    public void testFilteringByMovieOrSeriesGenre() {
        SoftAssertions softly = new SoftAssertions();
        MainPage mainPage = new MainPage();
        MoviesResultsPage searchResultsPage = new MoviesResultsPage();
        MovieDescriptionPage movieDescriptionPage = new MovieDescriptionPage();

        CookiesFragment.closeCookieButton.click();
        mainPage.getHeaderFragment().openMovieCategory(POPULAR);

        for(int i = 0; i < 3; i++) {
            GenreFilter genre = GenreFilter.getRandom();
            searchResultsPage.getFiltersFragment().applyFilter(genre);
            searchResultsPage.getSearchResultsFragment()
                    .searchResultsCard.get(getRandom(searchResultsPage.getSearchResultsFragment().searchResultsCard))
                    .scrollTo().click();
            softly.assertThat(movieDescriptionPage.getMovieDescriptionFragment().genres.getText())
                    .as("Different genres")
                    .contains(genre.getName());
            back();
        }

        softly.assertAll();
    }
}
