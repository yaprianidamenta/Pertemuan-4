// Mendeklarasikan anak bernama Goblin yang mewarisi Monster
public class Goblin extends Monster {

    // Constructor Goblin
    public Goblin(String name, int baseHp) {
        super(name, baseHp); // Memanggil constructor Monster (super constructor) untuk inisialisasi name dan baseHp
    }

    // Method ini akan Override method monsterSound() dari bapak
    @Override
    public void monsterSound() {
        System.out.println("Kikikik! Goblin mengendap-endap!");
    }
}