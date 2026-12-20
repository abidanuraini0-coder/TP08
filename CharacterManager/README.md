<img width="1272" height="588" alt="Screenshot 2026-10-16 042230" src="https://github.com/user-attachments/assets/9ee1abbe-d3c4-470d-a492-fb5ea3d96827" />

<img width="1135" height="880" alt="Screenshot 2026-12-20 205919" src="https://github.com/user-attachments/assets/b9639788-0992-4760-af20-ba63d1e6d2a6" />

<img width="1795" height="1005" alt="Screenshot 2026-12-20 210016" src="https://github.com/user-attachments/assets/d134d96f-f3f3-42d7-8156-ab4836597b39" />


# TP8 – Character Manager

## 1. Deskripsi Praktikum

Pada praktikum TP8 ini dilakukan pengembangan aplikasi Character Manager menggunakan bahasa pemrograman Java dengan antarmuka grafis berbasis Java Swing.

Aplikasi ini digunakan untuk menampilkan daftar karakter game yang memiliki informasi berupa nama, tipe karakter, dan level. Selain menampilkan data karakter, aplikasi juga menghitung jumlah karakter dan rata-rata level secara otomatis.

Pengembangan ini menerapkan konsep pemisahan tanggung jawab antara pengelolaan data (Model), tampilan aplikasi (View), dan proses inisialisasi aplikasi (Main).

## 2. Tujuan Praktikum

1. Memahami penerapan konsep Object-Oriented Programming (OOP) dalam Java.
2. Mengimplementasikan pengelolaan data karakter menggunakan ArrayList.
3. Menampilkan minimal lima karakter dalam antarmuka Java Swing.
4. Menerapkan layout manager untuk menyusun komponen aplikasi.
5. Memahami aliran data antara Main, CharacterManager, dan MainWindow.
6. Menghitung jumlah karakter dan rata-rata level secara otomatis.

## 3. Struktur Project

Struktur folder project Character Manager adalah sebagai berikut:

```text
CharacterManager/
│
├── src/
│   └── com/
│       └── unpri/
│           └── charactermanager/
│               │
│               ├── Main.java
│               │
│               ├── model/
│               │   ├── Character.java
│               │   ├── CharacterManager.java
│               │   └── CharacterType.java
│               │
│               └── view/
│                   └── MainWindow.java
│
├── README.md
└── screenshot/
```

## 4. Implementasi Lima Karakter

Pada pengembangan TP8, aplikasi menggunakan lima karakter dengan nama, tipe, dan level yang berbeda.

| No. | Nama Karakter | Tipe | Level |
|---|---|---|---:|
| 1 | Archer | ARCHER | 10 |
| 2 | Knight | WARRIOR | 20 |
| 3 | Mage | MAGE | 30 |
| 4 | Assassin | ASSASSIN | 40 |
| 5 | Paladin | TANK | 50 |

### Alasan Penambahan Karakter

**1. Assassin**

- Tipe: ASSASSIN
- Level: 40
- Alasan: Karakter Assassin dipilih karena memiliki kemampuan menyerang dengan cepat dan menghasilkan damage tinggi. Oleh karena itu, karakter ini diberikan level 40.

**2. Paladin**

- Tipe: TANK
- Level: 50
- Alasan: Karakter Paladin memiliki kemampuan pertahanan yang kuat dan daya tahan tinggi. Karakter ini diberikan level 50 sebagai karakter dengan level tertinggi dalam daftar.

Penambahan kedua karakter tersebut membuat jumlah karakter menjadi lima dan memengaruhi perhitungan rata-rata level secara otomatis.

## 5. Penjelasan Struktur Program

### A. Main.java

Main.java merupakan titik awal eksekusi aplikasi. File ini membuat objek CharacterManager, menambahkan lima objek karakter, kemudian mengirimkan objek manager ke MainWindow.

Aplikasi dijalankan menggunakan SwingUtilities.invokeLater() agar antarmuka Swing berjalan pada Event Dispatch Thread.

### B. Character.java

Character.java merupakan class yang menyimpan informasi setiap karakter, seperti:

- Nama karakter.
- Tipe karakter.
- Level.
- Hit Points (HP).
- Attack.
- Mana.

Class ini menerapkan encapsulation dengan menggunakan atribut private serta menyediakan getter dan setter untuk mengakses data.

Selain itu, terdapat method levelUp(), isAlive(), updateStats(), dan toString().

### C. CharacterManager.java

CharacterManager.java bertanggung jawab mengelola kumpulan data karakter menggunakan ArrayList.

Beberapa method yang digunakan antara lain:

- addCharacter(): Menambahkan karakter.
- findByName(): Mencari karakter berdasarkan nama.
- removeCharacter(): Menghapus karakter.
- getTotalCharacters(): Menghitung jumlah karakter.
- getAllCharacters(): Mengambil seluruh data karakter.
- getAverageLevel(): Menghitung rata-rata level.
- findByType(): Mencari karakter berdasarkan tipe.
- findStrongest(): Mencari karakter dengan attack tertinggi.

### D. CharacterType.java

CharacterType.java menggunakan enum untuk menentukan jenis karakter yang tersedia, yaitu:

- WARRIOR
- MAGE
- ARCHER
- HEALER
- ASSASSIN
- TANK

### E. MainWindow.java

