package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashboardPage extends BasePage {

    @FindBy(css = ".oxd-topbar-header-breadcrumb h6")
    private WebElement dashboardHeader;

    public String getDashboardHeaderText() {
        waitForVisibility(dashboardHeader);
        return dashboardHeader.getText();
    }
}
