# Helpdesk – Systém pro správu úkolů s kalendářem a rolovým přístupem

## NSS

**Autoři**: Jonáš Turňa, Trinh Dinh Quang, Dinh Phuc Thinh, Jan Plaček
**Semestr**: Letní semestr 2024/2025

---

## Požadavky

- [x] vyber vhodne technologie a jazyka: Java/SpringBoot, Java, C#, … (povinné)
- [ ] readme v gitu s popisem co je hotove a kde se funkcionalita nachazi (povinné)
- [x] vyuziti DB (relacni nebo grafova) (povinné)
- [x] vyuziti cache (napriklad Hazelcast) (volitelné -2b pokud není)
- [x] vyuziti messaging principu (Kafka nebo JMS) (volitelné -2b pokud není)
- [x] aplikace bude zabezpecena pomoci bud basic authorization nebo pomoci OAuth2 (volitelné -2b pokud není)
- [x] vyuziti Inteceptors (alespon jedna trida) - napriklad na logovani (prijde request a zapiseme ho do logu) (volitelné -2b pokud není)
- [x] vyuziti jedne z technologie: SOAP, REST, graphQL, Java RMI, Corba, XML-RPC (volitelné -2b pokud není)
- [ ] nasazeni na produkcni server napriklad Heroku (nepovinné +2)
- [x] vyber vhodne architektury (event base, pipe and filter, …) (povinné)
- [x] inicializacni postup (jak aplikaci deploynout, kde jsou zakladni data do nove DB typu admin apod)(povinné)
- [x] vyuziti elasticsearch (volitelné -2b pokud není)
- [ ] pouziti alespon 5 design patternu (musi davat smysl) (povinné)
- [ ] za kazdeho clena tymu 2 UC (use cases - aby SW nebyl trivialni) (povinné)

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

- **Funkce**: Zobrazení seznamu úkolů nebo jejich přehledu v kalendáři, změna stavu úkolů na _hotovo_. Vidí a mění stav
  pouze u úkolů přiřazených jemu nebo jeho oddělení
- **Omezení**: Nemůže vytvářet, upravovat ani přiřazovat úkoly

### 3.3 Manažer

- **Funkce**: Vytváření a přiřazování úkolů jednotlivým oddělením nebo zaměstnancům
- **Omezení**: Nemůže vkládat stížnosti

---

## 4. Funkční požadavky

### Uživatelé

- Uživatelé se registrovat a přihlásit do systému.
- Může přidat komentář nebo reakci k existující stížnosti.

### Zákazník:

- Může vytvořit novou stížnost s textovým popisem.
- Má možnost prohlížet své stížnosti a jejich aktuální stav (např. nové, vyřešené, nevyřešené).

### Manažer:

- Může převést stížnost na úkol a přiřadit jej konkrétnímu zaměstnanci nebo oddělení.
- Má možnost nastavit úkolu prioritu, termín splnění (deadline) a detailní popis.

### Zaměstnanec:

- Může sledovat a filtrovat úkoly, včetně jejich zobrazení v kalendáři.
- Může vytvářet aktualizace k úkolům a měnit jejich stav v závislosti na postupu řešení (např. ve zpracování,
  dokončeno).

---

### UC diagram

## ![Class Diagram](doc/diagrams/UC-diagram.jpg)

## 5. Nefunkční požadavky

- Mobilní zobrazení musí být plně responzivní
- Frontend musí být funkční v moderních webových prohlížečích
- Uživatelé musí být ověřeni pomocí bezpečného autentizačního mechanismu

---

## 6. Omezení

- Systém nepodporuje sledování času stráveného nad úkolem
- Nejsou generovány analytické reporty
- Přihlášení nevyužívá dvoufaktorové ověření

---

## 7. Datový model

## ![Class Diagram](doc/diagrams/AppModel1.png)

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
