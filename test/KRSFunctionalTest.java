import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Functional Test untuk KRSService
 * Testing end-to-end flow dan business logic
 * 
 * @author Achmad Arwan
 * @version 1.0
 */
class KRSFunctionalTest {
    
    private KRSService service;
    private MahasiswaRepository mahasiswaRepo;
    private MataKuliahRepository mkRepo;
    
    /**
     * Setup: Dijalankan sekali sebelum semua test
     */
    @BeforeAll
    static void initAll() {
        System.out.println("=== Starting KRS Functional Tests ===");
    }
    
    /**
     * Setup: Dijalankan sebelum setiap test method
     */
    @BeforeEach
    void setUp() {
        // Arrange: Setup service dengan dependency injection
        mahasiswaRepo = new MahasiswaRepository();
        mkRepo = new MataKuliahRepository();
        service = new KRSService(mahasiswaRepo, mkRepo);
        
        // Setup data mahasiswa untuk testing
        Mahasiswa mhs1 = new Mahasiswa("195150200111001", "Adi Pratama", 3.5);
        Mahasiswa mhs2 = new Mahasiswa("195150200111002", "Budi Santoso", 2.8);
        Mahasiswa mhs3 = new Mahasiswa("195150200111003", "Citra Dewi", 3.2);
        
        mahasiswaRepo.save(mhs1);
        mahasiswaRepo.save(mhs2);
        mahasiswaRepo.save(mhs3);
    }
    
    /**
     * Cleanup: Dijalankan setelah semua test selesai
     */
    @AfterAll
    static void tearDownAll() {
        System.out.println("=== KRS Functional Tests Completed ===");
    }
    
    // ========== TEST PROSES KRS - HAPPY PATH ==========
    
    /**
     * Test: Proses KRS berhasil (skenario normal)
     */
    @Test
    @DisplayName("Functional Test: Proses KRS - Success")
    void testProsesKRS_Success() {
        // Act: mahasiswa ambil mata kuliah
        boolean result = service.prosesKRS("195150200111001", "RPL");
        
        // Assert
        assertTrue(result, "Proses KRS harus berhasil");
        
        // Verify: data tersimpan di database
        Mahasiswa mhs = mahasiswaRepo.findByNim("195150200111001");
        assertEquals(3, mhs.getTotalSKS(), "Total SKS harus 3");
        assertTrue(mhs.sudahAmbil(mkRepo.findByKode("RPL")), "Harus ada di KRS");
    }
    
    /**
     * Test: Proses KRS multiple mata kuliah
     */
    @Test
    @DisplayName("Functional Test: Proses KRS Multiple MK - Success")
    void testProsesKRS_MultipleMK_Success() {
        // Arrange
        String nim = "195150200111001";
        
        // Act: ambil 3 mata kuliah
        assertTrue(service.prosesKRS(nim, "ALGO"));
        assertTrue(service.prosesKRS(nim, "MATDIS"));
        assertTrue(service.prosesKRS(nim, "KALKULUS"));
        
        // Assert
        Mahasiswa mhs = mahasiswaRepo.findByNim(nim);
        assertEquals(9, mhs.getTotalSKS(), "Total SKS harus 9");
        assertEquals(3, mhs.getJumlahMatakuliah(), "Jumlah MK harus 3");
    }
    
    // ========== TEST PROSES KRS - ERROR CASES ==========
    
    /**
     * Test: Proses KRS gagal - mahasiswa tidak ditemukan
     */
    @Test
    @DisplayName("Functional Test: Proses KRS - Mahasiswa Not Found")
    void testProsesKRS_MahasiswaNotFound() {
        // Act: NIM tidak ada di database
        boolean result = service.prosesKRS("999999999", "RPL");
        
        // Assert
        assertFalse(result, "Proses KRS harus gagal karena mahasiswa tidak ditemukan");
    }
    
    /**
     * Test: Proses KRS gagal - mata kuliah tidak ditemukan
     */
    @Test
    @DisplayName("Functional Test: Proses KRS - Mata Kuliah Not Found")
    void testProsesKRS_MataKuliahNotFound() {
        // Act: kode MK tidak ada di database
        boolean result = service.prosesKRS("195150200111001", "INVALID");
        
        // Assert
        assertFalse(result, "Proses KRS harus gagal karena MK tidak ditemukan");
    }
    
