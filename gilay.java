package game;
import javax.swing.JOptionPane;

public class gilay {
	private static String askInput(String message) {
        String input = JOptionPane.showInputDialog(message);
        if (input == null) {
            JOptionPane.showMessageDialog(null, "Game cancelled. Exiting...");
            System.exit(0);
        }
        return input;
    }
    public static void main(String[] args) {
        String mageName = askInput("Enter a name for the Mage:");
        String warriorName = askInput("Enter a name for the Warrior:");

        character mage = new mage(mageName);
        character warrior = new warrior(warriorName);

        while (mage.isAlive() && warrior.isAlive()) {
            String mageMove = JOptionPane.showInputDialog(mage.name + 
                " - Choose move: \n1. Attack  \n2. Special Move  \n3. Secret Power");
            if (mageMove == null) System.exit(0);
            int mageDamage = 0;
            if (mageMove != null) {
            	if (mageMove.equals("1")) mageDamage = mage.attack();
            	else if (mageMove.equals("2")) mageDamage = mage.specialMove();
            	else if (mageMove.equals("3")) mageDamage = mage.secretPower();
            }
            warrior.takeDamage(mageDamage);
            JOptionPane.showMessageDialog(null, mage.name + " dealt " + mageDamage + " damage!\n"
                    + warrior.name + " HP: " + warrior.hp);
            if (!warrior.isAlive()) break;

        
            String warriorMove = JOptionPane.showInputDialog(warrior.name + 
                " - Choose move: \n1. Attack  \n2. Special Move  \n3. Secret Power");
            if (warriorMove == null) System.exit(0);
            int warriorDamage = 0;
            if (warriorMove != null) {
            	if (warriorMove.equals("1")) warriorDamage = warrior.attack();
            	else if (warriorMove.equals("2")) warriorDamage = warrior.specialMove();
            	else if (warriorMove.equals("3")) warriorDamage = warrior.secretPower();
            }
            mage.takeDamage(warriorDamage);
            JOptionPane.showMessageDialog(null, warrior.name + " dealt " + warriorDamage + " damage!\n"
                    + mage.name + " HP: " + mage.hp);
        }

        if (mage.isAlive()) {
            JOptionPane.showMessageDialog(null, mage.name + " wins!");
        } else {
            JOptionPane.showMessageDialog(null, warrior.name + " wins!");
        }
    }
}