# AI Legal Impact Interpreter (PoC)

## Přehled
Proof of Concept aplikace, která pomocí umělé inteligence analyzuje
právní texty a vysvětluje jejich dopad z pohledu konkrétní role uživatele
(např. HR manažer, podnikatel, starosta obce).

---

## Popis
AI Legal Impact Interpreter je backendová aplikace postavená na Spring Boot, 
která demonstruje využití AI v právní doméně.
Aplikace přijímá právní text a roli uživatele, následně pomocí AI modelu
provede kontextovou analýzu a vrátí strukturovaný výstup zahrnující shrnutí, 
dopad na roli, rizika, doporučení a výjimky.

---

## Funkcionalita PoC
PoC pracuje s těmito vstupy:
- právní text (např. paragraf nebo jeho část),
- role uživatele.

Výstup je strukturován do následujících částí:
- Shrnutí významu
- Dopad na roli
- Rizika
- Doporučené kroky
- Výjimky a poznámky

Stejný právní text vede k odlišnému výstupu v závislosti na zvolené roli.

---

## Technické řešení
- Backend: Java + Spring Boot
- Architektura: REST API
- AI: Groq LLM (OpenAI-compatible API)
- Frontend: jednoduchý HTML, CSS, JavaScript klient

AI logika je oddělena do samostatné service vrstvy,
controller slouží pouze jako tenký vstupní bod.

Groq API key je uložen jako environment proměnná.

Nastavení v PowerShell:
setx GROQ_API_KEY "API_KEY"

---

## Autor
Vlastimil Šnobl