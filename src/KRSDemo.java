/**
 * Demo aplikasi sistem KRS
 * Mendemonstrasikan penggunaan class-class yang sudah dibuat
 * 
 * @author Achmad Arwan
 * @version 1.0
 */
public class KRSDemo {
    
    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("DEMO SISTEM KRS - UNIVERSITAS BRAWIJAYA");
        System.out.println("=".repeat(60));
        
        // Inisialisasi service
        KRSService service = new KRSService();
        MahasiswaRepository mahasiswaRepo = service.getMahasiswaRepo();
        MataKuliahRepository mkRepo = service.getMkRepo();
        
        // ========== DEMO 1: Setup Data Mahasiswa ==========
        System.out.println("\n📝 DEMO 1: Setup Data Mahasiswa");
        System.out.println("-".repeat(60));
        
        Mahasiswa mhs1 = new Mahasiswa("195150200111001", "Adi Pratama", 3.5);
        Mahasiswa mhs2 = new Mahasiswa("195150200111002", "Budi Santoso", 2.8);
        Mahasiswa mhs3 = new Mahasiswa("195150200111003", "Citra Dewi", 3.2);
        
        mahasiswaRepo.save(mhs1);
        mahasiswaRepo.save(mhs2);
        mahasiswaRepo.save(mhs3);
        
        System.out.println("✅ Data mahasiswa berhasil disimpan:");
        System.out.println("   - " + mhs1);
        System.out.println("   - " + mhs2);
        System.out.println("   - " + mhs3);
        
        // ========== DEMO 2: Lihat Daftar Mata Kuliah ==========
        System.out.println("\n📚 DEMO 2: Daftar Mata Kuliah Tersedia");
        System.out.println("-".repeat(60));
        mkRepo.tampilkanSemuaMataKuliah();
        
        // ========== DEMO 3: Proses KRS - Mahasiswa IPK Tinggi ==========
        System.out.println("\n🎓 DEMO 3: Proses KRS - Mahasiswa IPK Tinggi");
        System.out.println("-".repeat(60));
        System.out.println("Mahasiswa: " + mhs1.getNama() + " (IPK: " + mhs1.getIpk() + ")");
        System.out.println("Max SKS: " + mhs1.getMaxSKS());
        System.out.println();
        
        service.prosesKRS("195150200111001", "ALGO");
        service.prosesKRS("195150200111001", "MATDIS");
        service.prosesKRS("195150200111001", "KALKULUS");
        service.prosesKRS("195150200111001", "PBO");
        service.prosesKRS("195150200111001", "BASIS");
        
        mhs1 = mahasiswaRepo.findByNim("195150200111001");
        mhs1.tampilkanKRS();
        
        // ========== DEMO 4: Proses KRS - Mahasiswa IPK Rendah ==========
        System.out.println("\n📉 DEMO 4: Proses KRS - Mahasiswa IPK Rendah");
        System.out.println("-".repeat(60));
        System.out.println("Mahasiswa: " + mhs2.getNama() + " (IPK: " + mhs2.getIpk() + ")");
        System.out.println("Max SKS: " + mhs2.getMaxSKS());
        System.out.println();
        
        service.prosesKRS("195150200111002", "ALGO");
        service.prosesKRS("195150200111002", "MATDIS");
        service.prosesKRS("195150200111002", "KALKULUS");
        service.prosesKRS("195150200111002", "PBO");
        service.prosesKRS("195150200111002", "BASIS");
        service.prosesKRS("195150200111002", "WEB");
        
        // Coba ambil 1 lagi (akan melebihi batas 20 SKS)
        System.out.println("\n⚠️ Coba ambil mata kuliah ke-7:");
        service.prosesKRS("195150200111002", "RPL");
        
        mhs2 = mahasiswaRepo.findByNim("195150200111002");
        mhs2.tampilkanKRS();
        
        // ========== DEMO 5: Test Duplikat ==========
        System.out.println("\n⚠️ DEMO 5: Test Duplikat Mata Kuliah");
        System.out.println("-".repeat(60));
        System.out.println("Coba ambil ALGO lagi (sudah diambil):");
        service.prosesKRS("195150200111001", "ALGO");
        
