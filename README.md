#  Suită de Teste de Regresie

## Teste

### Login (13 teste)

| Scenariu 
|---|
| Utilizatorul standard se autentifică cu succes
| Inventarul afișează 6 produse după autentificare
| Utilizatorul blocat vede mesaj de eroare specific
| Utilizator invalid → eroare de credențiale
| Parolă invalidă → eroare de credențiale
| Ambele câmpuri invalide → eroare de credențiale
| Câmp username gol → „Username is required"
| Câmp parolă gol → „Password is required"
| Ambele câmpuri goale → „Username is required"
| Username cu doar spații este respins
| Câmpul username este case-sensitive
| Utilizatorul se poate deconecta cu succes

### Inventar (5 teste)

| Scenariu
|---|
| Inventarul încarcă exact 6 produse
| Sortare A→Z produce ordine alfabetică ascendentă
| Sortare Z→A produce ordine alfabetică descendentă 
| Sortare preț mic→mare este ascendentă 
| Sortare preț mare→mic este descendentă

### Plasare comandă (15 teste)

| Scenariu 
|---|
| Flux complet comandă — un singur produs
| Flux complet comandă — mai multe produse
| Badge coș se incrementează corect
| Pagina coș reflectă produsele adăugate
| Sumar comandă listează toate produsele din coș
| Sumarul afișează subtotal, taxă și total
| Pagina de confirmare afișează imagine și text
| „Back to Products" reîncarcă inventarul
| Prenume gol blochează checkout-ul
| Nume de familie gol blochează checkout-ul
| Cod poștal gol blochează checkout-ul
| Anulare la pasul 1 → înapoi în coș cu produse intacte
| Anulare la pasul 2 → înapoi în inventar 
| Ștergerea tuturor produselor lasă coșul gol 
| Produs șters din inventar nu apare în coș
| „Continue Shopping" din coș → inventar 
| Comandă cu toate 6 produsele funcționează
---

## Cerințe pentru a putea rula testele

- **Java 11+** — `java -version`
- **Maven 3.8+** — `mvn -version`
- **Google Chrome** instalat (WebDriverManager descarcă driverul automat)
---
## Rularea testelor

### Suita completă

```bash
mvn test -DsuiteFile=src/test/resources/regression-suite.xml
```

### Suita completă — headless

```bash
mvn test -DsuiteFile=src/test/resources/regression-suite.xml -Dheadless=true
```

### O singură clasă de teste

```bash
mvn test -DsuiteFile=src/test/resources/regression-suite.xml -Dtest=LoginTests
```
---

