package Inheritance;
public abstract class Appliance {
	protected String brand;
	protected double powerConsumption;
	abstract public void turnOn();

}
class WashingMachine extends Appliance{
	WashingMachine(String brand,double powerConsumption){
		this.brand=brand;
		this.powerConsumption=powerConsumption;
	}

	@Override
	public void turnOn() {
		System.out.println("Brand:"+brand+"\n"+"Units Consumed: "+powerConsumption); 
	}
	
}
class Refrigerator extends Appliance{
	Refrigerator(String brand,double powerConsumption){
		this.brand=brand;
		this.powerConsumption=powerConsumption;
	}


	@Override
	public void turnOn() {
		System.out.println("Brand:"+brand +"\n"+" Units Consumed: "+powerConsumption);
		
	}
	
}
class Microwave extends Appliance{
	Microwave(String brand,double powerConsumption){
		this.brand=brand;
		this.powerConsumption=powerConsumption;
	}


	@Override
	public void turnOn() {
		System.out.println("Brand:"+brand+"\n"+"Units Consumed: "+powerConsumption);
		
	}
	
}
