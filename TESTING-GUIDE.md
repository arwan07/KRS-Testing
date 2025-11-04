# Panduan Testing untuk Sistem KRS

## 📚 Pengenalan

Dokumen ini berisi panduan lengkap untuk melakukan testing pada sistem KRS, mencakup unit testing dan functional testing menggunakan JUnit 5.

## 🎯 Tujuan Testing

1. **Verifikasi Fungsionalitas**: Memastikan setiap method bekerja sesuai spesifikasi
2. **Validasi Business Rules**: Memastikan aturan bisnis diterapkan dengan benar
3. **Deteksi Bug**: Menemukan error sebelum production
4. **Dokumentasi**: Test code sebagai dokumentasi behavior
5. **Regression Prevention**: Mencegah bug muncul kembali

## 🔍 Jenis-Jenis Testing

### 1. Unit Testing

**Definisi**: Testing pada level method/function individual.

**Karakteristik**:
- Scope kecil (satu method)
- Isolated (tidak bergantung method lain)
- Cepat (milliseconds)
- White box testing

**Contoh**:
```java
@Test
void testGetMaxSKS_IPKTinggi() {
    Mahasiswa mhs = new Mahasiswa("001", "Adi", 3.5);
    assertEquals(24, mhs.getMaxSKS());
}
```

**Kapan Digunakan**:
- ✅ Test logic di dalam satu method
- ✅ Test kalkulasi/computation
- ✅ Test validasi input
- ✅ Test edge cases

### 2. Functional Testing

**Definisi**: Testing pada level feature/functionality lengkap.

**Karakteristik**:
- Scope besar (end-to-end flow)
- Integrated (melibatkan multiple class)
- Lebih lambat (seconds)
- Black box testing

**Contoh**:
```java
@Test
void testProsesKRS_Success() {
    boolean result = service.prosesKRS("001", "RPL");
    assertTrue(result);
    
    Mahasiswa mhs = mahasiswaRepo.findByNim("001");
    assertEquals(3, mhs.getTotalSKS());
}
```

**Kapan Digunakan**:
- ✅ Test user flow lengkap
- ✅ Test integrasi antar komponen
- ✅ Test business process
- ✅ Test requirement compliance

## 📋 JUnit 5 - Annotations

### Lifecycle Annotations

```java
@BeforeAll
static void initAll() {
    // Dijalankan SEKALI sebelum semua test
    // Method harus static
}

@BeforeEach
void setUp() {
    // Dijalankan SEBELUM SETIAP test method
    // Untuk setup/inisialisasi
}

@Test
void testMethod() {
    // Test method
}

@AfterEach
void tearDown() {
    // Dijalankan SETELAH SETIAP test method
    // Untuk cleanup
}

@AfterAll
static void tearDownAll() {
    // Dijalankan SEKALI setelah semua test
    // Method harus static
}
```

### Other Annotations

```java
@DisplayName("Nama test yang readable")
@Disabled("Alasan di-disable")
@Timeout(value = 1, unit = TimeUnit.SECONDS)
@RepeatedTest(10)
```

## ✅ Assertions

### Basic Assertions

```java
// Equality
assertEquals(expected, actual);
assertEquals(expected, actual, "Error message");

// Boolean
assertTrue(condition);
assertFalse(condition);

// Null
assertNull(object);
assertNotNull(object);

// Same/NotSame (identity)
assertSame(expected, actual);
assertNotSame(expected, actual);

// Arrays
assertArrayEquals(expectedArray, actualArray);
```

### Advanced Assertions

```java
// Exception
assertThrows(Exception.class, () -> {
    // code that should throw
});

// Timeout
assertTimeout(Duration.ofSeconds(1), () -> {
    // code that should complete in 1 sec
});

// Multiple assertions
assertAll(
    () -> assertEquals(24, mhs.getMaxSKS()),
    () -> assertEquals(0, mhs.getTotalSKS()),
    () -> assertNotNull(mhs.getNama())
);
```

## 🎨 AAA Pattern

Setiap test harus mengikuti pattern **Arrange-Act-Assert**:

### 1. Arrange (Setup)
```java
// Arrange: Siapkan data dan kondisi awal
Mahasiswa mhs = new Mahasiswa("001", "Adi", 3.5);
MataKuliah mk = new MataKuliah("RPL", "Rekayasa PL", 3);
```

### 2. Act (Execute)
```java
// Act: Eksekusi method yang ditest
boolean result = mhs.ambilMatakuliah(mk);
```

### 3. Assert (Verify)
```java
// Assert: Verifikasi hasil
assertTrue(result);
assertEquals(3, mhs.getTotalSKS());
```

