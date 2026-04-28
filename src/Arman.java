public class Arman extends Creature {

    // Use the parent class to set up the name and health with the super keyword.
    public Arman(float health) {
        super("Arman", health);
    }

    @Override
    public float heavyAttack() {
        if (Rand.randomInt(0, 10) < 8) {
            setAction(getName() + " missed!");
            return 0;
        }

        float power = Rand.randomFloat(0, 75);
        setAction(getName() + " heavy attacked with power " + power + "!");
        return power;
    }

    @Override
    public float attack() {
        if (Rand.randomInt(0, 15) < 4) {
            setAction(getName() + " missed!");
            return 0;
        }

        float power = Rand.randomFloat(10, 20);
        setAction(getName() + " attacked with power " + power + "!");
        return power;
    }

    @Override
    public void defend(float incomingPower) {
        if (Rand.randomInt(0, 9) < 4) {
            incomingPower *= 0.6f;
            setAction(getName() + " defended and reduced damage taken to " + incomingPower);
        } else {
            setAction(getName() + " did not defend.");
        }

        takeDamage(incomingPower);
    }
}