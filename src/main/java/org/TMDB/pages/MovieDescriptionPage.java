package org.TMDB.pages;

import lombok.Getter;
import org.TMDB.fragments.MovieDescriptionFragment;

public class MovieDescriptionPage {
    @Getter
    private final MovieDescriptionFragment movieDescriptionFragment;

    public MovieDescriptionPage() {
        movieDescriptionFragment = new MovieDescriptionFragment();
    }
}
