# Library Exam Practice

Progetto di esercitazione per simulare una prova pratica Git + IntelliJ + Maven + JUnit.

## Stato iniziale
- Progetto Java con struttura Maven.
- JUnit NON è ancora presente nel `pom.xml`.
- Non sono presenti test.
- Target Java: 21.

## Esercizio
1. Crea un repository GitHub vuoto (senza README, .gitignore o licenza).
2. Estrai questo progetto sul computer.
3. Inizializza Git nella cartella del progetto, collega il repository GitHub e fai il primo push sul branch `main`.
4. Clona il repository remoto in una cartella diversa usando IntelliJ IDEA (oppure Git da terminale, poi aprilo in IntelliJ).
5. Crea una tua branch chiamata `feature/junit-tests`.
6. Aggiungi al `pom.xml` JUnit Jupiter come dipendenza con scope `test` e configura Maven Surefire per eseguire i test JUnit 5.
7. Crea test JUnit per i metodi di `LibraryService`.
8. Esegui i test da IntelliJ e anche con Maven (`mvn test`).
9. Fai commit dei cambiamenti e push della tua branch su GitHub.

## Casi da testare
- `addBook`: inserimento corretto; titolo/ISBN non validi; ISBN duplicato.
- `removeBook`: rimozione esistente; ISBN inesistente; input nullo o vuoto.
- `borrowBook`: prestito riuscito; secondo prestito dello stesso libro; ISBN inesistente.
- `returnBook`: restituzione riuscita; libro non in prestito; ISBN inesistente.
- `searchByTitle`: ricerca parziale; ricerca case-insensitive; nessun risultato; query nulla.
- `getAllBooks`: lista vuota; numero di elementi; lista non modificabile.

## Regole della simulazione
- Non modificare la logica di `LibraryService`: il compito è scrivere test.
- Non copiare test da altre fonti.
- Verifica sia il valore restituito sia lo stato degli oggetti quando ha senso.
- Per le eccezioni usa `assertThrows`.
- Per i risultati ordinati o filtrati, confronta l'intera sequenza attesa.
