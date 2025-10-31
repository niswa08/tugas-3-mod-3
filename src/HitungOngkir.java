import java.util.Scanner;

/**
 * Kelas HitungOngkir dugunakan untuk menghitung biaya pengiriman barang
 * berdasarkan jarak dan berat barang
 * <p>
 * Program ini sudah melalui proses refactoring agar kode lebih bersih,
 * mudah dibaca, serta dilengkapi dengan dokumentasi JavaDoc
 * </p>
 *
 * <ul>
 *     <li> Memisahkan logika perhitungan ke method terpisah (extract method)</li>
 *     <li>Menambahkan konstanta tarif untuk jarak tertentu</li>
 *     </li>Menambahkan JavaDoc pada kelas dan method</li>
 * </ul>
 *
 * <p><b>Contoh:</b></p>
 * <pre>
 *Masukkan jarak pengiriman (km): 8
 * Masukkan berat barang (kg): 2
 * Total biaya ongkir: Rp 15400.0
 * <pre>
 *
 * @author Riska
 * @version 2.0
 */

class HitungOngkir {

    /** Tarif ongkir untuk jarak kurang dari atau sama dengan 5km */
    public static final int TARIF_DEKAT = 5000;

    /** Tarif ongkir untuk jarak 6-10 km */
    public static final int TARIF_SEDANG = 7000;

    /** Tarif ongkir untuk jarak lebih dari 10 km */
    public static final int TARIF_JAUH = 10000;

    public HitungOngkir(double jarak, double berat) {
    }

    /**
     * Method utama untuk menjalankan program hitung ongkir
     * <p>
     *Method ini akan meminta input jarak dan berat barang dari pengguna,
     * lalu memanggil method {@link #hitungHarga(double,double)} untuk
     * menghitung biaya dasar, serta menambahkan pajak 10%.
     * </p>
     *
     * @param args argumen baris perintah (tidak digunakan di program ini)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Program Hitung Ongkir ===");
        System.out.print("Masukkan jarak pengiriman (km): ");
        double jarak = scanner.nextDouble();
        System.out.print("Masukkan berat barang (kg): ");
        double berat = scanner.nextDouble();

        double harga = hitungHarga(jarak, berat);

        double total = harga + (harga * 0.1); // tambahan pajak 10%
        System.out.println("Total biaya ongkir: Rp " + total);

        scanner.close();
    }

    /**
     * Menghitung harga dasar ongkir berdasarkan jarak dan berat barang.
     *
     * @param jarak Jarak pengiriman dalam kilometer
     * @param berat Berat barang dalam kilogram
     * @return Biaya ongkir sebelum ditambahkan pajak
     */

    private static double hitungHarga(double jarak, double berat) {
        double harga;
        if (jarak <= 5) {
            harga = berat * TARIF_DEKAT;
        } else if (jarak <= 10) {
            harga = berat * TARIF_SEDANG;
        } else {
            harga = berat * TARIF_JAUH;
        }
        return harga;
    }

    public void tampilkanHasil() {

    }
}
