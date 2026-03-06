package com.akakce.steps;

import com.akakce.pages.*;
import com.akakce.utils.DriverManager;
import io.appium.java_client.AppiumBy;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebElement;


import java.util.List;


//Cucumber step tanimlari icin
public class AkakceSteps {
    private HomePage homePage;
    private SearchResultPage searchResultPage;
    private FilterPage filterPage;
    private SortPage sortPage;
    private ProductDetailPage productDetailPage;


    @Given("user opens the akakce app")
    public void userOpensTheAkakceApp() {
        DriverManager.getDriver();
    }

    @When("user types {string} in the search box and searches.")
    public void userTypesInTheSearchBoxAndSearches(String keyword) {
        homePage = new HomePage();
        homePage.searchFor(keyword);

    }

    @When("user clicks on the filter button")
    public void userClicksOnTheFilterButton() {
        searchResultPage = new SearchResultPage();
        searchResultPage.clickFilterButton();
    }

    @And("user selects fourK option and clicks show products")
    public void userSelectsFourKOptionAndClicksShowProducts() {
        filterPage = new FilterPage();
        filterPage.select4K();
        filterPage.clickApplyFilter();
    }

    @When("user selects highest price sorting")
    public void userSelectsHighestPriceSorting() {
        sortPage = new SortPage();
        sortPage.clickSortButton();
        sortPage.selectHighestPrice();
    }

    @When("user clicks on the {int}th product")
    public void userClicksOnTheNthProduct(int index) {
        searchResultPage = new SearchResultPage();

        // Gecici debug satiri
        List<WebElement> products = DriverManager.getDriver().findElements(AppiumBy.id("com.akakce.akakce:id/cellContainer"));
        System.out.println("Görünen ürün sayısı: " + products.size());

        searchResultPage.clickProductByIndex(index);
    }

    @And("user clicks go to product button")
    public void userClicksGoToProductButton() {
        productDetailPage = new ProductDetailPage();
        productDetailPage.clickGoToProduct();
    }

    @Then("saticicya git button should be displayed")
    public void saticicyaGitButtonShouldBeDisplayed() {
        Assert.assertTrue("Satıcıya Git butonu görüntülenemedi!",
                productDetailPage.isSaticiayaGitDisplayed());
    }
}