    /**
     * Test: Proses KRS gagal - melebihi batas SKS
     */
    @Test
    @DisplayName("Functional Test: Proses KRS - Melebihi Batas SKS")
    void testProsesKRS_MelebihiBatasSKS() {
        // Arrange: mahasiswa IPK rendah (max 20 SKS)
        String nim = "195150200111002";
        
        // Ambil mata kuliah sampai 18 SKS
        service.prosesKRS(nim, "ALGO");    // 3 SKS
        service.prosesKRS(nim, "MATDIS");  // 3 SKS
        service.prosesKRS(nim, "KALKULUS"); // 3 SKS
        service.prosesKRS(nim, "PBO");     // 3 SKS
        service.prosesKRS(nim, "BASIS");   // 3 SKS
        service.prosesKRS(nim, "WEB");     // 3 SKS
        // Total: 18 SKS
        
        // Act: coba ambil 3 SKS lagi (total akan jadi 21 > 20)
        boolean result = service.prosesKRS(nim, "RPL");
        
        // Assert
        assertFalse(result, "Proses KRS harus gagal karena melebihi batas");
        
        Mahasiswa mhs = mahasiswaRepo.findByNim(nim);
        assertEquals(18, mhs.getTotalSKS(), "Total SKS tetap 18");
    }
    
    /**
     * Test: Proses KRS gagal - duplikat mata kuliah
     */
    @Test
    @DisplayName("Functional Test: Proses KRS - Duplikat")
    void testProsesKRS_Duplikat() {
        // Arrange: ambil RPL dulu
        String nim = "195150200111001";
        service.prosesKRS(nim, "RPL");
        
        // Act: coba ambil RPL lagi
        boolean result = service.prosesKRS(nim, "RPL");
        
        // Assert
        assertFalse(result, "Proses KRS harus gagal karena duplikat");
        
        Mahasiswa mhs = mahasiswaRepo.findByNim(nim);
        assertEquals(3, mhs.getTotalSKS(), "Total SKS tetap 3");
        assertEquals(1, mhs.getJumlahMatakuliah(), "Jumlah MK tetap 1");
    }
    
    // ========== TEST PREREQUISITE ==========
    
    /**
     * Test: Proses KRS gagal - prerequisite belum lulus
     */
    @Test
    @DisplayName("Functional Test: Proses KRS - Prerequisite Not Met")
    void testProsesKRS_PrerequisiteNotMet() {
        // Act: coba ambil SD (prerequisite: ALGO) tanpa lulus ALGO dulu
        boolean result = service.prosesKRS("195150200111001", "SD");
        
        // Assert
        assertFalse(result, "Proses KRS harus gagal karena prerequisite belum lulus");
    }
    
    /**
     * Test: Proses KRS berhasil - prerequisite sudah lulus
     */
    @Test
    @DisplayName("Functional Test: Proses KRS - Prerequisite Met")
    void testProsesKRS_PrerequisiteMet() {
        // Arrange: mahasiswa sudah lulus ALGO
        String nim = "195150200111001";
        Mahasiswa mhs = mahasiswaRepo.findByNim(nim);
        MataKuliah mkALGO = mkRepo.findByKode("ALGO");
        mhs.tambahMatakuliahLulus(mkALGO);
        mahasiswaRepo.save(mhs);
        
        // Act: ambil SD (prerequisite: ALGO)
        boolean result = service.prosesKRS(nim, "SD");
        
        // Assert
        assertTrue(result, "Proses KRS harus berhasil karena prerequisite sudah lulus");
    }
    
    // ========== TEST HAPUS KRS ==========
    
    /**
     * Test: Hapus KRS berhasil
     */
    @Test
    @DisplayName("Functional Test: Hapus KRS - Success")
    void testHapusKRS_Success() {
        // Arrange: ambil mata kuliah dulu
        String nim = "195150200111001";
        service.prosesKRS(nim, "RPL");
        
        // Act: hapus mata kuliah
        boolean result = service.hapusKRS(nim, "RPL");
        
        // Assert
        assertTrue(result, "Hapus KRS harus berhasil");
        
        Mahasiswa mhs = mahasiswaRepo.findByNim(nim);
        assertEquals(0, mhs.getTotalSKS(), "Total SKS harus 0");
    }
    
    /**
     * Test: Hapus KRS gagal - mahasiswa tidak ditemukan
     */
    @Test
    @DisplayName("Functional Test: Hapus KRS - Mahasiswa Not Found")
    void testHapusKRS_MahasiswaNotFound() {
        // Act
        boolean result = service.hapusKRS("999999999", "RPL");
        
        // Assert
        assertFalse(result, "Hapus KRS harus gagal karena mahasiswa tidak ditemukan");
    }
    
