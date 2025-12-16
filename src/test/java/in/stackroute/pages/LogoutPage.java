package in.stackroute.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutPage {

	// Web Elements
	@FindBy(id = "react-burger-menu-btn")
	private WebElement burgerMenu;

	@FindBy(linkText = "Logout")
	private WebElement logoutLink;

	public LogoutPage(WebDriver webDriver) {
		PageFactory.initElements(webDriver, this);
	}

	// User actions

	public void handleBurgerMenuClick() {
		burgerMenu.click();
	}

	public void handleLogoutClick() {
		logoutLink.click();
	}

}
