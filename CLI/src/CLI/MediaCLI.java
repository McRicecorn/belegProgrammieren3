package CLI;


//2 Beobachter (nicht Teil der GL):
//1. Meldung, wenn 90% der Kapazität überschritten
//2. Meldung, wenn Änderung an vorhandenen Tags

//UI ist zustandsbasiert(CRUD)
//Jeder Befehl mit Zeilenwechsel abgeschlossen
//Menüführung, insbesondere mit mehreren Tokens, nicht erwünscht
//Bedienfehler soll keine unkontrolliertren Zustände erzeugen

//Anwendungstart sollen die Argumente ausgelesen werden
//Zahl == Kapazität, TCP oder UDP -> Client als entsprechendes Protokoll starten
//kann davon ausgehen, dass Server bereits läuft und an ihm die Kapazität gesetzt wurde

//Befehlssätze
// :c Wechsel in den Einfügemodus
// :r Wechsel in den Anzeigemodus
// :u Wechsel in den Änderungsmodus
// :d Wechsel in den Löschmodus
// :p Wechsel in den Persistenzmodus
// :x beendet die Anwendung


public class MediaCLI {
}
