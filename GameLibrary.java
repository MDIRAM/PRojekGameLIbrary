import java.util.Scanner;

public class GameLibrary {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // input game dari user
        System.out.print("Masukkan judul game pertama: ");
        String game1 = in.nextLine();
        System.out.print("Masukkan judul game kedua: ");
        String game2 = in.nextLine();

        // hitung jumlah game (tipe data int)
        int jumlahGame = 2;

        // ekspresi (assignment + konkatenasi string)
        System.out.println("\nGame baru saja ditambahkan ke Library!");
        System.out.println("Saat ini ada " + jumlahGame + " game di library.");

        // panggil method untuk menampilkan daftar
        tampilkanGame(game1, game2);

        in.close();
    }

    // method untuk menampilkan daftar game
    public static void tampilkanGame(String g1, String g2) {
        System.out.println("\nDaftar Game:");
        System.out.println("1. " + g1);
        System.out.println("2. " + g2);
    }
}
