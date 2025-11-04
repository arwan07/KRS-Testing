import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.List;
import java.util.ArrayList;

/**
 * MataKuliahRepository
 * Simulasi database untuk menyimpan data mata kuliah
 * 
 * @author Achmad Arwan
 * @version 1.0
 */
public class MataKuliahRepository {
    private Map<String, MataKuliah> database;
    
    public MataKuliahRepository() {
        this.database = new HashMap<>();
        initDefaultMataKuliah();
    }
    
    /**
     * Inisialisasi mata kuliah default
     */
    private void initDefaultMataKuliah() {
        // Semester 1-2 (tanpa prerequisite)
        save(new MataKuliah("ALGO", "Algoritma dan Pemrograman", 3));
        save(new MataKuliah("MATDIS", "Matematika Diskrit", 3));
        save(new MataKuliah("KALKULUS", "Kalkulus", 3));
        
        // Semester 3-4 (dengan prerequisite)
        save(new MataKuliah("SD", "Struktur Data", 3, "ALGO"));
        save(new MataKuliah("PBO", "Pemrograman Berorientasi Objek", 3, "ALGO"));
        save(new MataKuliah("BASIS", "Basis Data", 3, "SD"));
        
        // Semester 5-6 (dengan prerequisite)
        save(new MataKuliah("RPL", "Rekayasa Perangkat Lunak", 3, "PBO"));
        save(new MataKuliah("SISOP", "Sistem Operasi", 3, "SD"));
        save(new MataKuliah("JARKOM", "Jaringan Komputer", 3, "SISOP"));
        save(new MataKuliah("WEB", "Pemrograman Web", 3, "BASIS"));
    }
    
    /**
     * Simpan mata kuliah ke database
     */
    public void save(MataKuliah mataKuliah) {
        database.put(mataKuliah.getKode(), mataKuliah);
    }
    
    /**
     * Cari mata kuliah berdasarkan kode
     */
    public MataKuliah findByKode(String kode) {
        return database.get(kode);
    }
    
    /**
     * Cari mata kuliah berdasarkan kode (Optional)
     */
    public Optional<MataKuliah> findByKodeOptional(String kode) {
        return Optional.ofNullable(database.get(kode));
    }
    
    /**
     * Dapatkan semua mata kuliah
     */
    public List<MataKuliah> findAll() {
        return new ArrayList<>(database.values());
    }
    
    /**
     * Cek apakah mata kuliah ada
     */
    public boolean exists(String kode) {
        return database.containsKey(kode);
    }
    
    /**
     * Hapus mata kuliah
     */
    public boolean delete(String kode) {
        return database.remove(kode) != null;
    }
    
    /**
     * Clear semua data (untuk testing)
     */
    public void clear() {
        database.clear();
    }
    
    /**
     * Tampilkan semua mata kuliah
     */
    public void tampilkanSemuaMataKuliah() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("DAFTAR MATA KULIAH");
        System.out.println("=".repeat(60));
        
        for (MataKuliah mk : database.values()) {
            String prereq = mk.hasPrerequisite() ? 
                " (Prerequisite: " + mk.getPrerequisite() + ")" : "";
            System.out.println(mk + prereq);
        }
        
        System.out.println("=".repeat(60) + "\n");
    }
}
