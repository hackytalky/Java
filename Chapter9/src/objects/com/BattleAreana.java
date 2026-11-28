package objects.com;
import java.util.*;
class Fighter{
	
	private String name;
	private int health;
	private int attackPower;
	private int defense;
	
	Fighter(String name, int health, int attackPower, int defense){
		this.name = name;
		this.health = health;
		this.attackPower = attackPower;
		this.defense = defense;
	}
	public int attack(Fighter target) {
		return target.defense - attackPower;
	}
	public int takeDamage(int amount) {
		return health-amount;
	}
	public boolean isAlive() {
		if(health > 0 )
			return true;
		else 
			return false;
			
	}
	public int heal(int amount) {
		return health+amount;
	}
	public String toString() {
		return name + ": " + health + "/100]";
	}
}
public class BattleAreana {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		Fighter one  = new Fighter("Knight", 90, 30,15);
		Fighter two  = new Fighter("Mercenary", 90, 30,15);
		
		while(true) {
			
			System.out.println("Choose what you need to attack Fighter 1: ");
			System.out.println("heal, attack, takedamage");
			String choose = input.nextLine();
			
			if(choose == "heal") {
				System.out.println("How much amount?");
				int am = input.nextInt();
				one.heal(am);
				if(one.isALive()) {
					
				}
			}else if(choose == "attack") {
				one.attack(two);
			}else {
				System.out.println("How much amount?");
				int dm = input.nextInt();
				one.takeDamage(dm);
			}
		}
		
	}

}
