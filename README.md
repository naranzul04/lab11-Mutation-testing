# Лаборатори №11: Mutation testing — PIT-ээр тестийн чанараа хэмжих

**Овог нэр:** А. Наранзул  
**Оюутны код:** B222270823  
**Хичээл:** F.CSA313 — Программ хангамжийн чанарын баталгаа ба туршилт (2026)

## Орчны мэдээлэл

```text
$ java -version
openjdk version "17.0.16" 2025-07-15
OpenJDK Runtime Environment Temurin-17.0.16+8 (build 17.0.16+8)
OpenJDK 64-Bit Server VM Temurin-17.0.16+8 (build 17.0.16+8, mixed mode, sharing)

$ mvn -version
Apache Maven 3.9.16 (2bdd9fddda4b155ebf8000e807eb73fd829a51d5)
Java version: 17.0.16, vendor: Eclipse Adoptium
OS name: "windows 11", version: "10.0", arch: "amd64"
```

JaCoCo agent кирилл зам дээр `jacoco.exec` нээж чадаагүй тул хэмжилтүүдийг `subst L:`-ээр заасан ASCII зам дээр ажиллуулсан. `results/` доторх лог энэ ажлын гаралт.

## Алхам 1: Эхний хэмжилт

Сул тестийн багц (6 тест: `assertNotNull`, `assertTrue` мужийн шалгалт) дээр:

- **Line Coverage:** 100% (25/25)
- **Branch Coverage:** 38/41 (92%). Гурван алдагдсан салбар бүгд `scholarship`-д (`gpa < 0` болон `credits >= 15`, `credits >= 12`-ын нэг тал).

![JaCoCo эхлэл: Line 25/25, Branch 38/41](results/jacoco-start.png)

`results/jacoco-start.csv`: `LINE_MISSED=0`, `LINE_COVERED=25`, `BRANCH_MISSED=3`, `BRANCH_COVERED=38`.

### PIT (эхлэл) — `results/pit-start.txt`

```text
>> Line Coverage (for mutated classes only): 25/25 (100%)
>> Generated 63 mutations Killed 17 (27%)
>> Mutations with no coverage 0. Test strength 27%
```

![PIT эхлэл: 17/63](results/pit-start.png)

**Ажиглалт:** Мөр бүр ажилласан (Line 100%) атлаа 63 мутантаас 46 нь амьд үлдсэн. Тестүүд кодыг дайрч байгаа боловч буцаасан утгыг яг шалгахгүй, зааг дээр зогсохгүй. Хамралт өндөр байх нь assertion хүчтэй гэсэн үг биш.

## Хэсэг A: Амьд 46 мутантын ангилал

Эх сурвалж: starter PIT тайлан. 46 мутант бүгд **тест дутуу**. Equivalent мутант энэ жагсаалтад байхгүй: доорх өөрчлөлт бүр ядаж нэг оролт дээр өөр гаралт өгнө.

