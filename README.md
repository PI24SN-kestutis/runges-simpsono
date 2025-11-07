# 📘 Skaitinių metodų III namų darbas – Integralų skaičiavimo metodai

Darbas parengtas pagal doc. dr. **Rimos Kriauzienės** dėstomą modulį  
**„Skaitiniai metodai“ (III ND – Integralų skaičiavimo metodai).**

---

## 🎯 Tikslas

Apskaičiuoti integralą **apytiksliai**, taikant **Trapecijų** ir **Simpsono** metodus,  
ir įvertinti rezultatų tikslumą pagal **Runge taisyklę**.

Skaičiuojama funkcijai:

> f(x) = ln(x) / (eˣ · sin(x)), kai x ∈ [0.5 ; 1.0]

---

## 🧩 1. Programa `IntegralRungeFull.java`

### Ką ji daro
- Apskaičiuoja integralą dviem metodais:
    - **Trapecijų metodas** (paprastesnis, mažesnis tikslumas)
    - **Simpsono metodas** (tikslesnis)
- Skaičiuoja su **N = 8** ir **N = 16** dalinimais.
- Palygina gautus rezultatus ir įvertina **paklaidą (klaidą)** pagal Runge formulę.

### Naudojamos formulės (žodžiais)
- Trapecijų metodas:  
  Integralas = žingsnis × [½·f(pradžia) + visų vidinių reikšmių suma + ½·f(pabaiga)]
- Simpsono metodas:  
  Integralas = žingsnis/3 × [f(pradžia) + 4×(nelyginių taškų suma) + 2×(lyginių taškų suma) + f(pabaiga)]
- Runge taisyklė:  
  paklaida = |rezultatas(N=16) − rezultatas(N=8)| padalinta iš (2ⁿ − 1),  
  kur n = 2 trapecijoms, n = 4 Simpsonui.

---

### Pavyzdiniai rezultatai

| Metodas | N=8 | N=16 | Apskaičiuota paklaida |
|:--|--:|--:|--:|
| Trapecijų | −0.09055 | −0.13587 | 0.0151 |
| Simpsono | −0.15200 | −0.13717 | 0.0010 |

**Išvada:**
- Simpsono metodas pateikia žymiai tikslesnį rezultatą.
- Galutinis integralas ≈ **−0.137 ± 0.001**

## 🧩 2. Programa `IntegralTables.java`

### Ką ji daro
Sugeneruoja lenteles su visais tarpinių taškų duomenimis:

x reikšmės, ln(x), eˣ, sin(x), f(x) = ln(x)/(eˣ·sin(x))

Lentelės pateikiamos grafinėje formoje – dvi kortelės:

N = 8 (9 reikšmės), N = 16 (17 reikšmių)

### Rezultatas
Atsidaro langas su dviem skirtukais:

„N = 8“ – rodo 9 eilučių lentelę, „N = 16“ – rodo 17 eilučių lentelę

Kiekviena eilutė pateikia tikslias funkcijos reikšmes, kurios naudojamos skaičiuojant integralą.

### Šaltinis
doc. dr. Rimos Kriauzienės metodine medžiaga
### Paleidimas
```bash
javac IntegralRungeFull.java
java IntegralRungeFull
javac IntegralTables.java
java IntegralTables