package testCases.WishList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import pageObjects.ProductDisplayPage;
import pageObjects.SearchPage;
import pageObjects.WishListPage;
import testBase.BaseClass;

public class TC_WL_016_WishListPageAddingProductToCartTest extends BaseClass {

	String searchInput = "iMac";

	@Test(groups = { "master", "search", "wish list" })
	void wishlist_page_add_product_to_cart() {

		logger.info("******* Starting TC_WL_016_WishListPageAddingProductToCartTest *******");

		try {

			HomePage hp = new HomePage();

			hp.clickMyAccount();

			LoginPage lp = hp.clickLogin();

			MyAccountPage map = lp.loginAs(p.getProperty("email"), p.getProperty("password"));

			WishListPage wp = map.clickModifyWishLink();

			wp.clearCart();

			wp.clearWishList();

			SearchPage sp = wp.searchAProduct(searchInput);

			sp.clickAddToWishList();

			wp = sp.clickAlertWishListLnk();

			Thread.sleep(2000);

			wp.clickAddToCartOf(searchInput);

			Thread.sleep(1000);

			Assert.assertTrue(wp.isAddToCartSuccessAlertDisplay(searchInput),
					"Failed to locate add to cart success alert banner");

		} catch (Exception e) {

			logger.debug(e.getMessage());
			Assert.fail(e.getMessage());

		}

		logger.info("******* Finished TC_WL_016_WishListPageAddingProductToCartTest *******");

	}

}
