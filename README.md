# Helpdesk – Systém pro správu úkolů s kalendářem a rolovým přístupem

## NSS

**Autoři**: Jonáš Turňa, Trinh Dinh Quang, Dinh Phuc Thinh, Jan Plaček
**Semestr**: Letní semestr 2024/2025

---

## 1. Úvod

### 1.1 Účel

Tento dokument popisuje požadavky na systém správy úkolů s kalendářem a rolovým přístupem, zaměřený na efektivní správu
a plánování pracovních úkolů ve firmě.

### 1.2 Rozsah

Systém umožňuje správu stížností a úkolů prostřednictvím rolového přístupu. Stížnosti od zákazníků mohou manažeři
převést na úkoly, které následně přiřadí zaměstnancům nebo celým oddělením.

---

## 2. Přehled systému

Cílem systému je zpracování stížností a jejich převod na úkoly s následným přiřazením zaměstnancům. Kalendářová
integrace zajišťuje efektivní plánování úkolů.

---

## 3. Specifikace uživatelů

### 3.1 Zákazník

- **Funkce**: Vkládání stížností a prohlížení vlastních stížností
- **Omezení**: Nemá přístup k úkolům ani možnost jejich přiřazení

### 3.2 Zaměstnanec

- **Funkce**: Zobrazení seznamu úkolů nebo jejich přehledu v kalendáři, změna stavu úkolů na *hotovo*. Vidí a mění stav
  pouze u úkolů přiřazených jemu nebo jeho oddělení
- **Omezení**: Nemůže vytvářet, upravovat ani přiřazovat úkoly

### 3.3 Manažer

- **Funkce**: Vytváření a přiřazování úkolů jednotlivým oddělením nebo zaměstnancům
- **Omezení**: Nemůže vkládat stížnosti

---

## 4. Funkční požadavky

### Uživatelé

* Uživatelé se registrovat a přihlásit do systému.
* Může přidat komentář nebo reakci k existující stížnosti.

### Zákazník:

* Může vytvořit novou stížnost s textovým popisem.
* Má možnost prohlížet své stížnosti a jejich aktuální stav (např. nové, vyřešené, nevyřešené).

### Manažer:

* Může převést stížnost na úkol a přiřadit jej konkrétnímu zaměstnanci nebo oddělení.
* Má možnost nastavit úkolu prioritu, termín splnění (deadline) a detailní popis.

### Zaměstnanec:

* Může sledovat a filtrovat úkoly, včetně jejich zobrazení v kalendáři.
* Může vytvářet aktualizace k úkolům a měnit jejich stav v závislosti na postupu řešení (např. ve zpracování,
  dokončeno).

---

## 5. Nefunkční požadavky

* Mobilní zobrazení musí být plně responzivní
* Frontend musí být funkční v moderních webových prohlížečích
* Uživatelé musí být ověřeni pomocí bezpečného autentizačního mechanismu

---

## 6. Omezení

- Systém nepodporuje sledování času stráveného nad úkolem
- Nejsou generovány analytické reporty
- Přihlášení nevyužívá dvoufaktorové ověření

---

## 7. Objektový model

![Class Diagram](doc/diagrams/HelpDeskModel.png)
---

## 8. Popis aplikace a její struktury

**Helpdesk** je Java Enterprise aplikace navržená pro správu zákaznických dotazů a technických problémů ve firmě.
Aplikace je postavena na architektuře Spring Boot s důrazem na bezpečnost, škálovatelnost a efektivitu.

### Struktura aplikace:

#### Konfigurační vrstvy

- `AppConfig`: Definuje základní beany (např. `PasswordEncoder`) pro bezpečné ukládání hesel
- `SecurityConfig`: Zajišťuje bezpečnost pomocí Spring Security (CORS, CSRF, autentizace,
  role: `EMPLOYEE`, `CUSTOMER`, `MANAGER`)

#### Kontrolery

- REST API kontrolery:  
  `CustomerController`, `EmployeeController`, `IssueController`, `IssueTypeController`, `StatusController`, `TestController`  
  → Zajišťují komunikaci mezi frontendem a backendem, poskytují CRUD operace a další funkcionality (např. přiřazování
  úkolů)

#### Datová vrstva

- DAO třídy (`CustomerDao`, `EmployeeDao`, `IssueDao`, ...) využívají JPA a Hibernate
- `BaseDao`: poskytuje obecné metody pro základní operace, které jsou rozšiřovány v konkrétních třídách

#### Služby

- `CustomerService`, `EmployeeService`, `IssueService`, …  
  → Obsahují obchodní logiku (vytváření zákazníků, správa stížností a úkolů, přiřazování, změna stavu)

#### Bezpečnostní model

- Vlastní `AuthenticationProvider`, `UserDetailsService`, `UserDetails` modely
- `SecurityUtils`: Pomocné nástroje pro získání aktuálně přihlášeného uživatele

#### Zpracování chyb

- `RestExceptionHandler`: Centralizované zpracování výjimek a konzistentní odpovědi na chyby

---

## 9. Použití aplikace

### 1. Kompilace

cd helpdesk mvn clean package

### 2. Inicializace databáze a naplnění testovacími daty

DDL skripty v /src/main/resources/ddl

### 3. Spuštění

docker compose up --build

### 4. Ukončení

docker compose down

