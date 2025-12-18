package com.OneTomanyAssociation.settermethodDependency;

public class Shop {
	private String shopid;
	private String shopname;
	private String shopAddress;
	private String shopcontactnumber;
	private Product[] product;
	public String getShopid() {
		return shopid;
	}
	public void setShopid(String shopid) {
		this.shopid = shopid;
	}
	public String getShopname() {
		return shopname;
	}
	public void setShopname(String shopname) {
		this.shopname = shopname;
	}
	public String getShopAddress() {
		return shopAddress;
	}
	public void setShopAddress(String shopAddress) {
		this.shopAddress = shopAddress;
	}
	public String getShopcontactnumber() {
		return shopcontactnumber;
	}
	public void setShopcontactnumber(String shopcontactnumber) {
		this.shopcontactnumber = shopcontactnumber;
	}
	public Product[] getProduct() {
		return product;
	}
	public void setProduct(Product[] product) {
		this.product = product;
	}

	public void getshopDetails() {
		System.out.println("SHOP DETAILS");
		System.out.println("-----------------------");
		System.out.println("shop id : "+shopid);
		System.out.println("shop name :"+shopname);
		System.out.println("shop address : "+shopAddress);
		System.out.println("shopcontact number : "+shopcontactnumber);
		System.out.println();
		
		System.out.println("PRODUCT DETAILS");
		System.out.println("-----------------------");
		for(Product products:product) {
			System.out.println("\tproduct id : "+products.getProductid());
			System.out.println("\tproduct name : "+products.getProductname());
			System.out.println("\tproduct quantity : "+products.getProductquantity());
			System.out.println("\tproduct price : "+products.getProductprice());
			System.out.println("----------------------------------");
		}
		
		
		
	}
}
