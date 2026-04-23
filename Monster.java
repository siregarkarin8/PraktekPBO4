public class Monster {
    protected String name;
    protected int baseHp;

    // Constructor untuk set atribut name dan baseHp
    public Monster(String name, int baseHp) {
        this.name = name;
        this.baseHp = baseHp;
    }

    public void monsterSound() {
        System.out.println("Grooarrr! Monster mendekat!");
    }
}