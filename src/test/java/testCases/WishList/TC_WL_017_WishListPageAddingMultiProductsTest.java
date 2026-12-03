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

public class TC_WL_017_WishListPageAddingMultiProductsTest extends BaseClass {
	
	String searchInput = "iMac";

	@Test(groups = { "master", "search", "wish list" })
	void wishlist_page_add_product_to_cart() {

		logger.info("******* Starting TC_WL_017_WishListPageAddingMultiProductsTest.java *******");

		try {

			
			
			HomePage hp = new HomePage();

			hp.clickMyAccount();

			LoginPage lp = hp.clickLogin();

			MyAccountPage map = lp.loginAs(p.getProperty("email"), p.getProperty("password"));

			WishListPage wp = map.clickModifyWishLink();

			wp.clearCart();

			wp.clearWishList();

			hp = wp.clickStoreLogo();
			
			Thread.sleep(500);

			String[] products = {};
			List<String> productsList = new ArrayList<>(Arrays.asList(products));
			
			
			for (int i = 1; i <= 4; i++) {
				
				hp.clickFeaturedWishListBtnByIndex(i);
				productsList.add(hp.getProductTitleByIndex(i));
				System.out.println(hp.getProductTitleByIndex(i) + " added");
			}
			
			Thread.sleep(1000);

			wp = hp.clickWishListLnk();
			
			Thread.sleep(1000);
			
			
			System.out.println("\nWish list check...");
			boolean wishListed = true;
			for(int i = 0;  i < productsList.size(); i++ ) {
				
				if(!wp.isProductAdded(productsList.get(i))) {
					System.out.println(productsList.get(i) + " not found!");
					wishListed = false;
					break;
				}else{
					System.out.println(productsList.get(i) + " found!");
				};
			}

			Assert.assertTrue(wishListed,
					"Failed to locate a wish-listed product");
			

		} catch (Exception e) {

			logger.debug(e.getMessage());
			Assert.fail(e.getMessage());

		}

		logger.info("******* Finished TC_WL_017_WishListPageAddingMultiProductsTest.java *******");

	}

}
