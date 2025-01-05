# Systém pro správu úkolů s kalendářem a rolovým přístupem

## B6B36EAR

Jonáš Turňa, Trinh Dinh Quang
Zimní semestr 2024/25,

## Krátký popis očekávané funkcionality:

Systém bude sloužit pro správu úkolů (issues) s kalendářovou integrací, podobně jako Git. Bude zahrnovat tři hlavní role: Zaměstnanec, Manažer a Zákazník. Zákazníci mohou vytvářet vlastní úkoly (issues) a zobrazovat pouze ty, které sami vytvořili. Manažeři budou mít přístup ke všem úkolům a budou moci přiřazovat úkoly jednotlivým zaměstnancům nebo celým oddělením. Při přiřazování úkolů bude manažer také specifikovat čas, kdy má být úkol zpracován, což se projeví v kalendáři zaměstnanců. Zaměstnanci mohou vytvářet úkoly buď pro celé oddělení, nebo obecně čekající na přiřazení, a budou mít přístup pouze k úkolům, které vytvořili nebo které jim byly přiřazeny.

### Seznam hlavních funkcí aplikace:

* Vytváření a správa úkolů s rolovým přístupem (Zákazník, Manažer, Zaměstnanec).
* Možnost přiřazování úkolů jednotlivcům nebo oddělením.
* Kalendářová integrace pro přehled úkolů a jejich časového rozvržení.
* Různý přístup k úkolům dle rolí (viditelnost a práva k úpravám).

### Komu bude výsledný systém určen:

- Zaměstnanec
- Manažer 
- Zákazník

### Použití aplikace

1. Kompilace
`cd helpdesk
mvn clean package`
2. Inicializace databáze a naplnění testovací data
spustit DDL skripty nacházející se v `/src/main/resources/ddl`
3. Spuštění
`docker compose up --build`
4. ukončení
`docker compose down`