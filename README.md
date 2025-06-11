# Helpdesk – Systém pro správu úkolů s kalendářem a rolovým přístupem

## NSS

**Autoři**: Jonáš Turňa, Trinh Dinh Quang, Dinh Phuc Thinh, Jan Plaček
**Semestr**: Letní semestr 2024/2025

---

## Požadavky
Import `EAR.postman_collection.json` do Postmanu pro testování API

- [x] vyber vhodne technologie a jazyka: Java/SpringBoot, Java, C#, … (povinné)
- [x] vyuziti DB (relacni nebo grafova) (povinné)
  - vyuziti PostgreSQL
- [x] vyuziti cache (napriklad Hazelcast) (volitelné -2b pokud není)
  - Redis
  - **Testovani**
    1. prihlasit jako customer do aplikace
    2. poslat GET request na localhost:8080/api/v1/issues/2
    3. v terminálu spuštěného dockeru spustit:
       - docker exec -it redis redis-cli
       - keys *
    4. zde bude klíč issue::2.
    5. také lze jednoduše porovnat čas odezvy prvního requestu a následujících

- [x] vyuziti Interceptors (alespon jedna trida) - napriklad na logovani (prijde request a zapiseme ho do logu) (volitelné -2b pokud není)
  - **Testovani**
    1. jakýkoliv request např GET/api/v1/issues/2
    2. najdeme logy v helpdesku (docker)
    3. např. Incoming request: [GET] /api/v1/issues/2 + [GET] /api/v1/issues/2 took 46 ms


- [x] vyuziti messaging principu (Kafka nebo JMS) (volitelné -2b pokud není)
  - Kafka - pro posilani logu z aplikace do Logstash
- [x] vyuziti elasticsearch (volitelné -2b pokud není)
  - ELK stack - pro zobrazování logů z aplikace
  - **Testovani**
      1. prihlasit jako customer do aplikace
      2. poslat GET request na /api/v3/issues/2
      3. otevrit Kibanu na http://localhost:5601 
      4. vytvorit index pattern pro `helpdesk-logs-*`
      5. otevrit discover index

```mermaid
  %%{init: {'theme':'dark'}}%%
  flowchart LR
  A[Spring Boot App] -->|log message| B[Kafka Topic: helpdesk-logs]
  B -->|consume logs| C[Logstash]
  C -->|transform + forward| D[Elasticsearch]
  D -->|visualize| E[Kibana]
```
- [x] aplikace bude zabezpecena pomoci bud basic authorization nebo pomoci OAuth2 (volitelné -2b pokud není)
    - Basic Authorization a JWT token v authentication provideru
    - **Testovani**
      1. GET request na jakoukoliv endpointu (melo by vracet 401 Unauthorized)
      2. Poslat request na localhost:8080/login s username a password v tele
      3. Pokud je login uspesny, melo by vracet 200 OK a v tele by mel byt JWT token
      4. Poslat GET request na endpoint s Authorization header obsahujicim Bearer token

- [x] vyuziti jedne z technologie: SOAP, REST, graphQL, Java RMI, Corba, XML-RPC (volitelné -2b pokud není)
  - REST API v controlleru
- [x] vyber vhodne architektury (event base, pipe and filter, …) (povinné)
  - **Pipes and filters** architektura implemetovana pomoci design patternu Chain of Responsibility ve slozce pipeline
- [x] inicializacni postup (jak aplikaci deploynout, kde jsou zakladni data do nove DB typu admin apod)(povinné)
  - `docker-compose up` spusti aplikaci a databazi s daty
  - Aplikace je dostupna na `http://localhost:8080`
- [x] pouziti alespon 5 design patternu (musi davat smysl) (povinné)
  - **Builder** pro vytvareni objekty v pipeline/context/
  - **Chain of Responsibility** pro pipeline zpracovani pozadavku
  - **Factory method** pro vytvareni pipeline
  - **Strategy** authentication provider
  - **Interceptor** pro logovani requestu a response
  - **Facade** v Service
- [ ] nasazeni na produkcni server napriklad Heroku (nepovinné +2)
- [X] za kazdeho clena tymu 2 UC (use cases - aby SW nebyl trivialni) (povinné)
  - viz Use case diagram
- [X] readme v gitu s popisem co je hotove a kde se funkcionalita nachazi (povinné)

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

## 8. Pipes and filters architektura

## ![create issue diagram](doc/diagrams/CreateIssue.png)

## ![update issue diagram](doc/diagrams/UpdateIssue.png)

## 9. Popis aplikace a její struktury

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
