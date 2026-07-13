public class MainGuild {
    public static void main(String[] args) {
        // 1. Bikin 1 GuildBoard
        GuildBoard board = new GuildBoard();

        // 2. Masukkan 3 Hero ke dalamnya
        Hero hero1 = new Hero("Aragorn");
        Hero hero2 = new Hero("Legolas");
        Hero hero3 = new Hero("Gimli");

        board.addMember(hero1);
        board.addMember(hero2);
        board.addMember(hero3);

        // 3. Terbitkan 1 Misi!
        board.terbitkanMisi("Mengalahkan Naga di Gunung Rinjani");
    }
}