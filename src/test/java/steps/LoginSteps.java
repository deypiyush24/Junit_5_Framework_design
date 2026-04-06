package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;
import pages.DashboardPage;
import pages.LoginPage;

public class LoginSteps {
    private final LoginPage loginPage = new LoginPage();
    private final DashboardPage dashboardPage = new DashboardPage();

    @Given("the user is on the OrangeHRM login page")
    public void navigateToLoginPage() {
        loginPage.navigateToLogin();
    }

    @When("the user enters valid username {string} and password {string}")
    public void enterCredentials(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("the user should be redirected to the dashboard")
    public void verifyDashboardRedirection() {
        String dashboardText = dashboardPage.getDashboardHeaderText();
        Assertions.assertThat(dashboardText)
                  .as("Verifying dashboard header text")
                  .isEqualTo("Dashboard");
    }
}
