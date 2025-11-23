package com.qaschool.validators;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class PostValidatorTest {
    private PostValidator postValidator;

    @BeforeClass
    public void setup() {
        postValidator = new PostValidator();
    }

    @DataProvider(name = "postDataProvider")
    public Object[][] getRezultat() {
        System.out.println("Se pregatesc datele de test");
        return new Object[][]{
                {"Acesta este un post valid", "POST_VALID"},
                {null, "ERROR_EMPTY"},
                {"", "ERROR_EMPTY"},
                {"Acest post vorbeste despre politica", "ERROR_FORBIDDEN"},
               {"a".repeat(251), "ERROR_TOO_LONG"}
        };

    }

    @Test(dataProvider = "postDataProvider")
    public void testPostValidationsScenarios(String postBody, String expectedStatus) {
        String actualStatus = postValidator.getPostStatus(postBody);
        Assert.assertEquals(actualStatus, expectedStatus);
    }
}