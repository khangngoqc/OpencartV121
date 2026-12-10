package testCases.WishList;

import java.util.ArrayList;
import java.util.Arrays;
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

public class TC_WL_018_WishListPageAddingDuplicateProductsTest extends BaseClass {
	
	String searchInput = "iMac";

	@Test(groups = { "master", "search", "wish list" })
	void wishlist_page_add_product_to_cart() {

		logger.info("******* Starting TC_WL_018_WishListPageAddingDuplicateProductsTest *******");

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
			Thread.sleep(1000);
			sp.clickAddToWishList();
			Thread.sleep(1000);
			sp.clickAddToWishList();
			Thread.sleep(1000);
			sp.clickAddToWishList();
			
			wp = sp.clickAlertWishListLnk();

			Assert.assertTrue(wp.isPageHeadingDisplay(),
					"Failed to locate page title");
			Assert.assertTrue(wp.isProductAdded(searchInput),
					"Failed to locate wish-listed product");
			Assert.assertTrue(wp.getProductCount() == 1,
					"Unexpected product count: " + wp.getProductCount());
			

		} catch (Exception e) {

			logger.debug(e.getMessage());
			Assert.fail(e.getMessage());

		}

		logger.info("******* Finished TC_WL_018_WishListPageAddingDuplicateProductsTest *******");

	}

}
