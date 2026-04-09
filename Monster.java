// Mendeklarasikan Superclass bernama Monster
public class Monster {

    // Kita gunakan PROTECTED agar atribut ini otomatis diwariskan ke subclass,
    // tapi tetap tersembunyi/aman dari class luar selain keturunannya.
    protected String name;
    protected int baseHp;

    // Ini Constructor Induk (Super Constructor)
    public Monster(String name, int baseHp) {
        this.name = name;       // Mengisi atribut name milik objek ini
        this.baseHp = baseHp;   // Mengisi atribut baseHp milik objek ini
    }

    // Method untuk suara monster
    public void monsterSound() {
        System.out.println("Grooaarrr! Monster mendekat!");
    }
}