### Complete Example
```java
@Test
void testAmbilMatakuliah_Berhasil() {
    // Arrange
    Mahasiswa mhs = new Mahasiswa("001", "Adi", 3.5);
    MataKuliah mk = new MataKuliah("RPL", "RPL", 3);
    
    // Act
    boolean result = mhs.ambilMatakuliah(mk);
    
    // Assert
    assertTrue(result, "Ambil MK harus berhasil");
    assertEquals(3, mhs.getTotalSKS(), "Total SKS harus 3");
    assertEquals(1, mhs.getJumlahMatakuliah());
}
```

## 🧪 Test Case Design

### 1. Equivalence Partitioning

Bagi input menjadi partisi yang equivalen:

**Contoh: IPK**
- Partition 1: IPK < 3.0 → max 20 SKS
- Partition 2: IPK ≥ 3.0 → max 24 SKS

```java
@Test void testIPK_Rendah() { /* IPK = 2.5 */ }
@Test void testIPK_Tinggi() { /* IPK = 3.5 */ }
```

### 2. Boundary Value Analysis

Test nilai di boundary:

**Contoh: IPK boundary**
- 2.99 (just below boundary)
- 3.00 (at boundary)
- 3.01 (just above boundary)

```java
@Test void testIPK_299() { /* IPK = 2.99 → max 20 */ }
@Test void testIPK_300() { /* IPK = 3.00 → max 24 */ }
@Test void testIPK_301() { /* IPK = 3.01 → max 24 */ }
```

### 3. Error Guessing

Test skenario error yang mungkin:
- Input null
- Input negative
- Input empty
- Division by zero
- Array out of bounds

```java
@Test void testAmbilMK_Null() { /* mk = null */ }
@Test void testAmbilMK_DuplikatMK() { /* duplikat */ }
```

### 4. State Transition Testing

Test transisi antar state:

**Example: KRS State**
- Empty → HasSomeMK
- HasSomeMK → Full
- Full → Cannot Add More

```java
@Test
void testStateTransition() {
    // State: Empty
    assertEquals(0, mhs.getTotalSKS());
    
    // Transition: Empty → HasSomeMK
    mhs.ambilMatakuliah(mk1);
    assertEquals(3, mhs.getTotalSKS());
    
    // Transition: HasSomeMK → Full
    // ... tambah sampai full
}
```

## 📊 Test Coverage

### Jenis Coverage

1. **Line Coverage**: % baris code yang dijalankan
2. **Branch Coverage**: % branch (if/else) yang ditest
3. **Method Coverage**: % method yang ditest
4. **Class Coverage**: % class yang punya test

### Target Coverage

- ✅ Minimal: 80% line coverage
- ✅ Good: 90% line coverage
- ✅ Excellent: 95%+ line coverage

### Tools

```bash
# JaCoCo (Java Code Coverage)
mvn clean test jacoco:report

# Report location:
target/site/jacoco/index.html
```

## 🎯 Best Practices

### 1. Test Naming

**❌ Bad**:
```java
@Test void test1() { }
@Test void testMethod() { }
```

**✅ Good**:
```java
@Test void testGetMaxSKS_IPKTinggi() { }
@Test void testAmbilMatakuliah_Berhasil() { }
@Test void testAmbilMatakuliah_MelebihiBatas() { }
```

**Pattern**: `test<MethodName>_<Scenario>_<ExpectedResult>`

### 2. One Assertion Per Test (Recommended)

**❌ Bad**:
```java
@Test
void testMultipleThings() {
    assertEquals(24, mhs.getMaxSKS());
    assertEquals(0, mhs.getTotalSKS());
    assertTrue(mhs.ambilMatakuliah(mk));
    // Too many concerns!
}
```

**✅ Good**:
```java
@Test void testGetMaxSKS() {
    assertEquals(24, mhs.getMaxSKS());
}

@Test void testGetTotalSKS_Initial() {
    assertEquals(0, mhs.getTotalSKS());
}

@Test void testAmbilMatakuliah_Success() {
    assertTrue(mhs.ambilMatakuliah(mk));
}
```

### 3. Test Independence

**❌ Bad**:
```java
private Mahasiswa mhs = new Mahasiswa("001", "Adi", 3.5);

@Test void test1() {
    mhs.ambilMatakuliah(mk1); // mengubah state
}

@Test void test2() {
    // Bergantung pada test1!
    assertEquals(3, mhs.getTotalSKS());
}
```

**✅ Good**:
```java
@BeforeEach
void setUp() {
    mhs = new Mahasiswa("001", "Adi", 3.5);
}

@Test void test1() {
    mhs.ambilMatakuliah(mk1);
    assertEquals(3, mhs.getTotalSKS());
}

@Test void test2() {
    // Independent!
    assertEquals(0, mhs.getTotalSKS());
}
```

### 4. Descriptive Messages

