public class Creature {

    private float health;
    private String name;
    private String action;

    public Creature(String name, float health) {
        this.name = name;
        this.health = health;
    }

    // Needed Getters
    public float getHealth() {
        return health;
    }

    public String getName() {
        return name;
    }

    public String readAction() {
        return action;
    }

    protected void setAction(String action) {
        this.action = action;
    }

    protected void takeDamage(float amount) {
        health -= amount;
    }

    // Actions that will be over written in the individual character classes.
    public float heavyAttack() {
        if (Rand.randomInt(0, 10) < 8) {
            setAction(name + " missed!");
            return 0;
        }

        float power = Rand.randomFloat(0, 50);
        setAction(name + " heavy attacked with power " + power + "!");
        return power;
    }

    public float attack() {
        if (Rand.randomInt(0, 10) < 2) {
            setAction(name + " missed!");
            return 0;
        }

        float power = Rand.randomFloat(10, 20);
        setAction(name + " attacked with power " + power + "!");
        return power;
    }

    public void defend(float incomingPower) {
        if (Rand.randomInt(0, 10) < 1) {
            incomingPower *= 0.8f;
            setAction(name + " defended and reduced damage taken to " + incomingPower);
        } else {
            setAction(name + " did not defend.");
        }

        takeDamage(incomingPower);
    }


    @Override
    public String toString() {
        return getClass().getSimpleName() + "{name: " + name + ", health: " + health + "}";
    }
}