    // ========== TEST VALIDASI & SUBMIT KRS ==========
    
    /**
     * Test: Validasi KRS berhasil (minimal 12 SKS)
     */
    @Test
    @DisplayName("Functional Test: Validasi KRS - Valid")
    void testValidasiKRS_Valid() {
        // Arrange: ambil 4 mata kuliah (12 SKS)
        String nim = "195150200111001";
        service.prosesKRS(nim, "ALGO");
        service.prosesKRS(nim, "MATDIS");
        service.prosesKRS(nim, "KALKULUS");
        service.prosesKRS(nim, "PBO");
        
        // Act
        boolean result = service.validasiKRS(nim);
        
        // Assert
        assertTrue(result, "Validasi KRS harus berhasil (>= 12 SKS)");
    }
    
    /**
     * Test: Validasi KRS gagal (kurang dari 12 SKS)
     */
    @Test
    @DisplayName("Functional Test: Validasi KRS - Invalid (< 12 SKS)")
    void testValidasiKRS_Invalid() {
        // Arrange: ambil 2 mata kuliah (6 SKS)
        String nim = "195150200111001";
        service.prosesKRS(nim, "ALGO");
        service.prosesKRS(nim, "MATDIS");
        
        // Act
        boolean result = service.validasiKRS(nim);
        
        // Assert
        assertFalse(result, "Validasi KRS harus gagal karena < 12 SKS");
    }
    
    /**
     * Test: Submit KRS berhasil
     */
    @Test
    @DisplayName("Functional Test: Submit KRS - Success")
    void testSubmitKRS_Success() {
        // Arrange: ambil 4 mata kuliah (12 SKS)
        String nim = "195150200111001";
        service.prosesKRS(nim, "ALGO");
        service.prosesKRS(nim, "MATDIS");
        service.prosesKRS(nim, "KALKULUS");
        service.prosesKRS(nim, "PBO");
        
        // Act
        boolean result = service.submitKRS(nim);
        
        // Assert
        assertTrue(result, "Submit KRS harus berhasil");
    }
    
    /**
     * Test: Submit KRS gagal - kurang dari 12 SKS
     */
    @Test
    @DisplayName("Functional Test: Submit KRS - Failed (< 12 SKS)")
    void testSubmitKRS_Failed() {
        // Arrange: ambil 2 mata kuliah (6 SKS)
        String nim = "195150200111001";
        service.prosesKRS(nim, "ALGO");
        service.prosesKRS(nim, "MATDIS");
        
        // Act
        boolean result = service.submitKRS(nim);
        
        // Assert
        assertFalse(result, "Submit KRS harus gagal karena < 12 SKS");
    }
    
    // ========== TEST SKENARIO LENGKAP ==========
    
    /**
     * Test: Skenario lengkap - mahasiswa IPK rendah
     * Mahasiswa dengan IPK < 3.0 (max 20 SKS)
     */
    @Test
    @DisplayName("Functional Test: Skenario Lengkap - IPK Rendah")
    void testSkenarioLengkap_IPKRendah() {
        // Given: Mahasiswa dengan IPK 2.8 (max 20 SKS)
        String nim = "195150200111002";
        
        // When: Ambil 6 mata kuliah (18 SKS)
        assertTrue(service.prosesKRS(nim, "ALGO"));     // 3 SKS
        assertTrue(service.prosesKRS(nim, "MATDIS"));   // 3 SKS
        assertTrue(service.prosesKRS(nim, "KALKULUS")); // 3 SKS
        assertTrue(service.prosesKRS(nim, "PBO"));      // 3 SKS
        assertTrue(service.prosesKRS(nim, "BASIS"));    // 3 SKS
        assertTrue(service.prosesKRS(nim, "WEB"));      // 3 SKS
        
        // Then: Gagal ambil mata kuliah ke-7 karena melebihi batas
        assertFalse(service.prosesKRS(nim, "RPL"));     // 3 SKS → total 21 > 20
        
        // Verify
        Mahasiswa mhs = mahasiswaRepo.findByNim(nim);
        assertEquals(18, mhs.getTotalSKS(), "Total SKS harus 18");
        assertEquals(6, mhs.getJumlahMatakuliah(), "Jumlah MK harus 6");
    }
    