| Мөр | Тоо | Мутаци (PIT-ийн тайлбар) | Ангилал | Арга хэмжээ |
|-----|-----|--------------------------|---------|-------------|
| 20 | 2 | `changed conditional boundary` (`score < 0` → `<=`, `score > 100` → `>=`) | Тест дутуу | `letterGrade(0)`, `letterGrade(100)` |
| 23 | 1 | `changed conditional boundary` (`score >= 90` → `>`) | Тест дутуу | `letterGrade(90)` яг `"A"` |
| 23 | 2 | `removed conditional` (comparison → true / false) | Тест дутуу | `"A"` ба бусад үсгийг ялгах |
| 23 | 1 | `replaced return value with ""` | Тест дутуу | `assertEquals("A", ...)` |
| 24 | 1 | `changed conditional boundary` (`>= 80` → `>`) | Тест дутуу | `letterGrade(80)` яг `"B"` |
| 24 | 2 | `removed conditional` (true / false) | Тест дутуу | `"B"`-г яг шалгах |
| 24 | 1 | `replaced return value with ""` | Тест дутуу | `assertEquals("B", ...)` |
| 25 | 1 | `changed conditional boundary` (`>= 70` → `>`) | Тест дутуу | `letterGrade(70)` яг `"C"` |
| 25 | 2 | `removed conditional` (true / false) | Тест дутуу | `"C"`-г яг шалгах |
| 25 | 1 | `replaced return value with ""` | Тест дутуу | `assertEquals("C", ...)` |
| 26 | 1 | `changed conditional boundary` (`>= 60` → `>`) | Тест дутуу | `letterGrade(60)` яг `"D"` |
| 26 | 2 | `removed conditional` (true / false) | Тест дутуу | `"D"` ба `"F"`-г ялгах |
| 26 | 1 | `replaced return value with ""` | Тест дутуу | `assertEquals("D", ...)` |
| 27 | 1 | `replaced return value with ""` (`return "F"`) | Тест дутуу | `assertEquals("F", ...)` |
| 36 | 1 | `Changed switch default to be first case` | Тест дутуу | F дүнгийн GPA яг `0.0` |
| 38 | 1 | `Replaced double addition with subtraction` (`total += 3`) | Тест дутуу | B-ийн GPA яг `3.0`. Муж `[0,4]` дотор үлдсэн тул сул тест алдсан |
| 40 | 1 | `Replaced double addition with subtraction` (`total += 1`) | Тест дутуу | D-ийн GPA яг `1.0` |
| 44 | 1 | `replaced double return with 0.0d` | Тест дутуу | `assertEquals`, муж биш |
| 48 | 2 | `changed conditional boundary` (`gpa < 0` → `<=`, `credits < 0` → `<=`) | Тест дутуу | `gpa = 0`, `credits = 0` хүчинтэй оролт |
| 48 | 1 | `removed conditional` (comparison → true) | Тест дутуу | Хүчинтэй оролт exception үүсгэх ёсгүй |
| 51 | 2 | `removed conditional` (`hasViolation` equality → true / false) | Тест дутуу | Зөрчилтэй үед яг `0`, зөрчилгүй үед `0` биш |
| 52 | 2 | `changed conditional boundary` (`gpa >= 3.8` → `>`, `credits >= 15` → `>`) | Тест дутуу | `(3.8, 15)` → `100` |
| 52 | 4 | `removed conditional` (`&&`-ийн хэсгүүдийг true/false болгох) | Тест дутуу | Дээд түвшний хос зааг: өндөр голч + бага кредит |
| 52 | 1 | `replaced int return with 0` (`return 100`) | Тест дутуу | `assertEquals(100, ...)` |
| 53 | 2 | `changed conditional boundary` (`gpa >= 3.4` → `>`, `credits >= 12` → `>`) | Тест дутуу | `(3.4, 12)` → `70` |
| 53 | 4 | `removed conditional` (true / false) | Тест дутуу | Дунд түвшний хос зааг |
| 53 | 1 | `replaced int return with 0` (`return 70`) | Тест дутуу | `assertEquals(70, ...)` |
| 54 | 1 | `changed conditional boundary` (`gpa >= 3.0` → `>`) | Тест дутуу | `gpa = 3.0` → `50` |
| 54 | 2 | `removed conditional` (true / false) | Тест дутуу | `3.0` ба `2.99`-ийг ялгах |
| 54 | 1 | `replaced int return with 0` (`return 50`) | Тест дутуу | `assertEquals(50, ...)` |

Нийлбэр: 19 (`letterGrade`) + 4 (`gpa`) + 23 (`scholarship`) = **46**.

**Үндэслэл, ангиллаар:**

- `changed conditional boundary`: тэнцүү зааг дээр л өөр үр дүн гарна (`90` нь `"A"` биш `"B"`, `3.8/15` нь `100` биш `70`). Заагийг шалгаагүй тул тест дутуу.
- `replaced return value` (`""` эсвэл `0`): `assertNotNull` болон `0 ≤ x ≤ 100` энэ буруу утгыг хүлээн авна. Жинхэнэ гаралт өөрчлөгдсөн тул тест дутуу.
- `removed conditional`: салбар алгасахад дүрэм өөрчлөгдөнө (зөрчилтэй оюутан `100` авах, хүчинтэй оноо exception өгөх). Мужийн шалгалт үүнийг бариагүй.
- `Replaced double addition with subtraction`: B ба D дээр үр дүн `[0, 4]` дотор үлдсэн (`4 + (-3) = 1`). A ба C-ийн ижил мутант мужаас гарсан тул starter дээр аль хэдийн алагдсан.
- `Changed switch default to be first case`: F оноо A-ийн 4 оноо авна, гэхдээ `4.0` хэвээр муж дотор тул `assertTrue` унаагүй.

## Хэсэг B: Тестээ хүчтэй болгох

### B1 — яг утга

Starter-ийн зургаан тест дээрх `assertNotNull` / `assertTrue(муж)`-ийг `assertEquals` болгосон. Шинэ зааг нэмээгүй: `95→"A"`, `85→"B"`, GPA `3.5/1.5/0.0`, тэтгэлэг `100/70/50/0`.

### B2 — зааг

