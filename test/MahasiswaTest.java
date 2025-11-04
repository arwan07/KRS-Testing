import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Test untuk class Mahasiswa
 * Testing fokus pada method individual
 * 
 * @author Achmad Arwan
 * @version 1.0
 */
class MahasiswaTest {
    
    private Mahasiswa mahasiswaIPKTinggi;
    private Mahasiswa mahasiswaIPKRendah;
    private MataKuliah mkRPL;
    private MataKuliah mkPBO;
    private MataKuliah mkBASIS;
    
    /**
     * Setup: Dijalankan sebelum setiap test method
     * Inisialisasi objek yang dibutuhkan
     */
    @BeforeEach
    void setUp() {
        // Arrange: Setup data untuk testing
        mahasiswaIPKTinggi = new Mahasiswa("195150200111001", "Adi Pratama", 3.5);
        mahasiswaIPKRendah = new Mahasiswa("195150200111002", "Budi Santoso", 2.8);
        
        mkRPL = new MataKuliah("RPL", "Rekayasa Perangkat Lunak", 3);
        mkPBO = new MataKuliah("PBO", "Pemrograman Berorientasi Objek", 3);
        mkBASIS = new MataKuliah("BASIS", "Basis Data", 3);
    }
    
    /**
     * Cleanup: Dijalankan setelah setiap test method
     */
    @AfterEach
    void tearDown() {
        // Cleanup jika diperlukan
        mahasiswaIPKTinggi = null;
        mahasiswaIPKRendah = null;
    }
    
    // ========== TEST METHOD getMaxSKS() ==========
    
    /**
     * Test: Mahasiswa dengan IPK >= 3.0 harus dapat max 24 SKS
     */
    @Test
    @DisplayName("Test MaxSKS untuk IPK Tinggi (>= 3.0)")
    void testMaxSKS_IPKTinggi() {
        // Arrange: sudah di setUp()
        
        // Act: panggil method yang ditest
        int maxSKS = mahasiswaIPKTinggi.getMaxSKS();
        
        // Assert: verifikasi hasil
        assertEquals(24, maxSKS, "IPK >= 3.0 harus max 24 SKS");
    }
    
    /**
     * Test: Mahasiswa dengan IPK < 3.0 harus dapat max 20 SKS
     */
    @Test
    @DisplayName("Test MaxSKS untuk IPK Rendah (< 3.0)")
    void testMaxSKS_IPKRendah() {
        // Arrange: sudah di setUp()
        
        // Act
        int maxSKS = mahasiswaIPKRendah.getMaxSKS();
        
        // Assert
        assertEquals(20, maxSKS, "IPK < 3.0 harus max 20 SKS");
    }
    
    /**
     * Test: Boundary value - IPK tepat 3.0
     */
    @Test
    @DisplayName("Test MaxSKS untuk IPK Boundary (3.0)")
    void testMaxSKS_IPKBoundary() {
        // Arrange
        Mahasiswa mhsBoundary = new Mahasiswa("195150200111003", "Citra", 3.0);
        
        // Act
        int maxSKS = mhsBoundary.getMaxSKS();
        
        // Assert
        assertEquals(24, maxSKS, "IPK tepat 3.0 harus max 24 SKS");
    }
    
    // ========== TEST METHOD ambilMatakuliah() ==========
    
    /**
     * Test: Ambil mata kuliah berhasil (normal scenario)
     */
    @Test
    @DisplayName("Test Ambil Matakuliah - Berhasil")
    void testAmbilMatakuliah_Berhasil() {
        // Arrange: sudah di setUp()
        
        // Act
        boolean result = mahasiswaIPKTinggi.ambilMatakuliah(mkRPL);
        
        // Assert
        assertTrue(result, "Ambil matakuliah harus berhasil");
        assertEquals(3, mahasiswaIPKTinggi.getTotalSKS(), "Total SKS harus 3");
        assertEquals(1, mahasiswaIPKTinggi.getJumlahMatakuliah(), "Jumlah MK harus 1");
    }
    
    /**
     * Test: Ambil mata kuliah melebihi batas SKS
     */
    @Test
    @DisplayName("Test Ambil Matakuliah - Melebihi Batas SKS")
    void testAmbilMatakuliah_MelebihiBatas() {
        // Arrange: mahasiswa IPK rendah (max 20 SKS), sudah ambil 18 SKS
        MataKuliah mkBesar = new MataKuliah("TEST", "Test Besar", 18);
        mahasiswaIPKRendah.ambilMatakuliah(mkBesar);
        
        // Act: coba ambil 3 SKS lagi (total akan jadi 21 > 20)
        boolean result = mahasiswaIPKRendah.ambilMatakuliah(mkPBO);
        
        // Assert
        assertFalse(result, "Ambil matakuliah harus gagal karena melebihi batas");
        assertEquals(18, mahasiswaIPKRendah.getTotalSKS(), "Total SKS tetap 18");
    }
    
