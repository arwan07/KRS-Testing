import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * LATIHAN UNIT TESTING
 * 
 * File ini berisi skeleton untuk latihan membuat unit test.
 * Lengkapi method-method test yang masih kosong.
 * 
 * @author Your Name
 * @version 1.0
 */
class MahasiswaLatihan {
    
    private Mahasiswa mahasiswa;
    private MataKuliah mk1, mk2, mk3;
    
    @BeforeEach
    void setUp() {
        mahasiswa = new Mahasiswa("195150200111999", "Latihan Test", 3.5);
        mk1 = new MataKuliah("MK1", "Mata Kuliah 1", 3);
        mk2 = new MataKuliah("MK2", "Mata Kuliah 2", 4);
        mk3 = new MataKuliah("MK3", "Mata Kuliah 3", 2);
    }
    
    // ========== LATIHAN 1: Test setIpk() ==========
    
    /**
     * TODO: Test setIpk dengan IPK valid
     * 
     * Instruksi:
     * 1. Set IPK mahasiswa menjadi 3.8
     * 2. Assert bahwa IPK berubah menjadi 3.8
     * 3. Assert bahwa maxSKS sekarang 24
     */
    @Test
    @DisplayName("Latihan 1a: Test setIpk - IPK Valid")
    void testSetIpk_Valid() {
        // TODO: Implement test
        
        // Arrange
        
        // Act
        
        // Assert
        
        fail("Test belum diimplementasikan");
    }
    
    /**
     * TODO: Test setIpk yang mengubah maxSKS
     * 
     * Instruksi:
     * 1. Set IPK mahasiswa menjadi 2.5 (dari 3.5)
     * 2. Assert bahwa maxSKS berubah dari 24 menjadi 20
     */
    @Test
    @DisplayName("Latihan 1b: Test setIpk - Mengubah MaxSKS")
    void testSetIpk_UbahMaxSKS() {
        // TODO: Implement test
        
        fail("Test belum diimplementasikan");
    }
    
    // ========== LATIHAN 2: Test clearKRS() ==========
    
    /**
     * TODO: Test clearKRS menghapus semua mata kuliah
     * 
     * Instruksi:
     * 1. Ambil 3 mata kuliah
     * 2. Assert total SKS bukan 0
     * 3. Panggil clearKRS()
     * 4. Assert total SKS sekarang 0
     * 5. Assert jumlah mata kuliah 0
     */
    @Test
    @DisplayName("Latihan 2: Test clearKRS")
    void testClearKRS() {
        // TODO: Implement test
        
        fail("Test belum diimplementasikan");
    }
    
    // ========== LATIHAN 3: Test getJumlahMatakuliah() ==========
    
    /**
     * TODO: Test jumlah mata kuliah setelah ambil dan hapus
     * 
     * Instruksi:
     * 1. Assert jumlah awal = 0
     * 2. Ambil 2 mata kuliah
     * 3. Assert jumlah = 2
     * 4. Hapus 1 mata kuliah
     * 5. Assert jumlah = 1
     */
    @Test
    @DisplayName("Latihan 3: Test Jumlah Matakuliah")
    void testGetJumlahMatakuliah() {
        // TODO: Implement test
        
        fail("Test belum diimplementasikan");
    }
    
    // ========== LATIHAN 4: Test Edge Cases ==========
    
    /**
     * TODO: Test ambil mata kuliah dengan SKS berbeda-beda
     * 
     * Instruksi:
     * 1. Ambil mk1 (3 SKS) - harus berhasil
     * 2. Ambil mk2 (4 SKS) - harus berhasil
     * 3. Ambil mk3 (2 SKS) - harus berhasil
     * 4. Assert total SKS = 9
     */
    @Test
    @DisplayName("Latihan 4a: Test Ambil MK dengan SKS Berbeda")
    void testAmbilMK_SKSBerbeda() {
        // TODO: Implement test
        
        fail("Test belum diimplementasikan");
    }
    
    /**
     * TODO: Test mahasiswa dengan IPK boundary 2.99
     * 
     * Instruksi:
     * 1. Buat mahasiswa baru dengan IPK 2.99
     * 2. Assert maxSKS = 20 (bukan 24)
     */
    @Test
    @DisplayName("Latihan 4b: Test IPK Boundary 2.99")
    void testIPK_Boundary_299() {
        // TODO: Implement test
        
        fail("Test belum diimplementasikan");
    }
    
    /**
     * TODO: Test mahasiswa dengan IPK boundary 3.00
     * 
     * Instruksi:
     * 1. Buat mahasiswa baru dengan IPK 3.00
     * 2. Assert maxSKS = 24
     */
    @Test
    @DisplayName("Latihan 4c: Test IPK Boundary 3.00")
    void testIPK_Boundary_300() {
        // TODO: Implement test
        
        fail("Test belum diimplementasikan");
    }
    
    // ========== LATIHAN 5: Test Multiple Operations ==========
    
    /**
     * TODO: Test skenario kompleks
     * 
     * Instruksi:
     * 1. Ambil 3 mata kuliah (9 SKS)
     * 2. Hapus 1 mata kuliah
     * 3. Ambil 2 mata kuliah lagi
     * 4. Assert total SKS yang benar
     * 5. Assert jumlah mata kuliah yang benar
     */
    @Test
    @DisplayName("Latihan 5: Test Skenario Kompleks")
    void testSkenarioKompleks() {
        // TODO: Implement test
        
        fail("Test belum diimplementasikan");
    }
    
    // ========== LATIHAN 6: Test Validasi SKS Mata Kuliah ==========
    
    /**
     * TODO: Test mata kuliah dengan SKS tidak valid (0 SKS)
     * 
     * Instruksi:
     * 1. Buat mata kuliah dengan SKS 0
     * 2. Coba ambil mata kuliah tersebut
     * 3. Pikirkan: Apakah harus berhasil atau gagal?
     * 4. Implement validasi jika perlu
     */
    @Test
    @DisplayName("Latihan 6a: Test SKS Tidak Valid (0)")
    void testSKS_TidakValid_Nol() {
        // TODO: Implement test
        // Hint: Mungkin perlu tambah validasi di class MataKuliah
        
        fail("Test belum diimplementasikan");
    }
    
    /**
     * TODO: Test mata kuliah dengan SKS tidak valid (negatif)
     * 
     * Instruksi:
     * 1. Buat mata kuliah dengan SKS -3
     * 2. Coba ambil mata kuliah tersebut
     * 3. Implement validasi yang sesuai
     */
    @Test
    @DisplayName("Latihan 6b: Test SKS Tidak Valid (Negatif)")
    void testSKS_TidakValid_Negatif() {
        // TODO: Implement test
        
        fail("Test belum diimplementasikan");
    }
    
    // ========== BONUS: Advanced Testing ==========
    
    /**
     * BONUS: Test performance - ambil banyak mata kuliah
     * 
     * Instruksi:
     * 1. Ambil 100 mata kuliah (dalam loop)
     * 2. Measure waktu eksekusi
     * 3. Assert waktu < 1 detik
     */
    @Test
    @DisplayName("BONUS: Test Performance")
    void testPerformance_AmbilBanyakMK() {
        // TODO: Implement test
        // Hint: Gunakan System.nanoTime()
        
        fail("Test belum diimplementasikan");
    }
}
