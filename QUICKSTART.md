# Quick Start Guide - KRS Testing Project

## 🚀 Cara Cepat Memulai

### Step 1: Navigasi ke Project
```bash
cd "source code/KRS-Testing"
```

### Step 2: Compile Source Code
```bash
cd src
javac *.java
```

### Step 3: Run Demo
```bash
java KRSDemo
```

## 📁 File Structure Overview

```
KRS-Testing/
│
├── src/                          # Source code production
│   ├── MataKuliah.java          # ✅ Entity
│   ├── Mahasiswa.java           # ✅ Entity + Business Logic
│   ├── MahasiswaRepository.java # ✅ Data Access
│   ├── MataKuliahRepository.java# ✅ Data Access
│   ├── KRSService.java          # ✅ Business Service
│   └── KRSDemo.java             # ✅ Demo Application
│
├── test/                         # Test code
│   ├── MahasiswaTest.java       # ✅ Unit Tests (20+ tests)
│   ├── KRSFunctionalTest.java   # ✅ Functional Tests (15+ tests)
│   ├── MahasiswaLatihan.java    # 📝 Latihan Unit Testing
│   └── KRSServiceLatihan.java   # 📝 Latihan Functional Testing
│
├── README.md                     # 📖 Dokumentasi utama
├── TESTING-GUIDE.md             # 📖 Panduan testing lengkap
├── compile.sh                    # 🛠️ Compile script (Linux/Mac)
└── compile.bat                   # 🛠️ Compile script (Windows)
```

## 🎯 Konsep Utama

### Business Rules Sistem KRS

1. **Max SKS berdasarkan IPK**
   - IPK ≥ 3.0 → max 24 SKS
   - IPK < 3.0 → max 20 SKS

2. **Validasi**
   - Tidak boleh duplikat mata kuliah
   - Harus memenuhi prerequisite
   - Minimal 12 SKS untuk submit

3. **Prerequisite**
   - SD → ALGO
   - PBO → ALGO
   - BASIS → SD
   - RPL → PBO
   - SISOP → SD
   - JARKOM → SISOP
   - WEB → BASIS

## 🧪 Testing

### Unit Tests
```bash
# Test individual methods
# File: test/MahasiswaTest.java
# Total: 20+ test cases
```

**Contoh**:
- `testMaxSKS_IPKTinggi()` - Test IPK ≥ 3.0
- `testMaxSKS_IPKRendah()` - Test IPK < 3.0
- `testAmbilMatakuliah_Berhasil()` - Test ambil MK sukses
- `testAmbilMatakuliah_MelebihiBatas()` - Test validasi batas

### Functional Tests
```bash
# Test end-to-end flow
# File: test/KRSFunctionalTest.java
# Total: 15+ test cases
```

**Contoh**:
- `testProsesKRS_Success()` - Test proses KRS sukses
- `testProsesKRS_MelebihiBatasSKS()` - Test validasi batas
- `testProsesKRS_PrerequisiteMet()` - Test prerequisite
- `testSubmitKRS_Success()` - Test submit KRS

## 📝 Latihan

### Latihan 1: Unit Testing
File: `test/MahasiswaLatihan.java`
- 10+ skeleton test untuk dilengkapi
- Fokus: method individual
- Difficulty: ⭐⭐

### Latihan 2: Functional Testing
File: `test/KRSServiceLatihan.java`
- 10+ skeleton test untuk dilengkapi
- Fokus: end-to-end flow
- Difficulty: ⭐⭐⭐

## 🎓 Learning Path

### Beginner
1. ✅ Baca README.md
2. ✅ Run KRSDemo
3. ✅ Baca TESTING-GUIDE.md
4. ✅ Study MahasiswaTest.java
5. ✅ Lengkapi MahasiswaLatihan.java

### Intermediate
1. ✅ Study KRSFunctionalTest.java
2. ✅ Lengkapi KRSServiceLatihan.java
3. ✅ Tambah 5 test cases baru
4. ✅ Run coverage analysis

### Advanced
1. ✅ Implement TDD untuk feature baru
2. ✅ Tambah integration tests
3. ✅ Implement mock objects
4. ✅ Performance testing

## 🔧 Tools & Technologies

- **Language**: Java 11+
- **Testing Framework**: JUnit 5
- **Build Tool**: Manual (javac)
- **Coverage**: JaCoCo (optional)
- **IDE**: VS Code / IntelliJ IDEA

## 📚 Key Concepts

### AAA Pattern
```java
// Arrange: Setup
Mahasiswa mhs = new Mahasiswa("001", "Adi", 3.5);

// Act: Execute
boolean result = mhs.ambilMatakuliah(mk);

// Assert: Verify
assertTrue(result);
```

### Test Independence
- Setiap test berdiri sendiri
- Tidak bergantung test lain
- Gunakan @BeforeEach untuk setup

### Test Coverage
- Target: 80%+ line coverage
- Test positive & negative cases
- Test edge cases & boundaries

## 🚨 Common Issues

### Issue 1: Class not found
```
Error: Could not find or load main class KRSDemo
```
**Solution**: Pastikan Anda di direktori `src/`

### Issue 2: JUnit not found
```
Error: package org.junit does not exist
```
**Solution**: Untuk latihan test, perlu JUnit 5 di classpath

### Issue 3: Compilation error
```
Error: cannot find symbol
```
**Solution**: Compile semua file: `javac *.java`

## 💡 Tips

1. **Start Simple**: Mulai dari test paling sederhana
2. **One at a Time**: Jangan buat banyak test sekaligus
3. **Read Output**: Perhatikan output demo untuk understand flow
4. **Use Debugger**: Debug test yang fail
5. **Ask Questions**: Jangan ragu bertanya

## 📖 Next Steps

1. ✅ Complete all latihan
2. ✅ Add 10 new test cases
3. ✅ Implement new feature (TDD style)
4. ✅ Write integration tests
5. ✅ Study advanced JUnit features

## 🤝 Getting Help

- 📧 Email: arwan@ub.ac.id
- 📚 Read: TESTING-GUIDE.md
- 💬 Ask: Diskusi dengan teman
- 🔍 Search: StackOverflow + JUnit docs

## ✅ Checklist

- [ ] Clone/download project
- [ ] Compile berhasil
- [ ] Run demo berhasil
- [ ] Baca dokumentasi
- [ ] Study existing tests
- [ ] Complete MahasiswaLatihan.java
- [ ] Complete KRSServiceLatihan.java
- [ ] Add 5 new tests
- [ ] Achieve 80%+ coverage
- [ ] Understand all concepts

## 🎉 Success Criteria

Anda dianggap berhasil jika:
1. ✅ Semua test pass (green)
2. ✅ Coverage > 80%
3. ✅ Understand AAA pattern
4. ✅ Dapat explain test yang dibuat
5. ✅ Dapat implement TDD

---

**Happy Coding & Testing! 🚀**

*Remember: "Code without tests is broken by design!"*

**Dr. Achmad Arwan, S.Kom., M.Kom.**  
Fakultas Ilmu Komputer  
Universitas Brawijaya  
2025
