package ui;

import model.Event;
import model.EventLog;

// REFERENCE: ScreenPrinter class in AlarmSystem
// Represents an event log printer which prints the event log to the console
public class EventLogPrinter {

    // EFFECTS: prints the event log to the console
    public void printLog(EventLog eventLog) {
        for (Event event : eventLog) {
            System.out.println(event.toString() + "\n");
        }
    }

}
