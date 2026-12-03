# Events App Backend

Backend REST dla aplikacji React. Dane eventów i organizatorów są przechowywane wyłącznie w pamięci procesu — aplikacja nie używa bazy danych. Po ponownym uruchomieniu dane wracają do wartości przykładowych z `EventService`.

## Uruchomienie

Wymagane: Java 17+ i Maven.

```bash
mvn spring-boot:run
```

Serwer domyślnie działa pod adresem `http://localhost:8080`.

## Endpointy

| Metoda | Endpoint | Opis |
|---|---|---|
| `GET` | `/api/events` | Wszystkie eventy |
| `GET` | `/api/organizers` | Wszyscy organizatorzy |
| `GET` | `/api/organizers/{id}/events` | Eventy organizatora o podanym ID |

Przykładowy event zawiera `organizer` (nazwę organizatora) oraz `organizerId`, który umożliwia filtrowanie:

```json
{
  "id": 1,
  "title": "Wykład: Wprowadzenie do sztucznej inteligencji",
  "description": "Omówienie podstaw uczenia maszynowego oraz praktycznych zastosowań modeli językowych w projektach studenckich.",
  "organizer": "Pan Janusz",
  "organizerId": 1
}
```

Nieznany ID organizatora zwraca `404 Not Found`. CORS jest skonfigurowany dla frontendu działającego na `http://localhost:3000` lub `http://localhost:5173`.

Testy można uruchomić poleceniem `mvn test`.
