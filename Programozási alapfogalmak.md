## Szintaxis (syntax)
A programozási nyelv helyes *nyelvtana*.

## Szemantika (semantix)
A szintaktigailag helyes programok jelensége. Például: Milyen típusrendszere van a nyelvnek, milyen konverziók történnek, melyik függvényt hívjuk meg egy híváskor?

## Interpreter
Maga az interpreter le van fordítva gépi kódra, de az interpreter által értelmezett kódot nem kell, az interpreter értelmezi és végrehajtja az utasításokat.


## Fordítás
A C kódot le kell fordítani. Linuxon `gcc` szoftverrel lehet fordítani. Nem platform-specifikus az output.

`gcc input.c`

`gcc -E` - include-ok kibontása
`gcc -S` - Assembly-re fordított kód
`gcc -c` - *ELF 64-bit LSB relocatable, x86-64, version 1 (SYSV), not stripped* fájl generálása. Binary file, de csak annyi van benne, amennyit mi kódoltunk le. Ezt ugyan úgy lehet "lefordítani", mint a szimpla C kódot.

https://godbolt.org (C kód Assembly-re fordítás megtekintése)

## Pragmatika (prgmatics)
A nyelv konstrukcióinak használata.
Több lehetőség: Ciklus lehet `while`, `for`, `do-while` stb.

## Procedurális programozás
Algoritmusok szerinti felbontás -> alprogramok. Közöttük paraméterátadás történik.

## Objektumelvű programozás
Objektumokkal absztrakciók létrerhozása, hasonló tulajdonságok alapján.

## Dekleratív programozás
Csak deklaráljuk a program elvárt működését, nem pedig a mikéntjét.

További kategóriái:
- Funkcionális programozás
- Logikai programozás

Hf. a tananyag végén.
