# La cena de los filósofos en Java
Implementación del problema clásico de sincronización de Edsger Dijkstra, diseñado para ilustrar los desafíos del control de concurrencia y la prevención de deadlocks.

## Escenario
Cinco filósofos se sientan a una mesa circular y alternan entre **pensar** y **comer**. 
* Para comer, un filósofo necesita **dos tenedores** (el de su izquierda y el de su derecha).
* Solo hay 5 tenedores en total.
* El desafío principal es evitar el **Deadlock** (bloqueo mutuo) y la **Inanición** (starvation).

## Detalles Técnicos
La solución se ha implementado utilizando hilos (`Threads`) y el modelo de monitores de Java:

* **`synchronized`**: Garantiza la exclusión mutua al intentar acceder a los tenedores.
* **`wait()`**: Pausa el hilo del filósofo si uno de los tenedores necesarios no está disponible, liberando el monitor.
* **`notifyAll()`**: Notifica a los filósofos en espera cuando un compañero termina de comer y libera sus tenedores.
* **Prevención de Deadlock**: En lugar de permitir que los filósofos compitan individualmente por cada tenedor, la clase Mesa garantiza la adquisición atómica de los recursos actuando de monitor centralizado. Un filósofo solo puede usar sus tenedores si ambos están disponibles simultáneamente; de lo contrario, permanece en estado wait(), evitando la "espera circular".

## Cómo ejecutar
```bash
javac Main.java
java Main