    /**
     * Test: Skenario lengkap - mahasiswa IPK tinggi
     * Mahasiswa dengan IPK >= 3.0 (max 24 SKS)
     */
    @Test
    @DisplayName("Functional Test: Skenario Lengkap - IPK Tinggi")
    void testSkenarioLengkap_IPKTinggi() {
        // Given: Mahasiswa dengan IPK 3.5 (max 24 SKS)
        String nim = "195150200111001";
        
        // When: Ambil 8 mata kuliah (24 SKS)
        assertTrue(service.prosesKRS(nim, "ALGO"));
        assertTrue(service.prosesKRS(nim, "MATDIS"));
        assertTrue(service.prosesKRS(nim, "KALKULUS"));
        assertTrue(service.prosesKRS(nim, "PBO"));
        assertTrue(service.prosesKRS(nim, "BASIS"));
        assertTrue(service.prosesKRS(nim, "WEB"));
        assertTrue(service.prosesKRS(nim, "SISOP"));
        assertTrue(service.prosesKRS(nim, "JARKOM"));
        
        // Then: Berhasil, total 24 SKS
        Mahasiswa mhs = mahasiswaRepo.findByNim(nim);
        assertEquals(24, mhs.getTotalSKS(), "Total SKS harus 24");
        
        // And: Submit KRS berhasil
        assertTrue(service.submitKRS(nim), "Submit KRS harus berhasil");
    }
    
    /**
     * Test: Skenario lengkap - dengan prerequisite
     */
    @Test
    @DisplayName("Functional Test: Skenario Lengkap - Dengan Prerequisite")
    void testSkenarioLengkap_DenganPrerequisite() {
        // Given: Mahasiswa yang sudah lulus ALGO dan PBO
        String nim = "195150200111003";
        Mahasiswa mhs = mahasiswaRepo.findByNim(nim);
        
        MataKuliah mkALGO = mkRepo.findByKode("ALGO");
        MataKuliah mkPBO = mkRepo.findByKode("PBO");
        mhs.tambahMatakuliahLulus(mkALGO);
        mhs.tambahMatakuliahLulus(mkPBO);
        mahasiswaRepo.save(mhs);
        
        // When: Ambil SD (prerequisite: ALGO)
        assertTrue(service.prosesKRS(nim, "SD"), "Harus berhasil karena ALGO sudah lulus");
        
        // When: Ambil RPL (prerequisite: PBO)
        assertTrue(service.prosesKRS(nim, "RPL"), "Harus berhasil karena PBO sudah lulus");
        
        // When: Coba ambil BASIS (prerequisite: SD) - SD belum lulus
        // Note: SD baru diambil di semester ini, belum lulus
        Mahasiswa mhsUpdated = mahasiswaRepo.findByNim(nim);
        MataKuliah mkBASIS = mkRepo.findByKode("BASIS");
        assertFalse(mhsUpdated.sudahLulusPrerequisite(mkBASIS), 
                   "BASIS memerlukan SD yang belum lulus");
    }
    
    /**
     * Test: Skenario lengkap - hapus dan tambah ulang
     */
    @Test
    @DisplayName("Functional Test: Skenario Lengkap - Hapus & Tambah Ulang")
    void testSkenarioLengkap_HapusTambahUlang() {
        // Given
        String nim = "195150200111001";
        
        // When: Ambil 3 mata kuliah
        service.prosesKRS(nim, "ALGO");
        service.prosesKRS(nim, "MATDIS");
        service.prosesKRS(nim, "KALKULUS");
        
        Mahasiswa mhs1 = mahasiswaRepo.findByNim(nim);
        assertEquals(9, mhs1.getTotalSKS(), "Total SKS harus 9");
        
        // When: Hapus 1 mata kuliah
        service.hapusKRS(nim, "MATDIS");
        
        Mahasiswa mhs2 = mahasiswaRepo.findByNim(nim);
        assertEquals(6, mhs2.getTotalSKS(), "Total SKS harus 6 setelah hapus");
        
        // When: Tambah mata kuliah baru
        service.prosesKRS(nim, "PBO");
        
        // Then
        Mahasiswa mhs3 = mahasiswaRepo.findByNim(nim);
        assertEquals(9, mhs3.getTotalSKS(), "Total SKS harus 9 lagi");
        assertEquals(3, mhs3.getJumlahMatakuliah(), "Jumlah MK harus 3");
    }
}
