# package actor

Actor-Framework und zugehörige Aktoren
AbstractActor
Actor
ActorContext
MessageProcessor
Writer
Reader
AskWithStream
ActorSystem


    Aufgabe1:
Actor Model:
 Im Actor Model werden die Anwendungen in kleinere Einheiten aufgeteilt.
jede actor arbeitet unabhängig und ohne hemeinsame Speicherbereich.
Die wichtige Prinzipien sind:
- Actors tauschen sich gegenseitig durch Nachrichten (Die nachrichten werden in FIFO system bearbietet)
- Wenn die Nachrichten geschickt werden, wird es in der Regel nicht auf die antwort 
 sondern arbeiten de halt weiter. Callbacks --> Antworten
 Die Actore sind wie kleine Programme, die halt über die Nachrichten mit einander kommunizieren

1.1
synchronized : sorgt dafür, dass die Threads nicht  gleichzeitig auf den Code zugriff bekomen
wenn ein Thread schon beim ausführen dabei ist, müssen die anderen threads warten bis er fetig ist,
somit entsteht auch keine fehler

1.2
Die Methode tell() sorgt dafür, dass nachrichten an Actoren geschickt werden
wenn mehrere Threads versuchen das gleiche zu tun, um den nachricht auf der Warteschlange zu schreiben,
kann sein, dass die Nachrichten verloren gehen oder durcheinander bringen.


Was ist ein ExecutorService?
ist eine Schnittstelle in java , die die Verwaltung und Steuerung verschiedener arten von Threads_pool ermöglicht.
Dadurch können die Entwickler aufgaben asynchron im Hintergrund ausführen.
bz. wie  shutdown um den Programm zu beenden.



Was ist ein Daemon-Thread?
ist ein Hintergrund Thread, der automatisch beendet wird, sobald 
alle User Threads im Programm fertig sind oder das Programm beendet wird.
gegeingt für Logging oder Überwachung


Was ist ein User-Thread?
ist ein reguläre Thread, den das Programm starten und solange läuft bis es beendet wird.
Das Programm wird blockiert solnage sie laufen und bleibt bestehen bis die usern das ende eereicht haben.


Was ist ein Semaphor?
Durch Semphor kann man die gemeinsame nutzung von ressourcen durch mehrehr Prozessen steuern
Zähler zeigt wie viele zugriffe erlaubt sind.
wenn win ressorce durch ein Prozess benutzt wird, wird sich die Zähler verringern
und andersrum wenn ein prozess fertig ist, wird sich erhöhen




Warum verwendet das Ping-Pong-Beispiel ein Semaphor?
in dem Beispiel werden Semphor verwendet, damit das Spiel sich nicht sehr schnell beendet,
wartet bis das Spiel vollständig abgeschlossen ist.
Der Hauptprogramm wird mit semphore.acquire() blockiert
und das Spiel wird gestart und läuft ind Actor Threads 
am ende das Spiel wird im Actor semphore.release ausgerufen, um das warten des programmas aufzuheben.
Dadurch wird ein Kontrollierte beendinugn zwischen HauptThread und actorThread gewähleistet
