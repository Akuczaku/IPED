# TEST10 — wyniki prób z 13–15 grudnia 2026

- Paczka Windows Java 25: wyszukiwanie tekstu i polski OCR potwierdzone w interfejsie.
- Dwie twarze: dwie ramki w podglądzie, potwierdzone przez użytkownika.
- Polska pomoc: otwiera się poprawnie.
- Mapa: trzy punkty GPS, podkład, miniatury, nowe okno obrazu i kopiowanie potwierdzone.
- Dodatki samodzielnej sprawy: JPEG2000/DBX ładowane po uzupełnieniu folderu plugins.
- Raport HTML z GUI po poprawce: polski spis treści, trzy rekordy, pełne zdjęcie otwarte poprawnie.

## Zmiana eksportu raportu

ReportDialog uruchamia przetwarzanie z pełnej dystrybucji wskazanej przez launcher.
Samodzielna sprawa wymaga dostępnej pełnej paczki do tej ścieżki eksportu.
Nie ustalono dokładnej przyczyny pustych strumieni w dotychczasowym eksporcie z kopii przeglądarki.
Strona startowa polskiego raportu kieruje do spisu treści bez frameset.

## Walidacja i ograniczenia

- Przebudowa Maven 15.12: 18 modułów, BUILD SUCCESS, testy pominięte w tej przebudowie.
- Wcześniejszy zestaw 800 testów: 0 nieudanych asercji, 4 błędy uruchomienia RegRippera (623), 3 pominięte.
- Instalator poprawki: sprawdzenie SHA256, kopie zapasowe i wymiana bibliotek na kopii paczki — PASS.
- GitHub CI na Javie 25: oczekuje. Nie oznaczać całego zestawu jako zaliczonego.
- TEST9 i opublikowane wydania niezmienione. TEST10 nadal eksperymentalny.
