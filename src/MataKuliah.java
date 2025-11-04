/**
 * Class MataKuliah
 * Representasi mata kuliah dalam sistem KRS
 * 
 * @author Achmad Arwan
 * @version 1.0
 */
public class MataKuliah {
    private String kode;
    private String nama;
    private int sks;
    private String prerequisite; // kode mata kuliah prerequisite (optional)
    
    /**
     * Constructor
     * @param kode Kode mata kuliah (misal: "RPL")
     * @param nama Nama mata kuliah (misal: "Rekayasa Perangkat Lunak")
     * @param sks Jumlah SKS (misal: 3)
     */
    public MataKuliah(String kode, String nama, int sks) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.prerequisite = null;
    }
    
    /**
     * Constructor dengan prerequisite
     */
    public MataKuliah(String kode, String nama, int sks, String prerequisite) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.prerequisite = prerequisite;
    }
    
    // Getters
    public String getKode() {
        return kode;
    }
    
    public String getNama() {
        return nama;
    }
    
    public int getSks() {
        return sks;
    }
    
    public String getPrerequisite() {
        return prerequisite;
    }
    
    public boolean hasPrerequisite() {
        return prerequisite != null && !prerequisite.isEmpty();
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        MataKuliah that = (MataKuliah) obj;
        return kode.equals(that.kode);
    }
    
    @Override
    public int hashCode() {
        return kode.hashCode();
    }
    
    @Override
    public String toString() {
        return String.format("%s - %s (%d SKS)", kode, nama, sks);
    }
}
