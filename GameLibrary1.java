import java.util.Scanner;

public class GameLibrary1 {
    static String[] gameList = new String[100];
    static int jumlahGame = 0;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int pilihan;

        // Control Statement: loop menu utama
        do {
            System.out.println("\n=== MENU GAME LIBRARY ===");
            System.out.println("1. Tambah Game");
            System.out.println("2. Lihat Daftar Game");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = in.nextInt();
            in.nextLine(); // buang newline

            // Control Statement: switch-case
            switch (pilihan) {
                case 1:
                    tambahGame(in);
                    break;

                case 2:
                    tampilkanGame();
                    break;

                case 3:
                    System.out.println("Keluar dari program...");
                    break;

                default:
                    System.out.println("Pilihan tidak valid, coba lagi!");
                    break;
            }

        } while (pilihan != 3); // perulangan sampai user pilih keluar

        in.close();
    }

    // Method untuk menambah game baru
    public static void tambahGame(Scanner in) {
        System.out.print("\nMasukkan judul game: ");
        String game = in.nextLine();
        gameList[jumlahGame] = game;
        jumlahGame++;
        System.out.println("Game \"" + game + "\" berhasil ditambahkan ke library!");
    }

    // Method untuk menampilkan daftar game
    public static void tampilkanGame() {
        System.out.println("\n=== DAFTAR GAME DALAM LIBRARY ===");

        // Control Statement: if-else
        if (jumlahGame == 0) {
            System.out.println("Belum ada game yang ditambahkan.");
        } else {
            for (int i = 0; i < jumlahGame; i++) {
                System.out.println((i + 1) + ". " + gameList[i]);
            }
        }
    }
}
