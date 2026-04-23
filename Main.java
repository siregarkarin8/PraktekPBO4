public class Main {
    public static void main(String[] args) {
        // Instansiasi Goblin
        Goblin goblin = new Goblin("Goblin Hijau", 100);
        // Instansiasi Dragon
        Dragon dragon = new Dragon("Naga Merah", 500, 80);

        // Panggil suara monster
        goblin.monsterSound();
        dragon.monsterSound();
    }
}