        // ========== DEMO 6: Test Prerequisite ==========
        System.out.println("\n🔗 DEMO 6: Test Prerequisite");
        System.out.println("-".repeat(60));
        
        System.out.println("Coba ambil SD (prerequisite: ALGO) tanpa lulus ALGO:");
        service.prosesKRS("195150200111003", "SD");
        
        System.out.println("\nSekarang, mahasiswa sudah lulus ALGO:");
        mhs3 = mahasiswaRepo.findByNim("195150200111003");
        MataKuliah mkALGO = mkRepo.findByKode("ALGO");
        mhs3.tambahMatakuliahLulus(mkALGO);
        mahasiswaRepo.save(mhs3);
        
        System.out.println("Coba ambil SD lagi:");
        service.prosesKRS("195150200111003", "SD");
        
        mhs3 = mahasiswaRepo.findByNim("195150200111003");
        mhs3.tampilkanKRS();
        
        // ========== DEMO 7: Hapus Mata Kuliah ==========
        System.out.println("\n🗑️ DEMO 7: Hapus Mata Kuliah dari KRS");
        System.out.println("-".repeat(60));
        
        System.out.println("KRS " + mhs1.getNama() + " sebelum hapus:");
        System.out.println("Total SKS: " + mhs1.getTotalSKS());
        
        service.hapusKRS("195150200111001", "BASIS");
        
        mhs1 = mahasiswaRepo.findByNim("195150200111001");
        System.out.println("\nKRS setelah hapus:");
        System.out.println("Total SKS: " + mhs1.getTotalSKS());
        mhs1.tampilkanKRS();
        
        // ========== DEMO 8: Validasi & Submit KRS ==========
        System.out.println("\n✅ DEMO 8: Validasi & Submit KRS");
        System.out.println("-".repeat(60));
        
        System.out.println("Validasi KRS " + mhs1.getNama() + ":");
        if (service.validasiKRS("195150200111001")) {
            System.out.println("\n📤 Submit KRS:");
            service.submitKRS("195150200111001");
        }
        
        System.out.println("\nValidasi KRS " + mhs3.getNama() + ":");
        if (!service.validasiKRS("195150200111003")) {
            System.out.println("❌ KRS tidak bisa disubmit (kurang dari 12 SKS)");
        }
        
        // ========== DEMO 9: Skenario Complete ==========
        System.out.println("\n🎯 DEMO 9: Skenario Lengkap");
        System.out.println("-".repeat(60));
        
        // Buat mahasiswa baru
        Mahasiswa mhs4 = new Mahasiswa("195150200111004", "Doni Ramadan", 3.8);
        mahasiswaRepo.save(mhs4);
        
        System.out.println("Mahasiswa baru: " + mhs4);
        System.out.println("Max SKS: " + mhs4.getMaxSKS());
        System.out.println();
        
        // Ambil 8 mata kuliah (24 SKS)
        String[] kodeMK = {"ALGO", "MATDIS", "KALKULUS", "PBO", "BASIS", "WEB", "SISOP", "JARKOM"};
        
        System.out.println("Proses mengambil 8 mata kuliah:");
        for (String kode : kodeMK) {
            service.prosesKRS("195150200111004", kode);
        }
        
        mhs4 = mahasiswaRepo.findByNim("195150200111004");
        mhs4.tampilkanKRS();
        
        // Validasi dan submit
        if (service.validasiKRS("195150200111004")) {
            service.submitKRS("195150200111004");
        }
        
        // ========== SUMMARY ==========
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SUMMARY");
        System.out.println("=".repeat(60));
        System.out.println("Total mahasiswa terdaftar: " + mahasiswaRepo.count());
        System.out.println("Total mata kuliah tersedia: " + mkRepo.findAll().size());
        System.out.println("\nStatus KRS:");
        
        for (int i = 1; i <= 4; i++) {
            String nim = String.format("19515020011100%d", i);
            Mahasiswa mhs = mahasiswaRepo.findByNim(nim);
            if (mhs != null) {
                System.out.printf("- %s: %d SKS (%d MK)%n", 
                    mhs.getNama(), mhs.getTotalSKS(), mhs.getJumlahMatakuliah());
            }
        }
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("✅ DEMO SELESAI");
        System.out.println("=".repeat(60));
    }
}
