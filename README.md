1 currency-provider
- aplikacja ma za zadanie cyklicznie (co 5 sekund) pobierać informacje
  na temat kursów walut z zewnętrznego api (przykładowo NBP).
- po pobraniu informacji o kursach kupna i sprzedaży każdej waluty
  przekazuje na kolejkę (przykładowo RabbitMQ) wiadomości z danymi
  dla każdej waluty oddzielnie.


2 currency-persistence-service
- aplikacja ma zbierać z kolejki wiadomości z informacjami na temat
  kursów walut i zapisywać je do bazy danych.
- baza danych ma przechowywać tylko najbardziej aktualną informację
  o kursie kupna i sprzedaży dla danej waluty.