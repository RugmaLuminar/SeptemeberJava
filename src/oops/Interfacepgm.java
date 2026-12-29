package oops;

interface Bike
{
	void mileage();
	void engine();

	
}

interface workshop
{
	void workshopmthd();
}

class Honda implements Bike,workshop
{

	@Override
	public void mileage() {
		System.out.println("Honda mileage");
		
	}

	@Override
	public void engine() {
		
		System.out.println("Hondaa engine");
	}

	@Override
	public void workshopmthd() {
		
		
	}
	
}

class Jawa implements Bike
{

	@Override
	public void mileage() {
		// TODO Auto-generated method stub
		System.out.println("Jawa mileage");
	}

	@Override
	public void engine() {
		// TODO Auto-generated method stub
		System.out.println("jawa engine");
	}
	
}


public class Interfacepgm {

	public static void main(String[] args) {
		Honda hero=new Honda();
		hero.mileage();
		hero.engine();
		
		
		Bike b=new Honda();
		b.engine();
		b.mileage();
		
		b=new Jawa();
		b.engine();
		b.mileage();
				
	}

}
