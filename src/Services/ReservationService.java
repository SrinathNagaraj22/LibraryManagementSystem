package Services;

import Entity.Patron;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class ReservationService {

    private HashMap<String, Queue<Patron>> reservationMap;

    public ReservationService() {
        reservationMap = new HashMap<>();
    }
    public void reserveBook(String isbn, Patron patron) {
        Queue<Patron> queue = reservationMap.get(isbn);
        if (queue == null) {
            queue = new LinkedList<>();
            reservationMap.put(isbn, queue);
        }
        queue.offer(patron);
    }
    public Patron getNextPatron(String isbn) {
        Queue<Patron> queue = reservationMap.get(isbn);
        if (queue == null || queue.isEmpty()) {
            return null;
        }
        return queue.poll();
    }
}