/*
====================================================================================================
TAMAGOTCHI JAVA | RELAZIONE ESTESA E DOCUMENTAZIONE DEL CODICE
====================================================================================================

0. NOVITA' IMPLEMENTATE IN QUESTA VERSIONE 
----------------------------------------------------------------------------------------------------
In quest'ultima iterazione, l' unica modifica è la presenza del metodo avviaGioco() in GiocoConsole 
per far avviare il tutto lasciando il main pulito e ordinato.

0.1 VECCHIE NOVITA'
----------------------------------------------------------------------------------------------------

- Creazione dell'Interfaccia Minigiochi:
  È stata isolata la logica delle distrazioni ludiche in una nuova interfaccia dedicata 
  chiamata `Minigiochi.java`. Questa definisce i tre metodi `Tris()`, `Bicchieri()` e `Dadi()`. 
  La classe `GiocoConsole` ora implementa questa interfaccia.

- Implementazione di Tre Nuovi Minigiochi Separati:
  Per mantenere il codice pulito e non ingigantire la Console, sono state create tre classi 
  completamente autonome che si occupano unicamente di far girare i giochi:
  
  1. GiocoTris.java: Implementa il classico Tris su una griglia 3x3 basata su un 
     array bidimensionale di char. L'utente sceglie un numero da 1 a 9 per piazzare la sua 'X'.
     Il Tamagotchi (avversario) sceglie la sua mossa ('O') in automatico tramite 
     l'oggetto `java.util.Random`, ciclano finché non trova una cella vuota. Il sistema esegue 
     controlli incrociati di vittoria sulle righe, sulle colonne e sulle due diagonali.
     
  2. GiocoBicchieri.java: Un minigioco di pura fortuna diviso in 3 round. L'utente sceglie 
     una posizione (1. Sinistra, 2. Centro, 3. Destra) e il programma usa 
     `Math.random()` per generare la posizione in cui è nascosta la pallina. Per 
     vincere , bisogna indovinare almeno 2 volte su 3.
     
  3. GiocoDadi.java: Un rapido gioco di dadi. L'utente e il Tamagotchi "lanciano" 
     due dadi a testa. Il punteggio (da 1 a 12) viene generato sempre 
     tramite la formula `(int)(Math.random() * 12) + 1`. Vince chi 
     ottiene il totale più alto.

- Integrazione e Bilanciamento nel Loop di Gioco:
  Il menu stampato a video è stato ampliato con tre nuovi tasti di richiamo 
  (T per Tris, B per Bicchieri, L per Lancio dei dadi). Per evitare che l'utente spammi 
  i minigiochi per alzare la felicità senza ritegno, è stato introdotto un bilanciamento 
  rigido sui costi in Energia:
  - Tris (T): Costo altissimo (15 Energia) | Ricompensa altissima (25 Felicità).
  - Bicchieri (B): Costo medio (10 Energia) | Ricompensa media (15 Felicità).
  - Dadi (L): Costo basso (5 Energia) | Ricompensa bassa (10 Felicità).
  Prima di lanciare un gioco, lo switch in `GiocoTamagotchi` controlla che l'animale 
  non sia troppo stanco (es. `energia >= 15`). In caso contrario, spara a video un 
  messaggio di rifiuto ("Il tuo amichetto è troppo stanco per concentrarsi!").

- Salvataggio e Caricamento su File tramite I/O Java:
  È stato implementato un vero e proprio sistema di persistenza dei dati, totalmente 
  slegato dalla logica visiva. Il Tamagotchi non si perde più chiudendo il terminale.
  - L'Interfaccia Salvabile definisce un contratto di due metodi: `serializza()` e 
    `deserializza(String)`. Qualsiasi oggetto di gioco deve saper convertire i propri 
    dati in testo e viceversa.
  - La formattazione scelta in `TamagotchiBase` è una stringa con i dati 
    separati da punto e virgola (`;`). Oltre ai valori ovvi (nome, età, felicità), 
    vengono salvati parametri temporali critici: l'esatto momento dell'ultimo 
    salvataggio (`LocalTime`) e i secondi accumulati in background per la fame e per 
    l'invecchiamento. Questo garantisce che se il programma viene chiuso per 2 ore, 
    alla riapertura il calcolo del tempo riprenda esattamente da dove si era interrotto.
  - La classe `SalvatoreGioco` è un modulo stagno dedicato solo al file system. Sfrutta 
    le classi `BufferedWriter` (con `FileWriter`) per scrivere la lista in memoria 
    su un file fisico denominato `tamagotchi_salvataggi.csv`, e `BufferedReader` (con 
    `FileReader`) per leggere il file riga per riga, ripristinando gli stati passati.

- Evoluzione Dinamica del Ciclo Vitale:
  Il ciclo di vita dell'animale virtuale è stato diviso in tre stadi: "Giovane", 
  "Adulto" e "Vecchio". Invece di usare numeri fissi , il gioco 
  calcola lo stadio a runtime basandosi sulla proporzione `etaMassima / 3`. 
  Quando, durante la funzione `aggiornaStatoTempo()`, scatta il compleanno e l'età 
  avanza, il sistema confronta il vecchio stadio con quello nuovo. Se c'è una 
  differenza, rileva l'evoluzione, avvisa l'utente e richiama in automatico la funzione 
  statica `Disegna.disegna()`, aggiornando immediatamente il disegno.

- Validazione Manuale della Stringa Nome :
  Per evitare nomi vuoti o contenenti caratteri speciali che romperebbero la formattazione 
  , il metodo `chiediNome()` è controllato. Il sistema scompone l'input utente con un ciclo 
  for. Controlla il singolo carattere (char) verificando che il suo valore intero ASCII 
  ricada strettamente nei range delle lettere (A-Z, a-z) o nei range estesi delle lettere 
  accentate (192-255). Se trova un numero, una chiocciola, un più o un cancelletto, 
  invalida il boolean, lancia un messaggio d'errore e costringe l'utente a riprovare.

- Un Motore del Tempo Autonomo e Implacabile:
  I timer non dipendono dai tick o dai clic dell'utente, ma si appoggiano ai cicli di clock 
  del sistema tramite `LocalTime.now()`. La differenza tra l'ultimo evento e l'ora attuale 
  viene calcolata in secondi con `Duration.between`. Questo significa che il tempo 
  scorre sempre, anche mentre l'animale è "parcheggiato" nel Menu Principale. 
  Un Tamagotchi ignorato a lungo potrebbe invecchiare di colpo o morire di inedia 
  appena viene ricaricato e selezionato.


1. SCOPO DEL PROGETTO
----------------------------------------------------------------------------------------------------
L'obiettivo di "Tamagotchi Java" è simulare un' esperienza originale di gioco con un Tamagotchi. 

2. MODELLO DEI DATI, INVARIANTI E GESTIONE DEGLI STATI
----------------------------------------------------------------------------------------------------
La classe astratta `TamagotchiBase` è la superclasse del gioco. Definisce le variabili e 
le costanti che nessuna sottoclasse o utente può violare.

Variabili di Stato (Tutte private):
- fame: Valore da 0 a 100. (Nota: 100 significa sazio, 0 significa affamato/critico).
- eta: Valore intero (inizia da 0, sale col tempo).
- felicita: Valore da 0 a 100 (non uccide l'animale se arriva a 0, lo rende solo depresso).
- energia: Valore da 0 a 100 (usato per giocare. Si ripristina a 100 con la nanna).
- vivo: Booleano. True finché respira, False quando muore. Condizione cardine dei while.
- etaMassima: Limite genetico della specie. 15 per i Gatti, 12 per i Cani, 100 per i Draghi.
- avvisiFame: Contatore. Scatta quando la fame scende sotto il 30. A 3 avvisi scatta la morte.

Cause di Morte Ufficiali (Casi in cui l'amichetto è crepato):
1. Morte per Vecchiaia: Quando `eta >= etaMassima`.
2. Morte per Fame: Se il giocatore ignora i 3 warning di fame critica.
3. Morte per Esplosione : Nutrire un Tamagotchi già sazio (fame + 15 
   che sfora il limite di 100) lo farà letteralmente scoppiare, impostando vivo = false.

3. GESTIONE TEMPO
----------------------------------------------------------------------------------------------------
La simulazione si basa su costanti statiche espresse in secondi reali, 
modificabili solo dai parametri interni della classe:
- SECONDI_PER_ANNO = 15; (Ogni 15 secondi reali scatta un anno di vita)
- SECONDI_PER_FAME = 10; (Ogni 10 secondi reali perde 10 punti fame)
- Decadimento Felicità = 1:1; (Perde 1 punto felicità per ogni secondo esatto trascorso)

4. ARCHITETTURA, GERARCHIA E INTERFACCE 
----------------------------------------------------------------------------------------------------
Il programma non è un minestrone di metodi messi a caso, ma segue un ordinamento logico 
preciso, sfruttando Ereditarietà e Polimorfismo.

4.1 L'Albero Genealogico delle Classi (Ereditarietà)
- Livello Astratto (Il Padre): `TamagotchiBase`
  Contiene tutto il codice riutilizzabile: il respiro, la fame, il sonno, la serializzazione, 
  il calcolo matematico dell'età. Essendo `abstract`, vieta la creazione di un generico 
  animale senza specie. Obbliga i figli a definire come si comportano in base alla loro natura.
- Livello Concreto (I Figli): `TamagotchiGatto`, `TamagotchiCane`, `TamagotchiDrago`.
  Queste classi sono snelle. Estendono (`extends`) il Base. Nel loro costruttore passano 
  il proprio limite vitale (15, 12, 100) tramite `super()`. Infine, sovrascrivono 
  obbligatoriamente (`@Override`) il metodo `gioco()`, stabilendo animazioni testuali e 
  costi energetici unici (es. il Drago sputa fuoco ma consuma ben 30 di energia).

4.2 Il Ruolo delle Interfacce
- Interfaccia `Salvabile`:
  Crea un vincolo. Dice al sistema: "Qualsiasi cosa tu voglia salvare, deve sapere come 
  trasformarsi in una Stringa e come ricostruirsi da essa". Collegata a `TamagotchiBase`.
- Interfaccia `Interattivo`:
  È lo scudo del Controller. Contiene le "firme" di tutti i metodi visivi (menu, input, 
  messaggi). Implementata da `GiocoConsole`. In questo modo, il Main invoca solo 
  `console.mostraMenu()` senza sapere (né curarsi) se sotto ci sia un `System.out.println` 
  o una finestra grafica.
- Interfaccia `Minigiochi`:
  Separa la roba ludica dal gestionale. Implementata anch'essa da `GiocoConsole`. Il Main 
  controlla a runtime se la UI attuale possiede l'espansione dei minigiochi usando 
  `if (console instanceof Minigiochi)`, scongiurando cast errati ed eccezioni a tempo di esecuzione.

5. ANALISI DEI FILE E DESCRIZIONE DEI SINGOLI METODI
----------------------------------------------------------------------------------------------------

5.1 Classe `TamagotchiBase`
- Metodo `Costruttore(...)`: Inizializza i valori base passati dall'esterno. Subito dopo 
  "fotografa" l'orario attuale istanziando l'oggetto `ultimoAggiornamento` tramite 
  `LocalTime.now()`. Da qui parte il timer della vita.
- Metodo `getStadioEvolutivo()`: Restituisce una Stringa. Prende `etaMassima`, la divide 
  per 3 e crea due soglie (il primo terzo e i due terzi). Valuta l'età attuale con un 
  if-else a cascata e ritorna "Giovane", "Adulto" o "Vecchio". Logica puramente matematica 
  che non altera le variabili.
- Metodo `aggiornaStatoTempo()`: Il cuore pulsante del gioco. Se l'animale è morto, fa 
  un return immediato (early exit). Altrimenti, calcola la `Duration`. Aggiorna i famosi 
  accumulatori. Esegue il while per l'invecchiamento. Se supera l'età, spara a log 
  il messaggio di addio e chiama `morte()`. Confronta l'esito di `getStadioEvolutivo()` 
  per intercettare le evoluzioni. Toglie la fame e controlla la soglia di rischio (<=30) 
  aggiornando i warning. Restituisce una stringona di log con tutti i retroscena.
- Metodo `mangia()`: Ripristina la fame. Aggiunge 15 al parametro. Esegue il controllo 
  critico: se la nuova fame è > 100, uccide l'animale all'istante e restituisce il messaggio 
  di esplosione. Altrimenti azzera i warning (`avvisiFame = 0`) e salva l'animale.
- Metodo `dormire()`: Non ha bisogno di tempo reale. Porta semplicemente l'energia a 
  VALORE_MASSIMO (100) con una singola istruzione.
- Metodo astratto `gioco()`: Senza corpo. Lasciato alla discrezione e implementazione 
  delle classi figlie.
- Metodo `serializza()`: Prende le proprietà fisiche (`this.nome`, `this.eta`, ecc.) 
  e le concatena con il carattere `;`. Particolarità: Inserisce come primo elemento 
  il nome dinamico della classe tramite `this.getClass().getSimpleName()`. Questo è 
  vitale per permettere al Parser di capire che razza ricreare.
- Metodo `deserializza(String)`: Esegue il percorso inverso. Prende la riga grezza letta 
  dal file CSV. Usa la funzione `.split(";")` creando un array di stringhe. Utilizza 
  i wrapper `Integer.parseInt()` e `Boolean.parseBoolean()`, oltre a `LocalTime.parse()` 
  per ricreare gli stati esatti pre-chiusura.

5.2 Le Sottoclassi: `TamagotchiGatto`, `TamagotchiCane`, `TamagotchiDrago`
- Override di `gioco()`: Ciascun metodo implementa un semplice costrutto if-else. Verifica 
  che il `getEnergia()` sia maggiore o uguale alla soglia minima richiesta per quell'animale. 
  Se sì, usa `setEnergia` e `setFelicita` applicando la logica di `Math.min()` per 
  evitare sfondamenti oltre il 100, restituendo la stringa testuale e simpatica dell'azione. 
  Se no, ritorna una stringa di stanchezza.

5.3 Classe `SalvatoreGioco` 
- Metodo `salvaPartita(List, String)`: Prende la lista degli animali e il percorso del 
  file. Avvolge l'apertura del `FileWriter` in un costrutto try-with-resources, 
  assicurando che il buffer venga chiuso sempre e comunque. Scorre ogni elemento, 
  richiama `serializza()`, usa `bw.newLine()` per andare a capo e alla fine ritorna 
  vero se ha avuto successo, falso se catcha una `IOException`. Non tocca MAI la console.
- Metodo `caricaPartita(String)`: Istanzia una lista vuota. Apre un `BufferedReader`. 
  Crea un loop `while ((linea = br.readLine()) != null)`. Per ogni riga, splitta il testo. 
  Controlla il primo token (indice 0) con un blocco if-else. Se legge "TamagotchiGatto", 
  crea un Gatto temporaneo (chiamando il costruttore base con valori fittizi). 
  Immediatamente dopo, forza l'animale a ricaricare i propri dati sparandogli addosso 
  la stringa intera con `animale.deserializza(linea)`. Infine, lo aggiunge alla lista. 

5.4 Classe `GiocoConsole` 
- `mostraMenuPrincipale()`: Snocciola le 5 opzioni base usando la stampa a video. Cambia 
  dinamicamente il testo della voce 2 se il boolean `listaVuota` passato dal Main è true.
- `chiediSceltaPrincipale()`, `chiediAzione()`, `chiediSpecie()`: Funzioni di parsing 
  dell'input. Utilizzano lo `Scanner.nextLine()` e ripuliscono gli spazi col `.trim()`. 
  Avvolte in blocchi try-catch per impedire i crash se l'utente digita lettere invece di numeri.
- `chiediNome()`: La muraglia di sicurezza descritta nelle vecchie novità. Usa cicli annidati 
  e validazioni per assicurarsi che i dati siano testuali e puliti.
- `selezionaDaLista()`: Estrae i nomi e li accorpa con gli indici creando un vero e proprio 
  selettore visivo a terminale. Esegue la validazione dei bounds per impedire `IndexOutOfBounds`.
- I tre metodi interfaccia `Tris()`, `Bicchieri()`, `Dadi()`: Semplici proxy che passano 
  il riferimento allo scanner e invocano i metodi statici delle rispettive classi dei minigiochi.

5.5 Le Tre Classi dei Minigiochi (`GiocoTris`, `GiocoBicchieri`, `GiocoDadi`)
- Il pattern è identico per tutti e tre. Dispongono di un singolo metodo pubblico statico 
  `gioca(Scanner)`. Ricevono lo Scanner dalla Console (evitando così conflitti per l'apertura 
  e chiusura di flussi di input multipli). 
- `GiocoTris`: Dispone di metodi privati ausiliari come `stampaGriglia()`, `mossaValida()`, 
  `eseguiMossa()`, `controllaVittoria()` e `controllaPareggio()`. La logica di scorrimento 
  degli array multidimensionali controlla che il char inserito non sia già un simbolo 'X' o 'O'.
- `GiocoBicchieri`: Cicla un for da 1 a 3. Raccoglie l'input, usa il cast a int di 
  `Math.random() * 3 + 1`. Valuta i match incrementando la variabile intera `vittorie`.
- `GiocoDadi`: Esegue il random di `Math.random() * 12 + 1` su due variabili distinte. 
  Applica la logica basilare del "Maggiore, Minore, Uguale".
Tutte e tre le classi concludono restituendo una Stringa formattata contenente l'esito 
del gioco, il feedback e le emoji, senza sporcare le logiche dei parametri vitali del Tamagotchi 
(che vengono invece gestite in sicurezza nel Controller principale).

5.6 La Classe `Disegna` (Il Pennello ASCII)
- `disegna(TamagotchiBase animale)`: Un concentrato di condizionali. Apre valutando la 
  natura dell'animale tramite il comando `instanceof`. Dopodiché, raccoglie in una variabile 
  il suo `getStadioEvolutivo()`. Accedendo agli if interni, seleziona una tra le 9 
  lunghissime stringhe Text-Block formattate in ASCII Art. Usa un elementare `System.out.println` 
  per far comparire l'animale a schermo in tutto il suo splendore retrò.

5.7 La Classe `GiocoTamagotchi` 
  -Le seguenti operazioni sono state spostate in GiocoConsole , all'interno di GiocoTamagotchi
   vi è presente solo il metodo avviaGioco() e nient'altro.

- `main(String[] args)`: Il core d'ingresso. Inizializza tutto: una nuova `GiocoConsole` 
  (mascherata come `Interattivo`), un nuovo `SalvatoreGioco`, e l'ArrayList vuota che 
  farà da magazzino. Avvia il loop `while(programmaAttivo)`. Tramite uno Switch-Case a 
  5 vie, dirotta i flussi: 
  - Case 1: Crea la vita e l'aggiunge in Array.
  - Case 2: Impedisce le giocate a lista vuota, altrimenti apre il sub-loop della singola partita.
  - Case 3 e 4: Pilotano il ponte verso il `SalvatoreGioco`.
  - Case 5: Setta la flag false e uccide l'applicativo.
- `eseguiPartita(...)`: È un metodo ausiliario privato. Costruisce un secondo `while` che gira 
  esclusivamente finché l'animale selezionato vive e il giocatore non richiede la fuga (inGioco). 
  All'inizio di ogni frame del while, chiama l'implacabile `aggiornaStatoTempo()`. Cattura la 
  sua stringa e la stampa a video. Controlla tramite `contains("*** EVOLUZIONE!")` se c'è 
  bisogno di ridisegnare il modello grafico. Poi scende nello switch delle azioni, gestendo 
  l'interazione con l'utente e applicando bonus e malus in tempo reale, specialmente intercettando 
  i tasti dei minigiochi (T, B, L) e maneggiando direttamente `setEnergia` e `setFelicita`.


6. FLUSSO DI ESECUZIONE E RAPPRESENTAZIONE DELL'INTERFACCIA
----------------------------------------------------------------------------------------------------

6.1 Diagramma del Flusso Base:
  [AVVIO APP] -> Inizializzazione Strutture Dati e Scanner.
       |
       +---> [MENU PRINCIPALE (5 Scelte)]
             |
             +-> (1) Crea: Chiede Nome (ciclo validazione) -> Chiede Specie -> Costruttore -> Add in List.
             |
             +-> (3) Salva: Estrae tutti gli stati e li scrive su CSV -> Ritorna al Menu.
             |
             +-> (4) Carica: Legge CSV -> Ricostruisce gli oggetti -> Sovrascrive List -> Ritorna.
             |
             +-> (2) Gioca: Elenca gli Animali (ciclo scorrimento ArrayList).
                     |
                     +-> Selezione valida -> Entra nel [LOOP PARTITA SINGOLA]
                                                   |
                                                   +-> Ricalcolo Tempo Background.
                                                   +-> Controllo Evoluzioni o Morti improvvise.
                                                   +-> Menu Azioni.
                                                   +-> Svolgimento Azione o Minigioco.
                                                   +-> Se animale muore -> Remove da List -> Ritorna al Menu Principale.
                                                   +-> Se (E) Esci -> Ritorna al Menu Principale.

6.2 Struttura Grafica del Menu Principale (Come appare su console):
  === MENU PRINCIPALE ===
  1. Crea un nuovo Tamagotchi
  2. Seleziona un Tamagotchi con cui giocare
  3. Salva la partita in corso
  4. Carica la partita salvata
  5. Smetti di giocare

  Scegli un'opzione: _

6.3 Struttura Grafica del Menu di Gioco (L'Hub Centrale):
  --- TAMAGOTCHI ---
   Visualizza Stato    (S)
   Coccola             (C)
   Dagli da mangiare   (M)
   Gioca con lui       (G)
   Minigioco Tris      (T)
   Minigioco Bicchieri (B)
   Minigioco Dadi      (L)
   Fallo dormire       (D)
   Torna al menu       (E)

6.4 Struttura Grafica del Resoconto (Il Check dello Stato, Lettera S):
  --- STATO DI REX ---
  Stadio:    Adulto
  Età:       5 / 12 anni
  Fame:      85 / 100
  Felicità:  90 / 100
  Energia:   60 / 100
  Avvisi:    0 / 3
  In vita:   Sì
  -------------------------
====================================================================================================
*/