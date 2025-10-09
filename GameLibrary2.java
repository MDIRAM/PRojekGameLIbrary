import java.util.Scanner;

public class GameLibrary2 {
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
            System.out.println("4. Edit Nama Game");
            System.out.println("5. Hapus Game");
            System.out.println("6. Keluar");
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
                    cariGame(in);
                    break;
                case 4:
                    editGame(in);
                    break;
                case 5:
                    hapusGame(in);
                    break;
                case 6:
                    System.out.println("Keluar dari program...");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 6);

        in.close();
    }

    // Tambah game
    public static void tambahGame(Scanner in) {
        System.out.print("\nMasukkan judul game: ");
        String game = in.nextLine();

        if (game.isEmpty()) {
            System.out.println("Judul tidak boleh kosong.");
            return;
        }

        gameList[jumlahGame] = game;
        jumlahGame++;
        System.out.println("Game \"" + game + "\" berhasil ditambahkan.");
    }

    // Lihat daftar game
    public static void tampilkanGame() {
        System.out.println("\n=== DAFTAR GAME ===");

        if (jumlahGame == 0) {
            System.out.println("Belum ada game yang ditambahkan.");
            return;
        }

        for (int i = 0; i < jumlahGame; i++) {
            System.out.println((i + 1) + ". " + gameList[i]);
        }
    }

    // Cari game berdasarkan nama
    public static void cariGame(Scanner in) {
        System.out.print("\nMasukkan nama game yang dicari: ");
        String keyword = in.nextLine().toLowerCase();
        boolean ditemukan = false;

        for (int i = 0; i < jumlahGame; i++) {
            if (gameList[i].toLowerCase().contains(keyword)) {
                System.out.println("Ditemukan: " + (i + 1) + ". " + gameList[i]);
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Game tidak ditemukan.");
        }
    }

    // Edit nama game
    public static void editGame(Scanner in) {
        tampilkanGame();

        if (jumlahGame == 0) return;

        System.out.print("\nMasukkan nomor game yang ingin diedit: ");
        int nomor = in.nextInt();
        in.nextLine();

        if (nomor < 1 || nomor > jumlahGame) {
            System.out.println("Nomor tidak valid.");
            return;
        }

        System.out.print("Masukkan nama baru: ");
        String namaBaru = in.nextLine();
        gameList[nomor - 1] = namaBaru;
        System.out.println("Game berhasil diubah menjadi \"" + namaBaru + "\".");
    }

    // Hapus game
    public static void hapusGame(Scanner in) {
        tampilkanGame();

        if (jumlahGame == 0) return;

        System.out.print("\nMasukkan nomor game yang ingin dihapus: ");
        int nomor = in.nextInt();
        in.nextLine();

        if (nomor < 1 || nomor > jumlahGame) {
            System.out.println("Nomor tidak valid.");
            return;
        }

        String gameDihapus = gameList[nomor - 1];

        for (int i = nomor - 1; i < jumlahGame - 1; i++) {
            gameList[i] = gameList[i + 1];
        }
        jumlahGame--;

        System.out.println("Game \"" + gameDihapus + "\" berhasil dihapus.");
    }
}
