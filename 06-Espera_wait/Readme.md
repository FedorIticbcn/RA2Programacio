# Activitat 06 - Espera wait

## 1. Per què s’atura l’execució al cap d’un temps?

L'execució es pot quedar bloquejada si tots els assistents entren en espera amb `wait()` i no queda cap fil que pugui cancel·lar una reserva i executar `notifyAll()`.

En la meva implementació, abans d'esperar una plaça es comprova si l'assistent ja té una reserva. Així, els assistents que tenen una reserva poden continuar executant-se i cancel·lar-la. En les tres proves de 30 segons, l'execució no s'ha aturat per si sola; els processos s'han aturat en arribar al límit de temps.

## 2. Què passaria amb probabilitats 70%-30%? I al revés?

S'han fet tres proves de 30 segons amb 10 assistents i 5 places. Només s'ha modificat la probabilitat de reserva.

| Resultat | 50/50 | 70/30 | 30/70 |
| --- | ---: | ---: | ---: |
| Reserves efectuades | 142 | 103 | 122 |
| Cancel·lacions efectuades | 137 | 98 | 117 |
| Missatges d'espera | 162 | 296 | 16 |
| Mínim de places disponibles | 0 | 0 | 0 |
| Màxim de places disponibles observat | 4 | 4 | 5 |
| Operacions que deixen 0 places disponibles | 105 | 99 | 40 |
| Places disponibles al final | 0 | 0 | 0 |

Els missatges d'espera poden correspondre diverses vegades al mateix fil. Els resultats varien en cada execució perquè les decisions i les pauses són aleatòries.

### 70% de reserva i 30% de cancel·lació

```java
if (rnd.nextInt(100) < 70) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

Amb un 70% de probabilitat de reserva, les places s'esgoten més sovint. En aquesta prova hi ha hagut 296 missatges d'espera, més que amb el 50% de reserva.

**Sortida resultant (primeres 20 línies):**

```text
Assistent-1 ha fet la reserva. Places disponibles: 4
Assistent-8 ha fet la reserva. Places disponibles: 3
Assistent-7 ha fet la reserva. Places disponibles: 2
Assistent-6 ha fet la reserva. Places disponibles: 1
Assistent-5 ha fet la reserva. Places disponibles: 0
Assistent-4 est? esperant una pla?a.
Assistent-3 est? esperant una pla?a.
Assistent-2 est? esperant una pla?a.
Assistent-9 est? esperant una pla?a.
Assistent-1 ha cancel?lat la reserva. Places disponibles: 1
Assistent-4 ha fet la reserva. Places disponibles: 0
Assistent-9 est? esperant una pla?a.
Assistent-2 est? esperant una pla?a.
Assistent-3 est? esperant una pla?a.
Assistent-7 ha cancel?lat la reserva. Places disponibles: 1
Assistent-9 ha fet la reserva. Places disponibles: 0
Assistent-3 est? esperant una pla?a.
Assistent-2 est? esperant una pla?a.
Assistent-5 ha cancel?lat la reserva. Places disponibles: 1
Assistent-3 ha fet la reserva. Places disponibles: 0
```

### 30% de reserva i 70% de cancel·lació

```java
if (rnd.nextInt(100) < 30) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

Amb un 70% de probabilitat de cancel·lació, les places s'alliberen més sovint. En aquesta prova només hi ha hagut 16 missatges d'espera i s'ha arribat a tenir les cinc places lliures.

**Sortida resultant (primeres 20 línies):**

```text
Assistent-3 ha fet la reserva. Places disponibles: 4
Assistent-4 ha fet la reserva. Places disponibles: 3
Assistent-3 ha cancel?lat la reserva. Places disponibles: 4
Assistent-4 ha cancel?lat la reserva. Places disponibles: 5
Assistent-9 ha fet la reserva. Places disponibles: 4
Assistent-2 ha fet la reserva. Places disponibles: 3
Assistent-5 ha fet la reserva. Places disponibles: 2
Assistent-3 ha fet la reserva. Places disponibles: 1
Assistent-2 ha cancel?lat la reserva. Places disponibles: 2
Assistent-5 ha cancel?lat la reserva. Places disponibles: 3
Assistent-1 ha fet la reserva. Places disponibles: 2
Assistent-3 ha cancel?lat la reserva. Places disponibles: 3
Assistent-6 ha fet la reserva. Places disponibles: 2
Assistent-6 ha cancel?lat la reserva. Places disponibles: 3
Assistent-4 ha fet la reserva. Places disponibles: 2
Assistent-6 ha fet la reserva. Places disponibles: 1
Assistent-0 ha fet la reserva. Places disponibles: 0
Assistent-1 ha cancel?lat la reserva. Places disponibles: 1
Assistent-8 ha fet la reserva. Places disponibles: 0
Assistent-3 est? esperant una pla?a.
```

Els fragments s'han copiat dels fitxers de registre originals. Alguns caràcters catalans apareixen com a `?` a causa de la codificació de la consola.

## 3. Per què creus que fa falta la llista i no valdria només amb una variable sencera de reserves?

La llista permet saber quins assistents tenen una reserva activa. Amb una variable sencera només podríem saber el nombre de reserves, però no podríem comprovar si un assistent ja té una reserva o si intenta cancel·lar una reserva que no existeix.

Per tant, la llista permet evitar reserves duplicades i cancel·lacions incorrectes.
