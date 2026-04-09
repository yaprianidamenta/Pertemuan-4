// Class utama untuk menjalankan program Monster Faction
public class Main {
    public static void main(String[] args) {

         // Instansiasi anak Goblin
        Goblin goblin = new Goblin("Yapriani", 50); 
        // Memanggil constructor Goblin - otomatis memanggil constructor Monster (bapak)
        // untuk mengisi name dan baseHp

        // Instansiasi anak Dragon
        Dragon dragon = new Dragon("Damenta", 300, 80); 
        // Memanggil constructor Dragon - memanggil constructor Monster (bapak) + set fireDamage khusus Dragon

        // Panggil method monsterSound() masing-masing anak
        goblin.monsterSound();  // Kikikik! Goblin mengendap-endap!
        dragon.monsterSound();  // ROOAAR! Naga menyemburkan api!
    }
}