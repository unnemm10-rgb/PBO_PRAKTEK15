import java.util.ArrayList;
import java.util.List;

public class GuildBoard {
    // Menampung member secara polimorfis (Loose Coupling)
    private List<GuildMember> members = new ArrayList<>();

    public void addMember(GuildMember m) {
        members.add(m);
    }

    public void terbitkanMisi(String namaMisi) {
        // // SYARAT MUTLAK: Memanggil Singleton untuk mencatat sejarah penerbitan misi ke log server
        LoggerSingleton.getInstance().catat("Misi baru diterbitkan -> " + namaMisi);

        // Melakukan looping ke semua member yang terdaftar (Broadcast)
        for (GuildMember member : members) {
            member.terimaMisi(namaMisi);
        }
    }
}