import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * MahasiswaRepository
 * Simulasi database untuk menyimpan data mahasiswa
 * Dalam real application, ini akan terhubung ke database
 * 
 * @author Achmad Arwan
 * @version 1.0
 */
public class MahasiswaRepository {
    private Map<String, Mahasiswa> database;
    
    public MahasiswaRepository() {
        this.database = new HashMap<>();
    }
    
    /**
     * Simpan mahasiswa ke database
     * @param mahasiswa Mahasiswa yang akan disimpan
     */
    public void save(Mahasiswa mahasiswa) {
        database.put(mahasiswa.getNim(), mahasiswa);
        System.out.println("💾 Data mahasiswa " + mahasiswa.getNim() + " tersimpan");
    }
    
    /**
     * Cari mahasiswa berdasarkan NIM
     * @param nim NIM mahasiswa
     * @return Mahasiswa jika ditemukan, null jika tidak
     */
    public Mahasiswa findByNim(String nim) {
        return database.get(nim);
    }
    
    /**
     * Cari mahasiswa berdasarkan NIM (Optional)
     * @param nim NIM mahasiswa
     * @return Optional<Mahasiswa>
     */
    public Optional<Mahasiswa> findByNimOptional(String nim) {
        return Optional.ofNullable(database.get(nim));
    }
    
    /**
     * Cek apakah mahasiswa ada
     * @param nim NIM mahasiswa
     * @return true jika ada, false jika tidak
     */
    public boolean exists(String nim) {
        return database.containsKey(nim);
    }
    
    /**
     * Hapus mahasiswa dari database
     * @param nim NIM mahasiswa
     * @return true jika berhasil dihapus, false jika tidak ditemukan
     */
    public boolean delete(String nim) {
        return database.remove(nim) != null;
    }
    
    /**
     * Dapatkan jumlah mahasiswa
     * @return Jumlah mahasiswa dalam database
     */
    public int count() {
        return database.size();
    }
    
    /**
     * Clear semua data (untuk testing)
     */
    public void clear() {
        database.clear();
    }
}
