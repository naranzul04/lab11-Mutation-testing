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
