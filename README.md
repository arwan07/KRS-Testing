# Sistem KRS (Kartu Rencana Studi) - Testing Project

Project ini dibuat untuk mempraktikkan materi **Unit Testing** dan **Functional Testing** menggunakan Java dan JUnit 5.

## 📚 Deskripsi

Sistem KRS adalah aplikasi simulasi untuk proses pengambilan mata kuliah mahasiswa dengan business rules:
- Mahasiswa dengan IPK ≥ 3.0 maksimal 24 SKS
- Mahasiswa dengan IPK < 3.0 maksimal 20 SKS  
- Tidak boleh mengambil mata kuliah yang sama 2x
- Harus memenuhi prerequisite mata kuliah
- Minimal 12 SKS untuk submit KRS

## 📁 Struktur Project

```
KRS-Testing/
├── src/                          # Source code
│   ├── MataKuliah.java          # Entity mata kuliah
│   ├── Mahasiswa.java           # Entity mahasiswa
│   ├── MahasiswaRepository.java # Repository mahasiswa
│   ├── MataKuliahRepository.java# Repository mata kuliah
│   ├── KRSService.java          # Business logic
│   └── KRSDemo.java             # Demo aplikasi
│
└── test/                         # Test code
    ├── MahasiswaTest.java       # Unit test untuk Mahasiswa
    └── KRSFunctionalTest.java   # Functional test untuk KRSService
```

## 🎯 Learning Objectives

Setelah mempraktikkan project ini, mahasiswa mampu:
1. ✅ Membedakan unit testing vs functional testing
2. ✅ Menulis test case dengan JUnit 5
3. ✅ Menggunakan annotations (@Test, @BeforeEach, @AfterEach, dll)
4. ✅ Menggunakan assertions (assertEquals, assertTrue, assertFalse)
5. ✅ Menerapkan AAA pattern (Arrange-Act-Assert)
6. ✅ Testing business logic dan validasi
7. ✅ Testing edge cases dan error handling

## 🚀 Cara Menjalankan

### Prerequisite
- Java JDK 11 atau lebih tinggi
- JUnit 5 library

### Compile Source Code
```bash
cd src
javac *.java
```

### Run Demo
```bash
java KRSDemo
```

### Run Unit Tests (dengan JUnit)
```bash
# Di direktori test/
javac -cp .:junit-platform-console-standalone-1.9.3.jar *.java
java -jar junit-platform-console-standalone-1.9.3.jar --class-path . --scan-class-path
```

## 📝 Penjelasan Code

### 1. Entity Classes

#### MataKuliah.java
```java
public class MataKuliah {
    private String kode;
    private String nama;
    private int sks;
    private String prerequisite;
    // ... methods
}
```
Representasi mata kuliah dengan kode, nama, SKS, dan prerequisite.

#### Mahasiswa.java
```java
public class Mahasiswa {
    private String nim;
    private String nama;
    private double ipk;
    private List<MataKuliah> krsAktif;
    // ... methods
}
```
Representasi mahasiswa dengan business logic untuk ambil/hapus mata kuliah.

**Key Methods:**
- `getMaxSKS()`: Return 24 jika IPK ≥ 3.0, 20 jika < 3.0
- `ambilMatakuliah(MataKuliah mk)`: Ambil mata kuliah dengan validasi
- `getTotalSKS()`: Hitung total SKS yang diambil
- `sudahLulusPrerequisite(MataKuliah mk)`: Cek prerequisite

### 2. Repository Classes

Simulasi database menggunakan HashMap:
- `MahasiswaRepository`: CRUD operations untuk mahasiswa
- `MataKuliahRepository`: CRUD operations untuk mata kuliah

### 3. Service Layer

#### KRSService.java
Business logic layer yang mengkoordinasi repository:
- `prosesKRS(String nim, String kodeMK)`: Proses ambil mata kuliah
- `hapusKRS(String nim, String kodeMK)`: Hapus mata kuliah
- `validasiKRS(String nim)`: Validasi minimal 12 SKS
- `submitKRS(String nim)`: Submit/finalisasi KRS

### 4. Unit Tests

#### MahasiswaTest.java
Testing individual methods di class Mahasiswa:

**Test Categories:**
- ✅ Test `getMaxSKS()`: IPK tinggi, rendah, boundary
- ✅ Test `ambilMatakuliah()`: berhasil, melebihi batas, duplikat
- ✅ Test `hapusMatakuliah()`: berhasil, tidak ada
- ✅ Test `getTotalSKS()`: kosong, setelah ambil
- ✅ Test prerequisite: sudah lulus, belum lulus, tidak ada

**Total Tests:** 20+ test cases

### 5. Functional Tests

#### KRSFunctionalTest.java
Testing end-to-end flow dan business logic:

**Test Categories:**
- ✅ Proses KRS: success, mahasiswa not found, MK not found
- ✅ Validasi batas SKS: IPK tinggi vs rendah
- ✅ Test duplikat dan prerequisite
- ✅ Hapus KRS
- ✅ Validasi & submit KRS
- ✅ Skenario lengkap

**Total Tests:** 15+ test cases

## 🧪 Test Examples

### Unit Test Example
```java
@Test
@DisplayName("Test MaxSKS untuk IPK Tinggi (>= 3.0)")
void testMaxSKS_IPKTinggi() {
    // Arrange
    Mahasiswa mhs = new Mahasiswa("001", "Adi", 3.5);
    
    // Act
    int maxSKS = mhs.getMaxSKS();
    
    // Assert
    assertEquals(24, maxSKS, "IPK >= 3.0 harus max 24 SKS");
}
```

### Functional Test Example
```java
@Test
@DisplayName("Functional Test: Proses KRS - Success")
void testProsesKRS_Success() {
    // Act
    boolean result = service.prosesKRS("195150200111001", "RPL");
    
    // Assert
    assertTrue(result, "Proses KRS harus berhasil");
    
    // Verify data tersimpan
    Mahasiswa mhs = mahasiswaRepo.findByNim("195150200111001");
    assertEquals(3, mhs.getTotalSKS(), "Total SKS harus 3");
}
```

## 📊 Test Coverage

Target minimal: **80% code coverage**

Coverage per class:
- ✅ Mahasiswa.java: ~90%
- ✅ MataKuliah.java: ~85%
- ✅ KRSService.java: ~88%
- ✅ Repository classes: ~75%

## 🎓 Konsep Testing

### AAA Pattern
Setiap test mengikuti pattern:
1. **Arrange**: Setup data dan kondisi awal
2. **Act**: Eksekusi method yang ditest
3. **Assert**: Verifikasi hasil

### Test Independence
- Setiap test berdiri sendiri (independent)
- Tidak bergantung pada urutan eksekusi
- Menggunakan `@BeforeEach` untuk setup
- Menggunakan `@AfterEach` untuk cleanup

### Edge Cases
Test mencakup:
- ✅ Normal scenarios (happy path)
- ✅ Boundary values (IPK 3.0, max SKS)
- ✅ Error cases (not found, validation failed)
- ✅ Edge cases (duplikat, prerequisite)

## 🔧 Latihan

### Latihan 1: Tambah Test
Tambahkan unit test untuk:
- Test setIpk() method
- Test clearKRS() method
- Test getJumlahMatakuliah() boundary

### Latihan 2: Tambah Validasi
Implementasikan dan test:
- Validasi: SKS mata kuliah harus 1-6
- Validasi: Nama tidak boleh kosong
- Validasi: IPK harus 0.0-4.0

### Latihan 3: Skenario Kompleks
Buat functional test untuk:
- Mahasiswa ambil 8 MK, hapus 2, tambah 2 lagi
- Test cascade prerequisite (A→B→C)
- Test multiple mahasiswa ambil MK sama

## 📖 Resources

### JUnit 5 Documentation
- https://junit.org/junit5/docs/current/user-guide/

### Best Practices
1. Test names should be descriptive
2. One assertion per test (recommended)
3. Test both positive and negative cases
4. Mock external dependencies
5. Keep tests simple and readable

## 👨‍🏫 Author

**Dr. Achmad Arwan, S.Kom., M.Kom.**  
Fakultas Ilmu Komputer  
Universitas Brawijaya  
Email: arwan@ub.ac.id

## 📄 License

Educational purpose only - Universitas Brawijaya 2025

## 🙏 Acknowledgments

Materi ini dibuat untuk mendukung perkuliahan:
- Rekayasa Perangkat Lunak
- Pemrograman Berorientasi Objek
- Software Testing & Quality Assurance

---

**Happy Testing! 🎉**

*"Code without tests is broken by design."* - Jacob Kaplan-Moss
