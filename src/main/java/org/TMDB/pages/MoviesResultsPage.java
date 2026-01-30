package org.TMDB.pages;

import lombok.Getter;
import org.TMDB.fragments.FiltersFragment;
import org.TMDB.fragments.SearchResultsFragment;

public class MoviesResultsPage {
    @Getter
    private final FiltersFragment filtersFragment;
    @Getter
    private final SearchResultsFragment searchResultsFragment;

    public MoviesResultsPage() {
        filtersFragment = new FiltersFragment();
        searchResultsFragment = new SearchResultsFragment();
    }
}
