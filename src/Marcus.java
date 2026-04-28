public class Marcus extends Creature {

    // Use the parent class to set up the name and health with the super keyword.
    public Marcus(float health) {
        super("Marcus", health);
    }

    @Override
    public float attack() {
        if (Rand.randomInt(0, 10) < 3) {
            setAction(getName() + " missed!");
            return 0;
        }

        float power = Rand.randomFloat(8, 30);
        setAction(getName() + " attacked with power " + power + "!");
        return power;
    }

    @Override
    public void defend(float incomingPower) {
        if (Rand.randomInt(0, 7) < 1) {
            incomingPower *= 0.5f;
            setAction(getName() + " defended and reduced damage taken to " + incomingPower);
        } else {
            setAction(getName() + " did not defend.");
        }

        takeDamage(incomingPower);
    }
}