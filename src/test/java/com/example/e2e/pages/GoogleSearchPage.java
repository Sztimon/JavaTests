package com.example.e2e.pages;

import com.microsoft.playwright.Page;

public class GoogleSearchPage {
    private final Page page;

    public GoogleSearchPage(Page page) {
        this.page = page;
    }

    public void navigateToGoogle() {
        page.navigate("https://www.google.com");
    }
}
