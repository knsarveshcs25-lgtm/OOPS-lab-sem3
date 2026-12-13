package lab8;

class BusReservation {
    private boolean isSeatBooked = false;
    private final int seatNumber;

    public BusReservation(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    // 1. UNSYNCHRONIZED METHOD: Prone to race conditions
    public void bookSeatUnsynchronized(String customerName) {
        System.out.println(customerName + " is checking availability for Seat " + seatNumber + "...");
        
        if (!isSeatBooked) {
            // Simulate network or database processing delay
            try {
                Thread.sleep(100); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            isSeatBooked = true;
            System.out.println("SUCCESS: " + customerName + " booked Seat " + seatNumber + ".");
        } else {
            System.out.println("FAILED: Seat " + seatNumber + " is already booked. Sorry, " + customerName + ".");
        }
    }

    // 2. SYNCHRONIZED METHOD: Thread-safe access
    public synchronized void bookSeatSynchronized(String customerName) {
        System.out.println(customerName + " is checking availability for Seat " + seatNumber + "...");
        
        if (!isSeatBooked) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            isSeatBooked = true;
            System.out.println("SUCCESS: " + customerName + " booked Seat " + seatNumber + ".");
        } else {
            System.out.println("FAILED: Seat " + seatNumber + " is already booked. Sorry, " + customerName + ".");
        }
    }
}

class CustomerThread extends Thread {
    private final BusReservation bus;
    private final String customerName;
    private final boolean useSync;

    public CustomerThread(BusReservation bus, String customerName, boolean useSync) {
        this.bus = bus;
        this.customerName = customerName;
        this.useSync = useSync;
    }

    @Override
    public void run() {
        if (useSync) {
            bus.bookSeatSynchronized(customerName);
        } else {
            bus.bookSeatUnsynchronized(customerName);
        }
    }
}

public class lab8{
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== SIMULATION 1: WITHOUT SYNCHRONIZATION (RACE CONDITION) ===");
        BusReservation bus1 = new BusReservation(10);
        
        CustomerThread c1 = new CustomerThread(bus1, "Alice", false);
        CustomerThread c2 = new CustomerThread(bus1, "Bob", false);
        CustomerThread c3 = new CustomerThread(bus1, "Charlie", false);

        c1.start();
        c2.start();
        c3.start();

        // Wait for all threads in Simulation 1 to finish before starting Simulation 2
        c1.join();
        c2.join();
        c3.join();

        System.out.println("\n=== SIMULATION 2: WITH SYNCHRONIZATION (THREAD-SAFE) ===");
        BusReservation bus2 = new BusReservation(10);
        
        CustomerThread c4 = new CustomerThread(bus2, "Alice", true);
        CustomerThread c5 = new CustomerThread(bus2, "Bob", true);
        CustomerThread c6 = new CustomerThread(bus2, "Charlie", true);

        c4.start();
        c5.start();
        c6.start();
        c4.join();
        c5.join();
        c6.join();
        System.out.println("\nKN Sarvesh Kumar\n1WN25CS104");
    }
}