MainWindow.java merupakan bagian View yang menampilkan antarmuka aplikasi menggunakan Java Swing.

Komponen yang digunakan antara lain JFrame, JPanel, JLabel, JScrollPane, dan BorderLayout.

Data karakter diperoleh melalui CharacterManager, kemudian ditampilkan menggunakan perulangan for.

## 6. Penjelasan Alur Data Program

Aliran data dalam aplikasi dimulai dari Main.java yang membuat lima objek karakter beserta nama, tipe, dan levelnya.

Selanjutnya, data tersebut dimasukkan ke CharacterManager menggunakan method addCharacter(). CharacterManager bertugas menyimpan dan mengelola data karakter.

Setelah data tersedia, objek CharacterManager dikirimkan ke MainWindow. MainWindow mengambil data melalui method getAllCharacters() dan menampilkan seluruh karakter secara dinamis menggunakan perulangan.

MainWindow juga mengambil jumlah karakter melalui getTotalCharacters() dan menghitung rata-rata level melalui getAverageLevel() untuk ditampilkan pada bagian statistik.

## 7. Penerapan Konsep MVC

Dalam project ini diterapkan pemisahan tanggung jawab yang mengacu pada konsep Model-View-Controller.

### Model

Model terdiri dari Character.java, CharacterManager.java, dan CharacterType.java.

Bagian ini bertanggung jawab menyimpan, mengatur, dan mengelola data karakter.

### View

View terdiri dari MainWindow.java.

Bagian ini bertanggung jawab menampilkan data karakter dan statistik kepada pengguna melalui antarmuka Java Swing.

### Main sebagai Penginisialisasi

Main.java berfungsi sebagai titik awal aplikasi yang membuat data karakter, menghubungkan CharacterManager dengan MainWindow, dan menjalankan aplikasi.

Pada implementasi ini belum terdapat class Controller terpisah. Dengan demikian, Main berfungsi sebagai penginisialisasi dan penghubung komponen aplikasi, bukan Controller MVC khusus.

## 8. Implementasi Layout

Pengaturan tampilan aplikasi menggunakan beberapa layout manager Java Swing.

1. BorderLayout digunakan untuk membagi area utama menjadi bagian judul, daftar karakter, dan statistik.
2. BoxLayout digunakan untuk menyusun daftar karakter secara vertikal.
3. JScrollPane digunakan agar daftar karakter tetap dapat diakses ketika area tampilan terbatas.
4. EmptyBorder digunakan untuk memberikan jarak antara komponen dan tepi panel.

Penggunaan layout manager membantu membuat susunan antarmuka lebih teratur dan menyesuaikan tampilan ketika ukuran jendela berubah.

## 9. Hasil Pengujian Aplikasi

Berdasarkan pengujian aplikasi, lima karakter berhasil ditampilkan dengan informasi nama, tipe, dan level masing-masing.

Hasil perhitungan rata-rata level:

(10 + 20 + 30 + 40 + 50) / 5 = 30

Hasil pengujian statistik:

| Keterangan | Hasil |
|---|---:|
| Total karakter | 5 |
| Total level | 150 |
| Rata-rata level | 30.00 |

### Pengujian Responsive Window

Pengujian dilakukan dengan mengubah ukuran jendela aplikasi.

- Ukuran normal: Memastikan seluruh karakter dan statistik tampil.
- Ukuran diperbesar: Memastikan komponen tetap tersusun dengan baik.
- Ukuran diperkecil: Memastikan daftar karakter tetap dapat diakses melalui area scroll.

## 10. Dokumentasi Screenshot

### Tampilan Project

Menampilkan struktur folder dan file Java dalam Visual Studio Code.

### Tampilan Aplikasi

Menampilkan daftar lima karakter beserta tipe dan level masing-masing.

### Pengujian Ukuran Jendela

Menampilkan hasil pengujian aplikasi pada ukuran jendela yang diperbesar dan diperkecil.

<!-- Masukkan screenshot asli ke folder screenshot dan sesuaikan nama file berikut -->

![Tampilan Project](screenshot/struktur-project.png)

![Tampilan Aplikasi](screenshot/tampilan-normal.png)

![Pengujian Jendela Diperbesar](screenshot/tampilan-maximize.png)

![Pengujian Jendela Diperkecil](screenshot/tampilan-resize.png)

## 11. Kesimpulan

Berdasarkan hasil praktikum TP8, aplikasi Character Manager berhasil dikembangkan menggunakan Java Swing dengan menerapkan konsep Object-Oriented Programming dan pemisahan tanggung jawab program.

Aplikasi berhasil menampilkan lima karakter, yaitu Archer, Knight, Mage, Assassin, dan Paladin. Data karakter dikelola menggunakan CharacterManager dan ditampilkan melalui MainWindow.

Selain itu, aplikasi berhasil menghitung jumlah karakter sebanyak lima dan memperoleh rata-rata level sebesar 30.00.

Melalui praktikum ini, dapat dipahami bagaimana pengelolaan data, penggunaan layout manager, serta hubungan antara Model dan View diterapkan dalam pengembangan aplikasi berbasis Java Swing.

https://docs.google.com/document/d/1leyUWFpan0bhNa1Ca5KwHS6zJ7V0Z0g1X_GOHhLh2ik/edit?usp=sharing
