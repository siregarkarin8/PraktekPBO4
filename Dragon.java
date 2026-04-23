public class Dragon extends Monster {
    private int fireDamage;

    // Constructor anak memanggil super() lalu set fireDamage
    public Dragon(String name, int baseHp, int fireDamage) {
        super(name, baseHp); // panggil constructor Monster
        this.fireDamage = fireDamage;
    }

    @Override
    public void monsterSound() {
        System.out.println("ROOAAR! Naga menyemburkan api!");
    }
}