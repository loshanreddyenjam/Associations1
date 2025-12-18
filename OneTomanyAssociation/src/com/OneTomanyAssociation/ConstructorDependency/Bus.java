package com.OneTomanyAssociation.ConstructorDependency;



public class Bus {
	private String busno;
	private String busname;
	private String buscontactno;
	private String busaddress;
	private Passangers [] passangers;
	public Bus(String busno, String busname, String buscontactno, String busaddress, Passangers[] passangers) {
	
		this.busno = busno;
		this.busname = busname;
		this.buscontactno = buscontactno;
		this.busaddress = busaddress;
		this.passangers = passangers;
	}
	
	public void getBusDetails() {
		System.out.println("BUS DETAILS");
		System.out.println("----------------");
		System.out.println("BUS NUMBER : "+busno);
		System.out.println("BUSNAME : "+busname);
		System.out.println("BUSCONTACT NUMBER :" +buscontactno);
		System.out.println("BUS ADDRESS : "+busaddress);
		System.out.println();
		System.out.println("passanger details");
		System.out.println("-------------------------");
		System.out.println("bookingid\tpname\t\tpmobileno\t\tpaddress");
		System.out.println("----------------------------------------------------------------------");
		for(Passangers passanger:passangers) {
			System.out.print(passanger.getbookingid()+"\t\t");
			System.out.print(passanger.getPname()+"\t\t");
			System.out.print(passanger.getPmobileno()+"\t\t");
			System.out.print(passanger.getPaddress()+"\n");
			
			
		}
	}
	

}
