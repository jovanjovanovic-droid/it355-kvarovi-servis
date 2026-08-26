# Sistem za prijavu i praćenje kvarova opreme

Drugi projektni zadatak — IT355. Full-stack aplikacija: Spring Boot (REST API,
JPA, Spring Security + JWT) + React (Vite) frontend.

## Akteri i entiteti

- **Akteri:** Korisnik (prijavljuje kvarove), Tehničar (rešava kvarove), Administrator (upravlja katalogom opreme i korisnicima).
- **Entiteti:** Korisnik, Oprema, PrijavaKvara, KomentarPrijave, StatusIstorija.
- **Posebna funkcionalnost:** automatsko praćenje istorije statusa svake prijave (audit log) i statistika o broju prijava i prosečnom vremenu rešavanja po tipu opreme.

## Pokretanje backend-a

Preduslovi: JDK 17+, Maven (ili koristi IDE koji ima ugrađen Maven, npr. IntelliJ).

```
cd backend/kvarovi-servis
mvn spring-boot:run
```

Backend se pokreće na `http://localhost:8081`. Pri prvom pokretanju automatski
se kreira H2 baza (fajl u `backend/kvarovi-servis/data/`) i tri demo naloga:

| Korisničko ime | Lozinka       | Uloga     |
|-----------------|---------------|-----------|
| admin            | admin123      | ADMIN     |
| tehnicar1        | tehnicar123   | TEHNICAR  |
| student1         | student123    | KORISNIK  |

H2 konzola (uvid u tabele) dostupna je na `http://localhost:8081/h2-console`
— JDBC URL: `jdbc:h2:file:./data/kvarovidb`, username `sa`, prazna lozinka.

### Pokretanje testova

```
cd backend/kvarovi-servis
mvn test
```

## Pokretanje frontend-a

Preduslovi: Node.js 18+ i npm.

```
cd frontend/kvarovi-app
npm install
npm run dev
```

Frontend se pokreće na `http://localhost:5173` i komunicira sa backendom na
portu 8081 (podešeno u `src/api/client.js`, promenljiva `BASE_URL`).

## Redosled pokretanja

1. Prvo pokreni backend (port 8081) i sačekaj poruku da je Tomcat startovao.
2. Zatim pokreni frontend (port 5173).
3. Otvori `http://localhost:5173` u browseru i uloguj se jednim od demo naloga.

## REST API pregled

| Metoda | Putanja                          | Opis                                   | Dozvoljene uloge      |
|--------|-----------------------------------|-----------------------------------------|-------------------------|
| POST   | /api/auth/registracija            | Registracija novog korisnika            | javno                   |
| POST   | /api/auth/login                   | Prijava, vraća JWT token                | javno                   |
| GET    | /api/oprema                       | Lista opreme                            | autentifikovani         |
| POST   | /api/oprema                       | Dodavanje opreme                        | ADMIN                   |
| DELETE | /api/oprema/{id}                  | Brisanje opreme                         | ADMIN                   |
| GET    | /api/prijave                      | Lista svih prijava                      | autentifikovani         |
| POST   | /api/prijave                      | Kreiranje nove prijave                  | autentifikovani         |
| POST   | /api/prijave/{id}/preuzmi         | Tehničar preuzima prijavu               | TEHNICAR, ADMIN         |
| PUT    | /api/prijave/{id}/status          | Promena statusa prijave                 | TEHNICAR, ADMIN         |
| POST   | /api/prijave/{id}/komentari       | Dodavanje komentara                     | autentifikovani         |
| GET    | /api/prijave/{id}/istorija        | Istorija promena statusa                | autentifikovani         |
| GET    | /api/statistika/pregled           | Statistika po tipu opreme               | TEHNICAR, ADMIN         |
