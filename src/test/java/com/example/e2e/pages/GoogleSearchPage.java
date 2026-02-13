package com.example.e2e.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;

public class GoogleSearchPage {
    private final Page page;
    private final Locator searchInput;
    private final Locator searchButton;

    public GoogleSearchPage(Page page) {
        this.page = page;
        this.searchInput = page.locator("[name='q']");
        this.searchButton = page.locator("[name='btnK']").first(); // Use .first() as there might be multiple with same name
    }

    public void navigateToGoogle() {
        page.navigate("https://www.google.com");
    }

    public void searchFor(String searchText) {
        searchInput.fill(searchText);
        searchButton.click();
        page.waitForLoadState();
    }

    public boolean isSearchResultDisplayed(String result) {
        return page.locator("text=" + result).isVisible();
    }
}
