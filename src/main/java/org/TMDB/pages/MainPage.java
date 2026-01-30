package org.TMDB.pages;

import lombok.Getter;
import org.TMDB.fragments.HeaderFragment;

public class MainPage {
    @Getter
    private final HeaderFragment headerFragment;

    public MainPage() {
        headerFragment = new HeaderFragment();
    }
}