    /**
     * Test: Ambil mata kuliah yang sudah diambil (duplikat)
     */
    @Test
    @DisplayName("Test Ambil Matakuliah - Duplikat")
    void testAmbilMatakuliah_Duplikat() {
        // Arrange: ambil RPL dulu
        mahasiswaIPKTinggi.ambilMatakuliah(mkRPL);
        
        // Act: coba ambil RPL lagi
        boolean result = mahasiswaIPKTinggi.ambilMatakuliah(mkRPL);
        
        // Assert
        assertFalse(result, "Tidak boleh ambil matakuliah yang sama 2x");
        assertEquals(3, mahasiswaIPKTinggi.getTotalSKS(), "Total SKS tetap 3");
        assertEquals(1, mahasiswaIPKTinggi.getJumlahMatakuliah(), "Jumlah MK tetap 1");
    }
    
    /**
     * Test: Ambil mata kuliah yang sudah lulus
     */
    @Test
    @DisplayName("Test Ambil Matakuliah - Sudah Lulus")
    void testAmbilMatakuliah_SudahLulus() {
        // Arrange: tambahkan RPL ke daftar lulus
        mahasiswaIPKTinggi.tambahMatakuliahLulus(mkRPL);
        
        // Act: coba ambil RPL
        boolean result = mahasiswaIPKTinggi.ambilMatakuliah(mkRPL);
        
        // Assert
        assertFalse(result, "Tidak boleh ambil matakuliah yang sudah lulus");
        assertEquals(0, mahasiswaIPKTinggi.getTotalSKS(), "Total SKS tetap 0");
    }
    
    /**
     * Test: Ambil multiple mata kuliah
     */
    @Test
    @DisplayName("Test Ambil Multiple Matakuliah")
    void testAmbilMultipleMatakuliah() {
        // Act: ambil 3 mata kuliah
        assertTrue(mahasiswaIPKTinggi.ambilMatakuliah(mkRPL));
        assertTrue(mahasiswaIPKTinggi.ambilMatakuliah(mkPBO));
        assertTrue(mahasiswaIPKTinggi.ambilMatakuliah(mkBASIS));
        
        // Assert
        assertEquals(9, mahasiswaIPKTinggi.getTotalSKS(), "Total SKS harus 9");
        assertEquals(3, mahasiswaIPKTinggi.getJumlahMatakuliah(), "Jumlah MK harus 3");
    }
    
    // ========== TEST METHOD hapusMatakuliah() ==========
    
    /**
     * Test: Hapus mata kuliah berhasil
     */
    @Test
    @DisplayName("Test Hapus Matakuliah - Berhasil")
    void testHapusMatakuliah_Berhasil() {
        // Arrange: ambil matakuliah dulu
        mahasiswaIPKTinggi.ambilMatakuliah(mkRPL);
        
        // Act: hapus matakuliah
        boolean result = mahasiswaIPKTinggi.hapusMatakuliah("RPL");
        
        // Assert
        assertTrue(result, "Hapus matakuliah harus berhasil");
        assertEquals(0, mahasiswaIPKTinggi.getTotalSKS(), "Total SKS harus 0");
        assertEquals(0, mahasiswaIPKTinggi.getJumlahMatakuliah(), "Jumlah MK harus 0");
    }
    
    /**
     * Test: Hapus mata kuliah yang tidak ada
     */
    @Test
    @DisplayName("Test Hapus Matakuliah - Tidak Ada")
    void testHapusMatakuliah_TidakAda() {
        // Act: coba hapus matakuliah yang tidak ada
        boolean result = mahasiswaIPKTinggi.hapusMatakuliah("RPL");
        
        // Assert
        assertFalse(result, "Hapus matakuliah harus gagal karena tidak ada");
    }
    
    // ========== TEST METHOD getTotalSKS() ==========
    
    /**
     * Test: Hitung total SKS kosong
     */
    @Test
    @DisplayName("Test Total SKS - Kosong")
    void testGetTotalSKS_Kosong() {
        // Act
        int totalSKS = mahasiswaIPKTinggi.getTotalSKS();
        
        // Assert
        assertEquals(0, totalSKS, "Total SKS awal harus 0");
    }
    
