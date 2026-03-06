Feature: Akakce mobil automation test

  Scenario:Laptop search and product detail verification
    Given user opens the akakce app
    When user types "Laptop" in the search box and searches.
    And user clicks on the filter button
    And user selects fourK option and clicks show products
    And user selects highest price sorting
    And user clicks on the 10th product
    And user clicks go to product button
    Then saticicya git button should be displayed