<h1 align="center">🌀 Topaç Arenası</h1>

<p align="center">Topacını seçip rastgele bir rakiple dövüştürdüğün Java terminal oyunu.</p>

> Java'da kalıtım ve çok biçimliliği öğrenirken yaptığım bir proje.

## Nasıl oynanır?

Beş topaçtan birini seçersin, maç kendiliğinden oynanır.

| Topaç | Saldırı | Savunma | Hız | Can | Özel hamle |
|---|---|---|---|---|---|
| Yıldız | 340 | 260 | 300 | 850 | Yıldız Patlaması (520) |
| Ejder | 380 | 220 | 200 | 850 | Ateş Dalgası (600) |
| Aslan | 310 | 380 | 150 | 1000 | Aslan Pençesi (500) |
| Kartal | 340 | 220 | 400 | 820 | Kanat Darbesi (560) |
| Gölge | 320 | 300 | 250 | 850 | Gece Kılıcı (620) |

- Hızlı olan ilk hamleyi yapar.
- Normal saldırının hasarı, saldırıdan rakip savunmasının yarısı çıkarılarak bulunur.
- Her hamlede %30 ihtimalle özel hamle gelir, savunma onu azaltmaz.

Topaçlar dengelidir: testte her biri diğerlerine karşı binlerce maç yapar ve %40 ile %60 arasında kazanması beklenir.

## Çalıştırma

Java 8 veya üstü yeterli, ek paket gerekmez.

```
javac -encoding UTF-8 *.java
java TopacArenasi
```

Testler:

```
java TopacArenasiTest
```

---

[Alaaddin Aksoy](https://github.com/alaaddin61)
