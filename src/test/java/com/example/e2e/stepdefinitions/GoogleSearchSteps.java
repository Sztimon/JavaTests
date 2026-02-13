package com.example.e2e.stepdefinitions;

import com.example.e2e.pages.GoogleSearchPage;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GoogleSearchSteps {
    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;
    private GoogleSearchPage googleSearchPage;

    @Before
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(); // You can choose .firefox(), .webkit()
        context = browser.newContext();
        page = context.newPage();
        googleSearchPage = new GoogleSearchPage(page);
    }

    @After
    public void tearDown() {
        if (page != null) {
            page.close();
        }
        if (context != null) {
            context.close();
        }
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }

    @Given("a user is on the Google homepage")
    public void aUserIsOnTheGoogleHomepage() {
        googleSearchPage.navigateToGoogle();
    }

    @When("the user searches for {string}")
    public void theUserSearchesFor(String searchTerm) {
        googleSearchPage.searchFor(searchTerm);
    }

    @Then("{string} should be displayed in the search results")
    public void shouldBeDisplayedInTheSearchResults(String expectedResult) {
        assertTrue(googleSearchPage.isSearchResultDisplayed(expectedResult),
                "Expected search result '" + expectedResult + "' not displayed.");
    }
}
