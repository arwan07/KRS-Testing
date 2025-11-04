/**
 * KRSService
 * Business logic untuk proses KRS
 * Layer service yang mengkoordinasi Mahasiswa dan MataKuliah
 * 
 * @author Achmad Arwan
 * @version 1.0
 */
public class KRSService {
    private MahasiswaRepository mahasiswaRepo;
    private MataKuliahRepository mkRepo;
    
    /**
     * Constructor
     */
    public KRSService() {
        this.mahasiswaRepo = new MahasiswaRepository();
        this.mkRepo = new MataKuliahRepository();
    }
    
    /**
     * Constructor dengan dependency injection (untuk testing)
     */
    public KRSService(MahasiswaRepository mahasiswaRepo, MataKuliahRepository mkRepo) {
        this.mahasiswaRepo = mahasiswaRepo;
        this.mkRepo = mkRepo;
    }
    
    /**
     * Proses KRS: Mahasiswa mengambil mata kuliah
     * 
     * @param nim NIM mahasiswa
     * @param kodeMK Kode mata kuliah
     * @return true jika berhasil, false jika gagal
     */
    public boolean prosesKRS(String nim, String kodeMK) {
        // 1. Validasi: Cari mahasiswa
        Mahasiswa mhs = mahasiswaRepo.findByNim(nim);
        if (mhs == null) {
            System.out.println("❌ Error: Mahasiswa dengan NIM " + nim + " tidak ditemukan");
            return false;
        }
        
        // 2. Validasi: Cari mata kuliah
        MataKuliah mk = mkRepo.findByKode(kodeMK);
        if (mk == null) {
            System.out.println("❌ Error: Mata kuliah dengan kode " + kodeMK + " tidak ditemukan");
            return false;
        }
        
        // 3. Validasi: Cek prerequisite
        if (!cekPrerequisite(mhs, mk)) {
            System.out.println("❌ Error: Prerequisite " + mk.getPrerequisite() + " belum lulus");
            return false;
        }
        
        // 4. Proses ambil mata kuliah
        boolean success = mhs.ambilMatakuliah(mk);
        
        // 5. Simpan perubahan ke database jika berhasil
        if (success) {
            mahasiswaRepo.save(mhs);
        }
        
        return success;
    }
    
    /**
     * Cek apakah mahasiswa sudah lulus prerequisite
     * 
     * @param mhs Mahasiswa
     * @param mk Mata kuliah yang akan diambil
     * @return true jika sudah lulus prerequisite atau tidak ada prerequisite
     */
    public boolean cekPrerequisite(Mahasiswa mhs, MataKuliah mk) {
        if (!mk.hasPrerequisite()) {
            return true; // tidak ada prerequisite
        }
        
        return mhs.sudahLulusPrerequisite(mk);
    }
    
    /**
     * Hapus mata kuliah dari KRS
     * 
     * @param nim NIM mahasiswa
     * @param kodeMK Kode mata kuliah
     * @return true jika berhasil, false jika gagal
     */
    public boolean hapusKRS(String nim, String kodeMK) {
        Mahasiswa mhs = mahasiswaRepo.findByNim(nim);
        if (mhs == null) {
            System.out.println("❌ Error: Mahasiswa tidak ditemukan");
            return false;
        }
        
        boolean success = mhs.hapusMatakuliah(kodeMK);
        
        if (success) {
            mahasiswaRepo.save(mhs);
        }
        
        return success;
    }
    
    /**
     * Validasi KRS lengkap (untuk submit final)
     * 
     * @param nim NIM mahasiswa
     * @return true jika valid (minimal 12 SKS), false jika tidak
     */
    public boolean validasiKRS(String nim) {
        Mahasiswa mhs = mahasiswaRepo.findByNim(nim);
        if (mhs == null) {
            return false;
        }
        
        int totalSKS = mhs.getTotalSKS();
        
        if (totalSKS < 12) {
            System.out.println("❌ KRS tidak valid: Minimal 12 SKS (sekarang: " + totalSKS + " SKS)");
            return false;
        }
        
        System.out.println("✅ KRS valid: Total " + totalSKS + " SKS");
        return true;
    }
    
    /**
     * Submit KRS (finalisasi)
     * 
     * @param nim NIM mahasiswa
     * @return true jika berhasil submit, false jika gagal
     */
    public boolean submitKRS(String nim) {
        if (!validasiKRS(nim)) {
            return false;
        }
        
        Mahasiswa mhs = mahasiswaRepo.findByNim(nim);
        System.out.println("✅ KRS berhasil disubmit untuk " + mhs.getNama());
        System.out.println("📋 Total: " + mhs.getTotalSKS() + " SKS, " + 
                          mhs.getJumlahMatakuliah() + " mata kuliah");
        return true;
    }
    
    // Getters untuk testing
    public MahasiswaRepository getMahasiswaRepo() {
        return mahasiswaRepo;
    }
    
    public MataKuliahRepository getMkRepo() {
        return mkRepo;
    }
}
