public class Hans extends Creature {

    // Use the parent class to set up the name and health with the super keyword.
    public Hans(float health) {
        super("Hans", health);
    }

    @Override
    public float attack() {
        if (Rand.randomInt(0, 10) < 4) {
            setAction(getName() + " missed!");
            return 0;
        }

        float power = Rand.randomFloat(10, 38);
        setAction(getName() + " attacked with power " + power + "!");
        return power;
    }

    @Override
    public void defend(float incomingPower) {
        if (Rand.randomInt(0, 10) < 3) {
            incomingPower *= 0.6f;
            setAction(getName() + " defended and reduced damage taken to " + incomingPower);
        } else {
            setAction(getName() + " did not defend.");
        }

        takeDamage(incomingPower);
    }
}
