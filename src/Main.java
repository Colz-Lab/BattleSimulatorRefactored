public class Main {

    public static void main(String[] args) {

        Creature a = new Arman(120);
        Creature b = new Hans(120);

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