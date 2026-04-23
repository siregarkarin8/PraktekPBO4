public class Goblin extends Monster {
    // Constructor anak memanggil super() untuk set atribut dari Monster
    public Goblin(String name, int baseHp) {
        super(name, baseHp); // panggil constructor Monster
    }

    @Override
    public void monsterSound() {
        System.out.println("Kiikiki! Goblin mengendap-endap!");
    }
}