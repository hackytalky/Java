package objects.com;
class Pet{
	private String name;
	private int hunger;
	private int energy;
	private int happiness;
	
	Pet(String name, int hunger, int energy, int happiness){
		this.name = name;
		this.hunger = hunger;
		this.energy = energy;
		this.happiness = happiness;
	}
	Pet(){
		this("John Doe",5,5,5);
	}
	public void feed() {
		hunger = Math.max(0, hunger - 3);
	    happiness = Math.min(10, happiness + 1);
	}
	public void play() {
		if(energy <= 2) {
			System.out.println(name + " is very tired.");
			return;
		}
		happiness = Math.min(10, happiness + 2);
	    energy = Math.max(0, energy - 2);
	    hunger = Math.min(10, hunger + 1);
	}
	public void sleep() {
		energy = 10;
		hunger = Math.min(10, hunger + 2);
	}
	public String getMood() {
		if (energy < 2) {
	        return "Tired";
	    } else if (hunger >= 7) {
	        return "Hungry";
	    } else if (happiness >= 7) {
	        return "Happy";
	    } else {
	        return "Okay";
	    }
	}
	public void showStatus() {
		System.out.println(name + " Status: ");
		System.out.println("Hunger: " + hunger + " , " + "Energy: " + energy + " , " + "Happiness: " + happiness);
		System.out.println("Mood: " + getMood());
	}

}
public class VirtualPet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Pet pet = new Pet("Antonio",4,3,9);
		
		pet.play();
		pet.showStatus();
		pet.feed();
		pet.showStatus();
		
		
	}
	
}
