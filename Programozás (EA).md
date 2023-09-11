Programozási tételek
Programozási alapok
Folyamatos számonkérés
https://progalam.elte.hu

## Programkészítés
1. Specifikálás
2. Tervezés
3. Kódolás
4. Tesztelés
5. Hibakeresés
6. Hibajavítás
7. Minőségvizsgálat, hatékonyság
8. Dokumentálás
9. Használat, karbantartás

### Specifikáció
Példafeladat: autóból kilóméter táblákkal és stopperrel sebességet mérünk.
Feladat: Az út, idő ismeretében határozd meg a sebességet
Példa: 120km; 1 óra -> 120 km/óra

### Adatok köre
- Megkapni (bemenet):
	- két (valós) számot - `s` és `t`
- Visszaadni (kimenet):
	- egy (valós) számot - `v`

### Megszorítások
- `s` nemnegatív
- `t` pozitív

### Helyes-e a feladat?
- Matyi helyese számolt?
- Helyesen oldottuk meg?

### Specifikáció fogalma
- Célja:
	- feladat formális megoldása
	- szerződés a megbízó és a fejlesztő között
- Összetevői:
	 1. Bemenő adatok
	 2. Ismeretek a bemenetről
	 3. Eredmények
	 4. ...
- Tulajdonságok: (néha ellentmondanak)
	- Egyértelmű
	- Tömör
	- Érthető

### Specifikáció, mint függvény
- Bemenet
- Kimenet
- Előfeltétel
- Utófeltétel (kiszámítási szabály)

## Algoritmus
**"Hogyan?"**
A megoldás elemi lépésekre bontása
*Sebesség képlete*

### Összeállítási módok:
- Szekvencia
- Elágazás
- Ciklus
- Alprogram (Absztrakció)

Algoritmus leíró nyelvek: 
- pszeudokód (*szöveges programnyelv*)
- folyamatábra (rajz)
- struktogram
	- táblázatkezelő
	- structorizer
	- codeblocks (NSD szerkesztő)
	- online szerkesztő (speciális nyelv)

## Specifikáció és megvalósítás
Valós objektumokhoz rendelt valós eredméy.
- Adatokat be kell juttatni a számítógépbe
- függvénnyel kiszámoljuk
- eredményt kijuttatjuk

### Algoritmus
4 fő részből áll:
- deklarálás
- beolvasás
- számítás
- kiírás

*A specifikációt nem algoritmizáljuk*

## Kód (C#)
Kód keret (namespace, class, method)
Megoldás a Main metódusban (4 fő résszel)

Típusok:
- specifikciós jelölés
- algoritmus jelölés
- Kód (C#) jelölés

## Adatokkal kapcsolatos fogalmak
**Konstans**
**Változó**
**Azonosító**
**Kezdőérték**
**Értékadás**
**Típus**

Változók cél szerint:
- bemeneti
- eredmény
- részeredmény
- ... (*lesznek még* xd?)

### Típus
Összetettség szempontjából:
- strukturálatlan (skalár, elemi)
- strukturált (összetett)

**Típusok:**
- Egész típus
- Valós típus
- Logikai típus
- Karakter típus

### Elágazás
Feladat: 3 szám lehet-e derékszögű háromszög.
Megoldás: Ha a^2 + b^2 = c^2. Egyébként nem.


Specifikáció:
- Be: a R, b R, c R
- Ki: `lehet` L
- Ef: a>0 és b>0 és c>0
- Uf: (a\*a+b\*b=c\*c és `lehet`=igaz/hamis)

Implikáció:
a "ha-akkor" logika kifejezése