    /**
     * Test: Hitung total SKS setelah ambil matakuliah
     */
    @Test
    @DisplayName("Test Total SKS - Setelah Ambil MK")
    void testGetTotalSKS_SetelahAmbil() {
        // Arrange & Act
        mahasiswaIPKTinggi.ambilMatakuliah(mkRPL);    // 3 SKS
        mahasiswaIPKTinggi.ambilMatakuliah(mkPBO);    // 3 SKS
        mahasiswaIPKTinggi.ambilMatakuliah(mkBASIS);  // 3 SKS
        
        // Assert
        assertEquals(9, mahasiswaIPKTinggi.getTotalSKS(), "Total SKS harus 9");
    }
    
    // ========== TEST METHOD sudahLulusPrerequisite() ==========
    
    /**
     * Test: Cek prerequisite - sudah lulus
     */
    @Test
    @DisplayName("Test Prerequisite - Sudah Lulus")
    void testPrerequisite_SudahLulus() {
        // Arrange: buat matakuliah dengan prerequisite
        MataKuliah mkSD = new MataKuliah("SD", "Struktur Data", 3, "ALGO");
        MataKuliah mkALGO = new MataKuliah("ALGO", "Algoritma", 3);
        
        // Tambahkan ALGO ke daftar lulus
        mahasiswaIPKTinggi.tambahMatakuliahLulus(mkALGO);
        
        // Act
        boolean result = mahasiswaIPKTinggi.sudahLulusPrerequisite(mkSD);
        
        // Assert
        assertTrue(result, "Harus lulus prerequisite");
    }
    
    /**
     * Test: Cek prerequisite - belum lulus
     */
    @Test
    @DisplayName("Test Prerequisite - Belum Lulus")
    void testPrerequisite_BelumLulus() {
        // Arrange
        MataKuliah mkSD = new MataKuliah("SD", "Struktur Data", 3, "ALGO");
        
        // Act
        boolean result = mahasiswaIPKTinggi.sudahLulusPrerequisite(mkSD);
        
        // Assert
        assertFalse(result, "Belum lulus prerequisite");
    }
    
    /**
     * Test: Cek prerequisite - tidak ada prerequisite
     */
    @Test
    @DisplayName("Test Prerequisite - Tidak Ada")
    void testPrerequisite_TidakAda() {
        // Act: mata kuliah tanpa prerequisite
        boolean result = mahasiswaIPKTinggi.sudahLulusPrerequisite(mkRPL);
        
        // Assert
        assertTrue(result, "Tidak ada prerequisite harus return true");
    }
    
    // ========== TEST EDGE CASES ==========
    
    /**
     * Test: IPK boundary values
     */
    @Test
    @DisplayName("Test IPK Boundary Values")
    void testIPK_BoundaryValues() {
        Mahasiswa mhs1 = new Mahasiswa("001", "Test1", 0.0);
        Mahasiswa mhs2 = new Mahasiswa("002", "Test2", 4.0);
        Mahasiswa mhs3 = new Mahasiswa("003", "Test3", 2.99);
        Mahasiswa mhs4 = new Mahasiswa("004", "Test4", 3.01);
        
        assertEquals(20, mhs1.getMaxSKS(), "IPK 0.0 harus max 20 SKS");
        assertEquals(24, mhs2.getMaxSKS(), "IPK 4.0 harus max 24 SKS");
        assertEquals(20, mhs3.getMaxSKS(), "IPK 2.99 harus max 20 SKS");
        assertEquals(24, mhs4.getMaxSKS(), "IPK 3.01 harus max 24 SKS");
    }
    
    /**
     * Test: Ambil mata kuliah sampai batas maksimal
     */
    @Test
    @DisplayName("Test Ambil MK Sampai Batas Maksimal")
    void testAmbilMK_SampaiBatasMaksimal() {
        // Arrange: mahasiswa IPK tinggi (max 24 SKS)
        // Ambil 8 mata kuliah @ 3 SKS = 24 SKS
        
        // Act & Assert
        for (int i = 1; i <= 8; i++) {
            MataKuliah mk = new MataKuliah("MK" + i, "Mata Kuliah " + i, 3);
            assertTrue(mahasiswaIPKTinggi.ambilMatakuliah(mk), 
                      "Harus bisa ambil MK ke-" + i);
        }
        
        assertEquals(24, mahasiswaIPKTinggi.getTotalSKS(), "Total harus 24 SKS");
        
        // Act: coba ambil 1 lagi
        MataKuliah mk9 = new MataKuliah("MK9", "Mata Kuliah 9", 3);
        boolean result = mahasiswaIPKTinggi.ambilMatakuliah(mk9);
        
        // Assert
        assertFalse(result, "Tidak boleh ambil lebih dari 24 SKS");
        assertEquals(24, mahasiswaIPKTinggi.getTotalSKS(), "Total tetap 24 SKS");
    }
}
