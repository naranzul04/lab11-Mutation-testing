# Лаборатори №11: Mutation testing — PIT-ээр тестийн чанараа хэмжих

**Овог нэр:** [Энд овог нэрээ бичнэ үү]  
**Оюутны код:** [B20xxxxxx]  
**Хичээл:** F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест (2026)

## Эхний хэмжилт

### JaCoCo
- Line Coverage: 100% (25/25)
- Branch Coverage: 38/41

### PIT (эхлэл) — results/pit-start.txt
```
>> Generated 63 mutations Killed 17 (27%)
>> Test strength 27%
```

**Ажиглалт:** Line 100% байхад Mutation Coverage 27% л байна. Assertion-ууд сул (assertNotNull, assertTrue range) тул олон мутант амьд үлджээ. Хамралт ≠ тестийн чанар.

## Хэсэг A: Амьд мутантуудыг ангилах

| Мөр (ойролцоо) | Мутаци (PIT-ийн тайлбар) | Ангилал | Үндэслэл / Арга хэмжээ |
|---------------|---------------------------|---------|------------------------|
| letterGrade ≥90/80/70/60 | changed conditional boundary (≥ → >) | Тест дутуу | Зааг утга (90 vs 89.99) шалгах тест байхгүй. Зааг тест нэмнэ. |
| letterGrade return | replaced return value with "" / null | Тест дутуу | assertNotNull л байсан. Яг "A","B"... assertEquals хийнэ. |
| gpa switch / return | replaced double return / math mutator | Тест дутуу | assertTrue(0≤gpa≤4) сул. Exact 4.0, 3.0... шаардлагатай. |
| scholarship 3.8/3.4/3.0 | changed conditional boundary | Тест дутуу | 3.8 vs 3.799, credits 15 vs 14 гэх зааг дутуу. |
| scholarship return | replaced int return with 0 / 1 | Тест дутуу | assertTrue(0≤s≤100) нь 100, 70, 50, 0-ийг ялгадаггүй. |
| hasViolation | removed conditional / return true | Тест дутуу | зөрчилтэй үед 0 буцаахыг яг шалгаагүй. |

Ихэнх survived мутант equivalent биш — зүгээр л assertion сул байснаас болсон.
