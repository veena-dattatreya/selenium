package shoppersStackTest;

import org.testng.annotations.Test;

import genericUtility.SSBaseClass;
import genericUtility.ThreadLocalObject;
import ssObjectRepository.SSHomePage;

public class HomePageTest extends SSBaseClass {
@Test
public void purchase() throws Exception
{
	SSHomePage h=new SSHomePage(ThreadLocalObject.getDriver());
	h.clickKurtasAndSuits();
	h.addToCart();
	h.buyProduct();
	h.addAddress();
}
}
