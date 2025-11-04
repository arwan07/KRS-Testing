import java.util.ArrayList;
import java.util.List;

/**
 * Class Mahasiswa
 * Representasi mahasiswa dalam sistem KRS dengan business rules:
 * - Max 24 SKS jika IPK >= 3.0
 * - Max 20 SKS jika IPK < 3.0
 * - Tidak boleh ambil matakuliah yang sama 2x
 * 
 * @author Achmad Arwan
 * @version 1.0
 */
public class Mahasiswa {
    private String nim;
    private String nama;
    private double ipk;
    private List<MataKuliah> krsAktif;
    private List<MataKuliah> mataKuliahLulus; // untuk cek prerequisite
    
    /**
     * Constructor
     * @param nim NIM mahasiswa
     * @param nama Nama mahasiswa
     * @param ipk IPK mahasiswa (0.0 - 4.0)
     */
    public Mahasiswa(String nim, String nama, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.ipk = ipk;
        this.krsAktif = new ArrayList<>();
        this.mataKuliahLulus = new ArrayList<>();
    }
    
    /**
     * Ambil mata kuliah ke KRS
     * @param mk Mata kuliah yang akan diambil
     * @return true jika berhasil, false jika gagal
     */
    public boolean ambilMatakuliah(MataKuliah mk) {
        // Validasi: cek apakah melebihi batas SKS
        if (getTotalSKS() + mk.getSks() > getMaxSKS()) {
            System.out.println("❌ Gagal: Total SKS melebihi batas " + getMaxSKS());
            return false;
        }
        
        // Validasi: cek apakah sudah ambil matakuliah yang sama
        if (sudahAmbil(mk)) {
            System.out.println("❌ Gagal: Mata kuliah sudah diambil");
            return false;
        }
        
        // Validasi: cek apakah sudah lulus matakuliah yang sama
        if (sudahLulus(mk)) {
            System.out.println("❌ Gagal: Mata kuliah sudah pernah lulus");
            return false;
        }
        
        // Berhasil, tambahkan ke KRS
        krsAktif.add(mk);
        System.out.println("✅ Berhasil ambil: " + mk.getNama() + " (" + mk.getSks() + " SKS)");
        return true;
    }
    
    /**
     * Hapus mata kuliah dari KRS
     * @param kodeMK Kode mata kuliah yang akan dihapus
     * @return true jika berhasil, false jika tidak ditemukan
     */
    public boolean hapusMatakuliah(String kodeMK) {
        for (MataKuliah mk : krsAktif) {
            if (mk.getKode().equals(kodeMK)) {
                krsAktif.remove(mk);
                System.out.println("✅ Berhasil hapus: " + mk.getNama());
                return true;
            }
        }
        System.out.println("❌ Gagal: Mata kuliah tidak ditemukan di KRS");
        return false;
    }
    
    /**
     * Cek apakah mata kuliah sudah diambil di KRS aktif
     */
    public boolean sudahAmbil(MataKuliah mk) {
        return krsAktif.stream()
                .anyMatch(m -> m.getKode().equals(mk.getKode()));
    }
    
    /**
     * Cek apakah mata kuliah sudah lulus
     */
    public boolean sudahLulus(MataKuliah mk) {
        return mataKuliahLulus.stream()
                .anyMatch(m -> m.getKode().equals(mk.getKode()));
    }
    
    /**
     * Cek apakah mahasiswa sudah lulus prerequisite
     */
    public boolean sudahLulusPrerequisite(MataKuliah mk) {
        if (!mk.hasPrerequisite()) {
            return true; // tidak ada prerequisite
        }
        
        String prereqKode = mk.getPrerequisite();
        return mataKuliahLulus.stream()
                .anyMatch(m -> m.getKode().equals(prereqKode));
    }
    
    /**
     * Dapatkan batas maksimal SKS berdasarkan IPK
     * @return 24 jika IPK >= 3.0, 20 jika IPK < 3.0
     */
    public int getMaxSKS() {
        return ipk >= 3.0 ? 24 : 20;
    }
    
    /**
     * Hitung total SKS yang sudah diambil di semester ini
     * @return Total SKS KRS aktif
     */
    public int getTotalSKS() {
        return krsAktif.stream()
                .mapToInt(MataKuliah::getSks)
                .sum();
    }
    
    /**
     * Dapatkan jumlah mata kuliah yang diambil
     */
    public int getJumlahMatakuliah() {
        return krsAktif.size();
    }
    
    /**
     * Tambah mata kuliah ke daftar lulus (untuk testing prerequisite)
     */
    public void tambahMatakuliahLulus(MataKuliah mk) {
        if (!sudahLulus(mk)) {
            mataKuliahLulus.add(mk);
        }
    }
    
    /**
     * Clear KRS (untuk testing)
     */
    public void clearKRS() {
        krsAktif.clear();
    }
    
    // Getters
    public String getNim() {
        return nim;
    }
    
    public String getNama() {
        return nama;
    }
    
    public double getIpk() {
        return ipk;
    }
    
    public List<MataKuliah> getKrsAktif() {
        return new ArrayList<>(krsAktif);
    }
    
    public List<MataKuliah> getMataKuliahLulus() {
        return new ArrayList<>(mataKuliahLulus);
    }
    
    // Setters
    public void setIpk(double ipk) {
        this.ipk = ipk;
    }
    
    /**
     * Tampilkan info KRS
     */
    public void tampilkanKRS() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("KRS MAHASISWA");
        System.out.println("=".repeat(50));
        System.out.println("NIM   : " + nim);
        System.out.println("Nama  : " + nama);
        System.out.println("IPK   : " + ipk);
        System.out.println("Max   : " + getMaxSKS() + " SKS");
        System.out.println("Total : " + getTotalSKS() + " SKS");
        System.out.println("-".repeat(50));
        
        if (krsAktif.isEmpty()) {
            System.out.println("Belum ada mata kuliah yang diambil");
        } else {
            System.out.println("Mata Kuliah yang Diambil:");
            for (int i = 0; i < krsAktif.size(); i++) {
                MataKuliah mk = krsAktif.get(i);
                System.out.println((i + 1) + ". " + mk);
            }
        }
        System.out.println("=".repeat(50) + "\n");
    }
    
    @Override
    public String toString() {
        return String.format("%s - %s (IPK: %.2f)", nim, nama, ipk);
    }
}
