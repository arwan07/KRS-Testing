import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * LATIHAN FUNCTIONAL TESTING
 * 
 * File ini berisi skeleton untuk latihan membuat functional test.
 * Lengkapi method-method test yang masih kosong.
 * 
 * @author Your Name
 * @version 1.0
 */
class KRSServiceLatihan {
    
    private KRSService service;
    private MahasiswaRepository mahasiswaRepo;
    private MataKuliahRepository mkRepo;
    
    @BeforeEach
    void setUp() {
        mahasiswaRepo = new MahasiswaRepository();
        mkRepo = new MataKuliahRepository();
        service = new KRSService(mahasiswaRepo, mkRepo);
        
        // Setup mahasiswa untuk testing
        Mahasiswa mhs1 = new Mahasiswa("001", "Mahasiswa 1", 3.5);
        Mahasiswa mhs2 = new Mahasiswa("002", "Mahasiswa 2", 2.8);
        mahasiswaRepo.save(mhs1);
        mahasiswaRepo.save(mhs2);
    }
    
    // ========== LATIHAN 1: Flow Lengkap ==========
    
    /**
     * TODO: Test flow ambil 3 MK, hapus 1, tambah 2 lagi
     * 
     * Instruksi:
     * 1. Mahasiswa ambil ALGO, MATDIS, KALKULUS (9 SKS)
     * 2. Hapus MATDIS (6 SKS)
     * 3. Tambah PBO, BASIS (12 SKS)
     * 4. Assert total SKS = 12
     * 5. Assert jumlah MK = 4
     */
    @Test
    @DisplayName("Latihan 1: Test Flow Ambil-Hapus-Tambah")
    void testFlow_AmbilHapusTambah() {
        // TODO: Implement test
        
        fail("Test belum diimplementasikan");
    }
    
    // ========== LATIHAN 2: Cascade Prerequisite ==========
    
    /**
     * TODO: Test cascade prerequisite (ALGO → SD → BASIS)
     * 
     * Instruksi:
     * 1. Coba ambil BASIS tanpa lulus SD (harus gagal)
     * 2. Tambahkan SD ke daftar lulus
     * 3. Coba ambil BASIS lagi (masih gagal, karena SD prerequisite ALGO)
     * 4. Tambahkan ALGO ke daftar lulus
     * 5. Tambahkan SD ke daftar lulus
     * 6. Ambil BASIS (sekarang berhasil)
     * 
     * Note: Perlu modifikasi class untuk support cascade prerequisite
     */
    @Test
    @DisplayName("Latihan 2: Test Cascade Prerequisite")
    void testCascadePrerequisite() {
        // TODO: Implement test
        
        fail("Test belum diimplementasikan");
    }
    
    // ========== LATIHAN 3: Multiple Mahasiswa ==========
    
    /**
     * TODO: Test multiple mahasiswa ambil MK yang sama
     * 
     * Instruksi:
     * 1. Mahasiswa 1 ambil RPL
     * 2. Mahasiswa 2 ambil RPL
     * 3. Assert kedua mahasiswa berhasil ambil
     * 4. Verify data di repository
     */
    @Test
    @DisplayName("Latihan 3: Test Multiple Mahasiswa Same MK")
    void testMultipleMahasiswa_SameMK() {
        // TODO: Implement test
        
        fail("Test belum diimplementasikan");
    }
    
    // ========== LATIHAN 4: Edge Case - Max Capacity ==========
    
    /**
     * TODO: Test mahasiswa ambil MK sampai batas maksimal
     * 
     * Instruksi:
     * 1. Mahasiswa IPK tinggi (max 24 SKS)
     * 2. Ambil 8 mata kuliah @ 3 SKS (total 24)
     * 3. Assert semua berhasil
     * 4. Coba ambil 1 lagi (harus gagal)
     */
    @Test
    @DisplayName("Latihan 4: Test Max Capacity")
    void testMaxCapacity() {
        // TODO: Implement test
        
        fail("Test belum diimplementasikan");
    }
    
    // ========== LATIHAN 5: Transaction-like Behavior ==========
    
    /**
     * TODO: Test rollback jika ada error
     * 
     * Instruksi:
     * 1. Ambil 2 mata kuliah berhasil
     * 2. Coba ambil mata kuliah tidak valid (error)
     * 3. Verify 2 mata kuliah pertama masih ada
     * 4. Total SKS tetap sama
     * 
     * Note: Ini simulasi transaction behavior
     */
    @Test
    @DisplayName("Latihan 5: Test Transaction-like Rollback")
    void testTransactionRollback() {
        // TODO: Implement test
        
        fail("Test belum diimplementasikan");
    }
    
    // ========== LATIHAN 6: Validasi Submit KRS ==========
    
    /**
     * TODO: Test submit KRS dengan berbagai kondisi
     * 
     * Instruksi:
     * 1. Test submit dengan < 12 SKS (gagal)
     * 2. Test submit dengan = 12 SKS (berhasil)
     * 3. Test submit dengan > 12 SKS (berhasil)
     * 4. Test submit dengan 0 SKS (gagal)
     */
    @Test
    @DisplayName("Latihan 6: Test Submit KRS Validation")
    void testSubmitKRS_Validation() {
        // TODO: Implement test
        
        fail("Test belum diimplementasikan");
    }
    
    // ========== LATIHAN 7: Concurrent Access ==========
    
    /**
     * TODO: Test concurrent access (simulasi)
     * 
     * Instruksi:
     * 1. Mahasiswa 1 ambil RPL
     * 2. Mahasiswa 2 juga ambil RPL (simultan)
     * 3. Keduanya harus berhasil
     * 4. Tidak ada data corruption
     * 
     * Note: Ini simulasi, bukan real concurrent test
     */
    @Test
    @DisplayName("Latihan 7: Test Concurrent Access")
    void testConcurrentAccess() {
        // TODO: Implement test
        
        fail("Test belum diimplementasikan");
    }
    
    // ========== LATIHAN 8: Error Recovery ==========
    
    /**
     * TODO: Test error recovery
     * 
     * Instruksi:
     * 1. Coba proses dengan NIM null (handle error)
     * 2. Coba proses dengan kode MK null (handle error)
     * 3. System harus tetap stable
     * 4. Tidak ada exception yang tidak tertangani
     */
    @Test
    @DisplayName("Latihan 8: Test Error Recovery")
    void testErrorRecovery() {
        // TODO: Implement test
        
        fail("Test belum diimplementasikan");
    }
    
    // ========== BONUS: Integration Test ==========
    
    /**
     * BONUS: Test full user journey
     * 
     * Instruksi:
     * 1. Mahasiswa baru daftar
     * 2. Login ke sistem
     * 3. Lihat daftar MK
     * 4. Ambil 5 mata kuliah
     * 5. Hapus 1 mata kuliah
     * 6. Submit KRS
     * 7. Verify semua step berhasil
     */
    @Test
    @DisplayName("BONUS: Test Full User Journey")
    void testFullUserJourney() {
        // TODO: Implement test
        
        fail("Test belum diimplementasikan");
    }
    
    /**
     * BONUS: Test dengan data volume besar
     * 
     * Instruksi:
     * 1. Buat 1000 mahasiswa
     * 2. Setiap mahasiswa ambil 5 MK
     * 3. Verify semua berhasil
     * 4. Measure performance
     */
    @Test
    @DisplayName("BONUS: Test High Volume Data")
    void testHighVolumeData() {
        // TODO: Implement test
        
        fail("Test belum diimplementasikan");
    }
}
