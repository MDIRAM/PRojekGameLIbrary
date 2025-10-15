import java.util.Scanner;

public class GameLibrary4 {
    static String[] gameList = new String[100];
    static int jumlahGame = 0;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== MENU GAME LIBRARY ===");
            System.out.println("1. Tambah Game");
            System.out.println("2. Lihat Daftar Game");
            System.out.println("3. Cari Game");
            System.out.println("4. Lihat Total Game");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = in.nextInt();
            in.nextLine();

            switch (pilihan) {
                case 1:
                    tambahGame(in);
                    break;
                case 2:
                    tampilkanGame();
                    break;
                case 3:
                    System.out.print("Masukkan judul game yang ingin dicari: ");
                    String cari = in.nextLine();
                    boolean ditemukan = cariGame(cari);
                    if (ditemukan) {
                        System.out.println("Game \"" + cari + "\" ditemukan di library!");
                    } else {
                        System.out.println("Game \"" + cari + "\" tidak ditemukan.");
                    }
                    break;
                case 4:
                    int total = getTotalGame(); // memanggil function dengan return value
                    System.out.println("Total game di library: " + total);
                    break;
                case 5:
                    System.out.println("Keluar dari program...");
                    break;
                default:
                    System.out.println("Pilihan tidak valid, coba lagi!");
            }
        } while (pilihan != 5);

        in.close();
    }

    // Function (void) untuk menambah game
    public static void tambahGame(Scanner in) {
        System.out.print("\nMasukkan judul game: ");
        String game = in.nextLine();
        gameList[jumlahGame] = game;
        jumlahGame++;
        System.out.println("Game \"" + game + "\" berhasil ditambahkan ke library!");
    }

    // Function (void) untuk menampilkan daftar game
    public static void tampilkanGame() {
        System.out.println("\n=== DAFTAR GAME DALAM LIBRARY ===");
        if (jumlahGame == 0) {
            System.out.println("Belum ada game yang ditambahkan.");
        } else {
            for (int i = 0; i < jumlahGame; i++) {
                System.out.println((i + 1) + ". " + gameList[i]);
            }
        }
    }

    // Function (returning value) untuk menghitung total game
    public static int getTotalGame() {
        return jumlahGame; // fungsi mengembalikan nilai int
    }

    // Function (returning value + parameter) untuk mencari game
    public static boolean cariGame(String namaGame) {
        for (int i = 0; i < jumlahGame; i++) {
            if (gameList[i].equalsIgnoreCase(namaGame)) {
                return true;
            }
        }
        return false;
    }
}
