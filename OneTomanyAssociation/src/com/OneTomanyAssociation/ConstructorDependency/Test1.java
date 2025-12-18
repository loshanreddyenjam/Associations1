package com.OneTomanyAssociation.ConstructorDependency;

public class Test1 {

	public static void main(String[] args) {
		Passangers passanger1=new Passangers("sblj2331","prabhas","9090909090","Bheemavaram");
		Passangers passanger2=new Passangers("sblj2332","deva","9191919191","hyderabad");
		Passangers passanger3=new Passangers("sblj2333","rebal","9292929292","chennai");
		Passangers passanger4=new Passangers("sblj2334","salaar","9393939393","khansaar");
		
		Passangers[] passanger= {passanger1,passanger2,passanger3,passanger4};
		Bus bus= new Bus("ap02.av.2999","ALL-MADHEENA TRAVELLS","1800-4999-4888","Ananthapur",passanger);
		bus.getBusDetails();
		

	}

}
