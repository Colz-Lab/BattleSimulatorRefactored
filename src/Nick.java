public class Nick extends Creature {

    // Use the parent class to set up the name and health with the super keyword.
    public Nick(float health) {
        super("Nick", health);
    }

    @Override
    public float attack() {
        if (Rand.randomInt(0, 20) < 1) {
            setAction(getName() + " missed!");
            return 0;
        }

        float power = Rand.randomFloat(10, 15);
        setAction(getName() + " attacked with power " + power + "!");
        return power;
    }

    @Override
    public void defend(float incomingPower) {
        if (Rand.randomInt(0, 8) < 4) {
            incomingPower *= 0.3f;
            setAction(getName() + " defended and reduced damage taken to " + incomingPower);
        } else {
            setAction(getName() + " did not defend.");
        }

        takeDamage(incomingPower);
    }
}