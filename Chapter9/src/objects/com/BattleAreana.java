package objects.com;
import java.util.*;

class Fighter {

	private String name;
	private int health;
	private int attackPower;
	private int defense;
	private int maxHealth;
	private int healAmount = 10;
	private int healsLeft = 3;

	Fighter(String name, int health, int attackPower, int defense) {
		this.name = name;
		this.health = health;
		this.maxHealth = health;
		this.attackPower = attackPower;
		this.defense = defense;
	}

	public int getHealth() {
		return health;
	}

	public void setHealth(int newHealth) {
		if (newHealth < 0) {
			health = 0;
		} else if (newHealth > maxHealth) {
			health = maxHealth;
		} else {
			health = newHealth;
		}
	}

	public int attack(Fighter target) {
		int damage = attackPower - target.defense;
		if (damage < 0) {
			damage = 0;
		}
		target.setHealth(target.getHealth() - damage);
		return damage;
	}

	public boolean canHeal() {
		if (healsLeft > 0) {
			return true;
		} else {
			return false;
		}
	}

	public int getHealsLeft() {
		return healsLeft;
	}

	public int heal() {
		int amountHealed = 0;
		if (healsLeft > 0) {
			healsLeft = healsLeft - 1;
			int before = health;
			setHealth(health + healAmount);
			amountHealed = health - before;
		}
		return amountHealed;
	}

	public boolean isAlive() {
		if (health > 0) {
			return true;
		} else {
			return false;
		}
	}

	public String getName() {
		return name;
	}

	public void showHealth() {
		System.out.println(name + " HP: " + health + "/" + maxHealth
				+ " | Heals left: " + healsLeft);
	}
}

public class BattleAreana {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		Fighter one = new Fighter("Knight 1", 60, 30, 15);
		Fighter two = new Fighter("Knight 2", 70, 30, 15);

		System.out.println("Battle Arena!");

		// ----- Coin toss -----
		System.out.println("Player 1, choose H - Heads or T - Tails:");
		String guess = input.next();

		String coin;
		if (Math.random() < 0.5) {
			coin = "H";
			System.out.println("The coin landed on: Heads");
		} else {
			coin = "T";
			System.out.println("The coin landed on: Tails");
		}

		// turn = 1 means Player 1's turn, turn = 2 means Player 2's turn
		int turn;
		if (guess.equalsIgnoreCase(coin)) {
			turn = 1;
		} else {
			turn = 2;
		}
		System.out.println("Player " + turn + " attacks first!");
		System.out.println("Now, let the battle begin!");

		// ----- Main game loop -----
		while (one.isAlive() && two.isAlive()) {

			Fighter current;
			Fighter opponent;

			if (turn == 1) {
				current = one;
				opponent = two;
			} else {
				current = two;
				opponent = one;
			}

			System.out.println();
			System.out.println(current.getName() + "'s turn.");
			current.showHealth();
			opponent.showHealth();

			// Keep asking until the player makes a valid move
			boolean moveDone = false;

			while (moveDone == false) {
				System.out.println("Input H - Heal, A - Attack");
				String choice = input.next();

				if (choice.equalsIgnoreCase("H")) {
					if (current.canHeal()) {
						int healed = current.heal();
						System.out.println(current.getName() + " healed by " + healed
								+ " HP. Current HP: " + current.getHealth()
								+ " (Heals left: " + current.getHealsLeft() + ")");
						moveDone = true;
					} else {
						System.out.println("No heals left! Choose another move.");
					}
				} else if (choice.equalsIgnoreCase("A")) {
					int damage = current.attack(opponent);
					System.out.println(current.getName() + " attacked " + opponent.getName()
							+ " for " + damage + " damage. " + opponent.getName()
							+ " HP: " + opponent.getHealth());
					moveDone = true;
				} else {
					System.out.println("Invalid move. Try again.");
				}
			}

			// Switch turns
			if (turn == 1) {
				turn = 2;
			} else {
				turn = 1;
			}
		}

		// ----- Winner -----
		System.out.println();
		if (one.isAlive()) {
			System.out.println(one.getName() + " wins!");
		} else {
			System.out.println(two.getName() + " wins!");
		}

		input.close();
	}
}