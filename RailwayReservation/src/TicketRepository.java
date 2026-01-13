import java.util.*;

public class TicketRepository {
    static final int CONFIRMED_LIMIT = 63;
    static final int RAC_LIMIT = 18;
    static final int WAITING_LIMIT = 10;

    List<Passenger> confirmed = new ArrayList<>();
    Queue<Passenger> rac = new LinkedList<>();
    Queue<Passenger> waiting = new LinkedList<>();
    List<Passenger> children = new ArrayList<>();

    Map<Integer, Passenger> passengerMap = new HashMap<>();
}