**❌ Bad**:
```java
assertEquals(24, mhs.getMaxSKS());
```

**✅ Good**:
```java
assertEquals(24, mhs.getMaxSKS(), 
    "IPK >= 3.0 harus dapat max 24 SKS");
```

### 5. Test Data

**❌ Bad**: Magic numbers
```java
Mahasiswa mhs = new Mahasiswa("001", "Adi", 3.5);
```

**✅ Better**: Named constants
```java
private static final String TEST_NIM = "195150200111001";
private static final String TEST_NAMA = "Adi Pratama";
private static final double HIGH_IPK = 3.5;

Mahasiswa mhs = new Mahasiswa(TEST_NIM, TEST_NAMA, HIGH_IPK);
```

## 🚨 Common Mistakes

### 1. Testing Implementation Details

**❌ Bad**:
```java
@Test
void testInternalMethod() {
    // Testing private method
    // atau internal implementation
}
```

**✅ Good**:
```java
@Test
void testPublicBehavior() {
    // Test public API behavior
    // bukan implementation
}
```

### 2. Not Testing Edge Cases

**❌ Bad**: Hanya test happy path
```java
@Test void testAmbilMK() {
    assertTrue(mhs.ambilMatakuliah(mk));
}
```

**✅ Good**: Test edge cases
```java
@Test void testAmbilMK_Success() { }
@Test void testAmbilMK_MelebihiBatas() { }
@Test void testAmbilMK_Duplikat() { }
@Test void testAmbilMK_Null() { }
```

### 3. Flaky Tests

**❌ Bad**: Test yang kadang pass, kadang fail
```java
@Test
void testTimeSensitive() {
    long start = System.currentTimeMillis();
    doSomething();
    long end = System.currentTimeMillis();
    assertTrue(end - start < 100); // Flaky!
}
```

**✅ Good**: Deterministic tests
```java
@Test
void testBusinessLogic() {
    // Test logic, bukan timing
    assertEquals(expected, actual);
}
```

## 📝 Checklist Testing

Sebelum submit test code, pastikan:

- [ ] ✅ Test name descriptive
- [ ] ✅ Menggunakan AAA pattern
- [ ] ✅ Test independent (tidak bergantung test lain)
- [ ] ✅ Error message informatif
- [ ] ✅ Test positive dan negative cases
- [ ] ✅ Test edge cases
- [ ] ✅ Test boundary values
- [ ] ✅ Code coverage > 80%
- [ ] ✅ No hardcoded values (gunakan constants)
- [ ] ✅ Cleanup di @AfterEach jika perlu

## 🎓 Latihan

### Latihan 1: Write Unit Tests
Buka file `test/MahasiswaLatihan.java` dan lengkapi semua test method.

### Latihan 2: Write Functional Tests
Buka file `test/KRSServiceLatihan.java` dan lengkapi semua test method.

### Latihan 3: Increase Coverage
Jalankan coverage report dan tambahkan test untuk mencapai 90%+ coverage.

### Latihan 4: Edge Cases
Identifikasi 5 edge cases baru dan buat test untuk masing-masing.

## 📚 Resources

### Books
- "Test Driven Development: By Example" - Kent Beck
- "Growing Object-Oriented Software, Guided by Tests" - Steve Freeman
- "xUnit Test Patterns" - Gerard Meszaros

### Online
- JUnit 5 User Guide: https://junit.org/junit5/docs/current/user-guide/
- Test Pyramid: https://martinfowler.com/articles/practical-test-pyramid.html
- TDD: https://www.testdrivendevelopment.com/

### Videos
- JUnit 5 Tutorial (YouTube)
- Test-Driven Development (Pluralsight)
- Clean Code Testing (Uncle Bob)

## 🤝 Tips untuk Pemula

1. **Mulai dari yang sederhana**: Test method yang paling simple dulu
2. **Satu test pada satu waktu**: Jangan buat banyak test sekaligus
3. **Red-Green-Refactor**: Write failing test → Make it pass → Refactor
4. **Test first (TDD)**: Coba tulis test sebelum implementasi
5. **Keep it simple**: Test yang simple lebih baik dari yang kompleks
6. **Read existing tests**: Belajar dari test yang sudah ada
7. **Ask for review**: Minta feedback dari teman/dosen

## 🎯 Kesimpulan

Testing adalah **investasi**, bukan **cost**. Dengan testing yang baik:
- ✅ Code lebih reliable
- ✅ Refactoring lebih aman
- ✅ Documentation built-in
- ✅ Confidence tinggi saat deploy
- ✅ Maintenance lebih mudah

**"Code without tests is broken by design."**

---

**Happy Testing! 🧪**

*Dr. Achmad Arwan, S.Kom., M.Kom.*  
*Universitas Brawijaya 2025*
