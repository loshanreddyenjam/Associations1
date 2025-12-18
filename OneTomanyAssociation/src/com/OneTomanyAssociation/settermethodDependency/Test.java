package com.OneTomanyAssociation.settermethodDependency;

public class Test {

	public static void main(String[] args) {
		Product products1=new Product();
	products1.setProductid("rice231");
	products1.setProductname("Bpt rice");
	products1.setProductquantity("25-kgs");
	products1.setProductprice("₹1200");
	System.out.println();
	Product products2=new Product();
	products2.setProductid("sr222");
	products2.setProductname("sugar");
	products2.setProductquantity("1-kg");
	products2.setProductprice("₹40");

	
	Product products3=new Product();
	products3.setProductid("mysore111");
	products3.setProductname("mysore sandel soap");
	products3.setProductquantity("1-piece");
	products3.setProductprice("₹42");
	
	Product[] products= {products1,products2,products3};
	Shop shop=new Shop();
	shop.setShopid("Atp999");
	shop.setShopname("A1 super market");
	shop.setShopAddress("tadimaari");
	shop.setShopcontactnumber("9090909090");
	shop.setProduct(products);
	shop.getshopDetails();

}
}