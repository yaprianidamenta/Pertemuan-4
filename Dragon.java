// Mendeklarasikan anak bernama Dragon yang mewarisi Monster
public class Dragon extends Monster {
    private int fireDamage;

    // Constructor Dragon
    public Dragon(String name, int baseHp, int fireDamage) {
        super(name, baseHp);            // Memanggil constructor Monster untuk inisialisasi name dan baseHp
        this.fireDamage = fireDamage;   // Mengisi atribut khusus Dragon
    }

    // Method ini akan Override method monsterSound() dari bapak
    @Override
    public void monsterSound() {
        System.out.println("ROOAAR! Naga menyemburkan api!");
    }

    // Getter optional untuk fireDamage
    public int getFireDamage() {
        return fireDamage;
    }
}