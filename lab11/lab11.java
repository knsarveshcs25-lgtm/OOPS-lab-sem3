package lab11;
import java.util.*;

public class lab11
{
    public static void main(String args[])
    {
        LinkedList<String> stops = new LinkedList<String>();

        Scanner sc = new Scanner(System.in);

        int choice, pos;
        String stop;

        do
        {
            System.out.println("\n--- BUS ROUTE MANAGEMENT ---");
            System.out.println("1. Add at Beginning");
            System.out.println("2. Add at End");
            System.out.println("3. Add at Position");
            System.out.println("4. Remove by Name");
            System.out.println("5. Remove by Position");
            System.out.println("6. Search Stop");
            System.out.println("7. Display Route");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice)
            {
                case 1:
                    System.out.print("Enter bus stop: ");
                    stop = sc.nextLine();

                    stops.addFirst(stop);
                    System.out.println("Stop added at beginning.");
                    break;

                case 2:
                    System.out.print("Enter bus stop: ");
                    stop = sc.nextLine();

                    stops.addLast(stop);
                    System.out.println("Stop added at end.");
                    break;

                case 3:
                    System.out.print("Enter position: ");
                    pos = sc.nextInt();
                    sc.nextLine();

                    if(pos >= 1 && pos <= stops.size() + 1)
                    {
                        System.out.print("Enter bus stop: ");
                        stop = sc.nextLine();

                        stops.add(pos - 1, stop);
                        System.out.println("Stop added successfully.");
                    }
                    else
                    {
                        System.out.println("Invalid position.");
                    }
                    break;

                case 4:
                    System.out.print("Enter stop name to remove: ");
                    stop = sc.nextLine();

                    if(stops.remove(stop))
                        System.out.println("Stop removed successfully.");
                    else
                        System.out.println("Bus stop not found.");
                    break;

                case 5:
                    System.out.print("Enter position to remove: ");
                    pos = sc.nextInt();

                    if(pos >= 1 && pos <= stops.size())
                    {
                        stops.remove(pos - 1);
                        System.out.println("Stop removed successfully.");
                    }
                    else
                    {
                        System.out.println("Invalid position.");
                    }
                    break;

                case 6:
                    System.out.print("Enter stop to search: ");
                    stop = sc.nextLine();

                    if(stops.contains(stop))
                        System.out.println("Bus stop found.");
                    else
                        System.out.println("Bus stop not found.");
                    break;

                case 7:
                    System.out.println("Complete Bus Route:");

                    if(stops.isEmpty())
                        System.out.println("No bus stops available.");
                    else
                        System.out.println(stops);
                    break;

                case 8:
                    System.out.println("Exiting Bus Route System.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while(choice != 8);
        System.out.println("\nKN Sarvesh Kumar\n1WN25CS104");
        sc.close();
    }
}
