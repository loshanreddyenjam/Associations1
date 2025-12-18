package com.OneTomanyAssociation.ConstructorDependency;

public class Passangers {
	private String bookingid;
	private String pname;
	private String pmobileno;
	private String paddress;
	public Passangers(String bookingid, String pname, String pmobileno, String paddress) {
		
		this.bookingid = bookingid;
		this.pname = pname;
		this.pmobileno = pmobileno;
		this.paddress = paddress;
	}
	

	public String getbookingid() {
		return bookingid;
	}
	public String getPname() {
		return pname;
		
	}
	public String getPmobileno() {
		return pmobileno;
		
	}
	public String getPaddress() {
		return paddress;
		
	}

}
