# 🚚 Program Hitung Ongkir (Refactored dengan JavaDoc)

Program ini merupakan hasil refactoring dari program “Hitung Ongkir Sederhana” pada Modul 2.  
Kode telah diperbaiki agar lebih efisien, mudah dibaca, dan didokumentasikan menggunakan JavaDoc.

---

## 📘 Deskripsi Program

Program ini menghitung biaya ongkir berdasarkan jarak dan berat barang.  
Terdapat tiga kategori tarif:
- Jarak ≤ 5 km → Rp 5.000/kg
- Jarak ≤ 10 km → Rp 7.000/kg
- Jarak > 10 km → Rp 10.000/kg

Ditambah pajak 10% untuk total biaya akhir.

---

## 🧠 Konsep Refactoring yang Diterapkan

| No | Teknik Refactoring | Penjelasan |
|----|--------------------|------------|
| 1 | Extract Method | Memecah method main menjadi method kecil. |
| 2 | Use Constants | Tarif ongkir dibuat sebagai konstanta. |
| 3 | Improved Naming | Nama variabel dibuat lebih deskriptif. |
| 4 | Code Readability | Kode lebih mudah dibaca dan dimaintain. |

---

## ⚙️ Cara Menjalankan Program
```bash
javac HitungOngkir.java
java HitungOngkir