`letterGrade`: `90/89.99`, `80/79.99`, `70/69.99`, `60/59.99`, `0`, `100`.  
`scholarship`: `3.8/3.799`, `3.4/3.399`, `3.0/2.999`; кредит `15/14`, `12/11`; `gpa` `0` ба `4`, `credits` `0`; зөрчилтэй үед яг `0`.  
`gpa`: A, B, C, D, F тус бүрийн яг оноо.

### Гурван хэмжилт

| Үе | Generated | Killed | Mutation coverage | Test strength | Файл |
|----|-----------|--------|-------------------|---------------|------|
| Эхлэл | 63 | 17 | **27%** | 27% | `results/pit-start.txt` |
| B1 | 63 | 45 | **71%** | 71% | `results/pit-B1.txt` |
| B2 | 63 | 63 | **100%** | 100% | `results/pit-B2.txt` |

B1 дээр үлдсэн 18 мутант: conditional boundary 13 (`14`-ийн `1` нь `gpa > 4` зааг, `scholarship(4.0, …)` дээр аль хэдийн алагдсан) ба `removed conditional` (order-if) 5. Сүүлийн 5 нь `&&`-ийн нэг хэсгийг устгахад starter-ийн дотоод цэгүүд (`3.9/16`, `3.5/13`) ижил үр дүн өгсөөр байснаас үлдсэн. B2-ын хос зааг тэдгээрийг алав.

![PIT эцсийн: 63/63](results/pit-B2.png)

Зорилт ≥ 85%. Эцсийн үр дүн 100%, үлдсэн амьд мутант байхгүй тул test strength 100%.

## Хэсэг C: Гараар нэг мутант

### C1. `gpa >= 3.8`-ийг `gpa > 3.8` болгосон

```text
ScholarshipCalculatorTest.scholarship_highTier:87 expected: <100> but was: <70>
Tests run: 15, Failures: 1
```

Унасан тест: `scholarship_highTier`. Оролт `(3.8, 15, false)` дээд түвшний `100`-аас мултарч, `3.8 >= 3.4 && 15 >= 12` тул `70` болсон. Бүтэн лог: `results/mvn-test-manual-mutant.txt`. Дараа нь `git restore src/main` хийж эх кодыг Starter-той адилхан болгосон. Энэ мутацийг commit хийгээгүй.

### C2. Өөрийн equivalent мутант

`scholarship`-ийн `credits < 0` шалгалтыг `credits <= -1` болгоход ямар ч тест унахгүй. `credits` нь `int` тул `0`-оос бага бүхэл тоо бүр `−1`-тэй тэнцүү юмуу түүнээс бага, эсрэгээрээ мөн адил. Хоёр нөхцөл ижил олонлогийг таслана, буцаах утга болон exception өөрчлөгдөхгүй. Ийм өөрчлөлт идэвхгүй (ажиглагдах зан төлөргүй) тул assertion нэмээд ч алагдахгүй.

## Дүгнэлт

JaCoCo-ийн line coverage код ажилласан эсэхийг л хэмжинэ. Энэ багц 25/25 мөр, 38/41 салбар хамраад байхад PIT 63 мутантаас 17-ийг л алсан. `assertNotNull` болон `0`-оос `100` хүртэлх муж буруу үсэг, буруу хувь, `0.0` болсон GPA-г нэвтрүүлсэн. Mutation score жижиг алдааг тест барьж чадаж байгаа эсэхээр чанарыг хэмждэг тул хамралтаас өөр мэдээлэл өгдөг.

B1-ийн яг утгын `assertEquals` score-ийг 27%-иас 71% болгож, буцаалт, арифметик, switch-ийн мутантуудыг алсан. Үлдсэн хэсэг нь зааг болон `&&`-ийн нэг гишүүн байсан. B2 тэдгээрийг нэмж 100% хүргэсэн. Coverage-ийг эхлээд 100% болгоод зогсвол эдгээр 46 мутант харагдахгүй өнгөрнө.

AI-гаар тест бичүүлбэл мөр бүрийг дуудах багц амархан гардаг бөгөөд assertion нь "ямар нэг утга", "хязгаар дотор" хэлбэртэй сул үлддэг. Ийм багц JaCoCo дээр төгс харагдаад PIT дээр олон мутант амьд үлдээнэ. Тиймээс үүсгэсэн тестийг mutation score-оор дахин шалгаж, амьд мутант бүрийг зааг эсвэл яг утгын тестээр алах хэрэгтэй. Амьд мутантыг шууд equivalent гэж хаях боломжгүй: энэ төслийн 46-ийн аль нь ч equivalent байгаагүй.
