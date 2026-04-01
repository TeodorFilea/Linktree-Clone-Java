Linktree Clone - Full Stack Application


Proiect full-stack care permite gestionarea unei pagini personale de tip "Link in Bio". Aplicația include un panou de administrare pentru gestionarea link-urilor, monitorizarea interacțiunilor și personalizarea aspectului vizual.

Tehnologii Utilizate
Backend: Java 17, Spring Boot 3.2.3, Spring Data JPA.
Baza de date: PostgreSQL (Persistența datelor și relații One-to-Many).
Frontend: HTML5, CSS3, JavaScript (Vanilla JS cu Fetch API).
Instrumente: Maven, Hibernate, Postman.
Functionalitati Principale
Sistem CRUD Complet:

Create: Adăugarea de noi link-uri prin interfața de administrare.

Red: Afișarea dinamică a profilului și a link-urilor salvate.

Update: Incrementarea numărului de click-uri și schimbarea temei vizuale.

Delete: Suport backend pentru eliminarea link-urilor.

Analytics: Monitorizarea numărului de accesări pentru fiecare link în timp real.

Persistența Temei: Salvarea preferinței de design (Dark/Light mode) direct în baza de date pentru fiecare utilizator.

Arhitectură REST: Comunicare eficientă între frontend și backend prin JSON.

Structura Bazei de Date

Aplicația folosește două tabele corelate:

user_profiles: Stochează informațiile despre utilizator (nume, bio, temă).

user_links: Stochează URL-urile, titlurile și contorul de click-uri, având o cheie externă către profilul utilizatorului.

Instructiuni de Rulare

Configurați conexiunea la PostgreSQL în fișierul application.properties.

Rulați aplicația din mediul de dezvoltare (IntelliJ IDEA).

Accesați http://localhost:8080/api/setup pentru a inițializa datele de test.

Pagina principală: http://localhost:8080/index.html.

Pagina de administrare: http://localhost:8080/admin.html.
