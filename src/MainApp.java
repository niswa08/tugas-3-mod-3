import java.util.Scanner;

/**
 * Kelas MainApp merupakan kelas utama yang menjalankan program
 * Hitung Ongkir Sederhana. Program akan meminta input jarak dan berat
 * barang dari pengguna, lalu memprosesnya menggunakan kelas
 * {@link HitungOngkir
 * }.
 *
 * <p>
 * Program ini menampilkan hasil berupa total biaya ongkir dengan
 * tambahan pajak sebesar 10%.
 * </p>
 *
 * <p><b>Hasil Refactoring:</b></p>
 * <ul>
 *   <li>Pemisahan logika perhitungan ke kelas terpisah (OngkirCalculator)</li>
 *   <li>Penerapan Extract Method untuk bagian output</li>
 *   <li>Penerapan JavaDoc untuk dokumentasi otomatis</li>
 * </ul>
 *
 * @author Riska
 * @version 1.0
 */
public class MainApp {

    /**
     * Method utama program untuk menjalankan sistem input dan perhitungan ongkir.
     *
     * @param args Argumen baris perintah (tidak digunakan di program ini)
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Program Hitung Ongkir ===");
        System.out.print("Masukkan jarak pengiriman (km): ");
        double jarak = sc.nextDouble();

        System.out.print("Masukkan berat barang (kg): ");
        double berat = sc.nextDouble();

        // Membuat objek kalkulator ongkir
        HitungOngkir kalkulator = new HitungOngkir(jarak, berat);

        System.out.println("\n=== Hasil Perhitungan ===");
        kalkulator.tampilkanHasil(); // hasil extract method

        sc.close();
    }
}
