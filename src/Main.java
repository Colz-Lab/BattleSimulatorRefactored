public class Main {

    public static void main(String[] args) {

        // Sadly creature must still be manually set, so if their name is not used here then it will be
        // greyed out.

        Creature a = new Arman(120); // Swap the name to swap characters.
        Creature b = new Hans(120); // Swap the name to swap characters.

        BattleSystem battleSystem = new BattleSystem();
        battleSystem.battle(a, b);

        if (a.getHealth() <= 0 && b.getHealth() <= 0) {
            System.out.println("Draw!");
        }
        else if (a.getHealth() <= 0) {
            System.out.println(b.getName() + " Wins the battle!");
        }
        if (b.getHealth() <= 0) {
            System.out.println(a.getName() + " Wins the battle!");
        }
    }
}