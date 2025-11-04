package mypack;
//DEMO FOR MOBILE STRUCTURE 
public class MobileStructure{
    //Variables
    int ram;
    int gb;
    String model;
 
    //Methods
    void poweron(){
        System.out.println("The Mobile is on");
    }
    void switchoff(){
        System.out.println("The Mobile is switchoff");
    }
    //Main method
	public static void main(String[] args) {
		MobileStructure ms=new MobileStructure();
		ms.ram=6;
	    ms.gb=128;
		ms.model="Oppo";
		ms.poweron();
		ms.switchoff();
		System.out.println("The mobile details are: " +ms.ram+ "GB RAM,"+ms.gb+ "GB STORAGE,"+ms.model);
	}
}