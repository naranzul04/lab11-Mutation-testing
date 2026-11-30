# Лаборатори №11: Mutation testing — PIT-ээр тестийн чанараа хэмжих

**Овог нэр:** А. Наранзул  
**Оюутны код:** B222270823  
**Хичээл:** F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест (2026)

## Орчны мэдээлэл

```
$ java -version
openjdk version "17.0.18" 2026-01-20
OpenJDK Runtime Environment (build 17.0.18+8-Ubuntu-124.04.1)

$ mvn -version
Apache Maven 3.8.7
Java version: 17.0.18
```

## Алхам 1: Эхний хэмжилт

### JaCoCo Coverage (эхлэл)
- **Line Coverage:** 100% (25/25)
- **Branch Coverage:** 38/41 (92%)

### PIT Mutation Coverage (эхлэл) — `results/pit-start.txt`
```
>> Line Coverage (for mutated classes only): 25/25 (100%)
>> Generated 63 mutations Killed 17 (27%)
>> Mutations with no coverage 0. Test strength 27%
```

**Ажиглалт:** Line Coverage 100% байхад Mutation Coverage ердөө 27% байна. Тестүүд бүх мөрийг ажиллуулж байгаа ч assertion-ууд нь маш сул (assertNotNull, assertTrue(0 ≤ x ≤ 100)) тул олон мутант амьд үлджээ. **Хамралт ба тестийн чанар бол хоёр өөр зүйл.**

---

## Хэсэг A: Амьд мутантуудыг ангилах

| Мөр (ойролцоо) | Мутаци (PIT-ийн тайлбар) | Ангилал | Үндэслэл / Арга хэмжээ |
|---------------|---------------------------|---------|------------------------|
| letterGrade ≥90/80/70/60 | changed conditional boundary (≥ → >) | Тест дутуу | Зааг утга (90 vs 89.99) шалгах тест байхгүй тул жинхэнэ зан төлөв өөрчлөгдөнө. Зааг тест нэмнэ. |
| letterGrade return | replaced return value with "" / null | Тест дутуу | assertNotNull л байсан тул буруу утга буцаасан ч тест унаагүй. Яг "A","B"... assertEquals хийнэ. |
| gpa switch / return | replaced double return / math mutator | Тест дутуу | assertTrue(0≤gpa≤4) сул. Exact 4.0, 3.0, 3.5... шаардлагатай. |
| scholarship 3.8/3.4/3.0 | changed conditional boundary | Тест дутуу | 3.8 vs 3.799, credits 15 vs 14 гэх зааг дутуу. |
| scholarship return | replaced int return with 0 / 1 | Тест дутуу | assertTrue(0≤s≤100) нь 100, 70, 50, 0-ийг ялгадаггүй. |
| hasViolation | removed conditional / return true | Тест дутуу | зөрчилтэй үед 0 буцаахыг яг шалгаагүй. |

**Анхаар:** Ихэнх "survived" мутант equivalent биш — зүгээр л assertion сул байснаас болсон.

---

## Хэсэг B: Тестүүдээ хүчтэй болгох

### B1 — Assertion-уудыг яг утгаар солих
- assertNotNull → assertEquals("A", ...)
- assertTrue(0 ≤ gpa ≤ 4) → assertEquals(4.0, ..., 0.001)
- assertTrue(0 ≤ amount ≤ 100) → assertEquals(100 / 70 / 50 / 0, ...)

### B2 — Зааг утгын тестүүд нэмэх
- letterGrade: 90 / 89.99, 80 / 79.99, 70 / 69.99, 60 / 59.99, 0, 100
- scholarship: gpa 3.8 / 3.799, 3.4 / 3.399, 3.0 / 2.999; credits 15 / 14, 12 / 11; hasViolation=true
- gpa: switch-ийн бүх үсгэн дүн (A/B/C/D/F)

### Хэмжилтийн явц

| Үе шат | Generated | Killed | Mutation Coverage | Test Strength | Файл |
|--------|-----------|--------|-------------------|---------------|------|
| Эхлэл (сул тест) | 63 | 17 | **27%** | 27% | results/pit-start.txt |
| B1+B2 (хүчтэй + зааг) | 63 | 63 | **100%** | 100% | results/pit-B2.txt |

Зорилт ≥ 85% **хэтэрсэн** (100%).

---

## Хэсэг C: Гараар нэг мутант

### C1. Manual mutant
`scholarship()`-ийн `gpa >= 3.8` нөхцөлийг `gpa > 3.8` болгож гараар өөрчилсөн.

```
$ mvn test 2>&1 | tee results/mvn-test-manual-mutant.txt
...
ScholarshipCalculatorTest.scholarship_highTier:87 expected: <100> but was: <70>
Tests run: 15, Failures: 1
```

**Унасан тест:** `scholarship_highTier` (3.8, 15, false → 100 байх ёстой байсан ч 70 болсон).  
B2-ийн зааг тест зөв ажиллаж, мутантыг алав. Дараа нь `git restore src/main` хийж буцаасан.

### C2. Өөрийн equivalent мутант
Жишээ: `letterGrade`-ийн `if (score >= 90)` гэснийг `if (score > 89.999999)` болгох.  
Ийм өөрчлөлт ажиглагдах зан төлөвийг өөрчилдөггүй тул ямар ч тест унадаггүй — equivalent mutant.

---

## Дүгнэлт

1. **Хамралт (Line/Branch Coverage)** нь зөвхөн "код ажилласан эсэх"-ийг хэмждэг. Assertion сул байвал 100% coverage-тай ч буруу үр дүнг илрүүлж чадахгүй.
2. **Mutation score** нь тестийн чанарыг илүү бодитоор хэмждэг: код дээр жижиг алдаа (мутант) оруулахад тестүүд түүнийг барьж чадаж байна уу гэдгийг шалгадаг.
3. Сул assertion (assertNotNull, assertTrue(range)) хэрхэн олон мутант амьд үлдээдгийг нүдээр харлаа.
4. Зааг утгын тест + яг утгын assertEquals хоёр нь mutation score-ийг 27% → 100% болгоход шийдвэрлэх үүрэгтэй байсан.
5. AI-гаар тест бичүүлбэл ихэвчлэн сул шалгалт гаргадаг тул mutation testing-ээр заавал шалгах хэрэгтэй.
6. Equivalent mutant-ийг ангилахдаа болгоомжтой байх: ихэнх survived мутант нь үнэндээ тест дутуу байдаг.
7. PIT + JaCoCo хослол нь "coverage өндөр харагдаад чанар муу" байдлыг илрүүлэх маш хүчтэй хэрэгсэл юм.

---

## Git commits
1. Starter — анхны төсөл (сул тестүүдтэй)
2. Эхний хэмжилт (JaCoCo + PIT 27%)
3. A — амьд мутантуудыг ангилсан
4. B1+B2 — тестүүдийг хүчтэй болгосон (100% mutation)
5. C — гар мутацийн үр дүн + дүгнэлт

`src/main` өөрчлөгдөөгүй.
