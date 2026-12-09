package lab12;


import java.util.*;

class Student
{
    String USN;
    String Name;
    String Branch;
    double CGPA;

    Student(String USN, String Name, String Branch, double CGPA)
    {
        this.USN = USN;
        this.Name = Name;
        this.Branch = Branch;
        this.CGPA = CGPA;
    }

    void display()
    {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Branch: " + Branch);
        System.out.println("CGPA: " + CGPA);
        System.out.println("---------------------");
    }
}

public class lab12
{
    public static void main(String args[])
    {
        ArrayList<Student> list = new ArrayList<Student>();

        HashMap<String, Student> map =
            new HashMap<String, Student>();

        Scanner sc = new Scanner(System.in);

        int choice;
        String usn, name, branch;
        double cgpa;

        do
        {
            System.out.println("\n--- COLLEGE PLACEMENT SYSTEM ---");
            System.out.println("1. Register Student");
            System.out.println("2. Search Student by USN");
            System.out.println("3. Remove Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice)
            {
                case 1:
                    System.out.print("Enter USN: ");
                    usn = sc.nextLine();

                    if(map.containsKey(usn))
                    {
                        System.out.println("Student already registered.");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    name = sc.nextLine();

                    System.out.print("Enter Branch: ");
                    branch = sc.nextLine();

                    System.out.print("Enter CGPA: ");
                    cgpa = sc.nextDouble();

                    Student s = new Student(usn, name, branch, cgpa);

                    list.add(s);
                    map.put(usn, s);

                    System.out.println("Student registered successfully.");
                    break;

                case 2:
                    System.out.print("Enter USN to search: ");
                    usn = sc.nextLine();

                    if(map.containsKey(usn))
                    {
                        System.out.println("Student Found:");
                        map.get(usn).display();
                    }
                    else
                    {
                        System.out.println("Student not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter USN to remove: ");
                    usn = sc.nextLine();

                    if(map.containsKey(usn))
                    {
                        Student removed = map.remove(usn);
                        list.remove(removed);

                        System.out.println("Student removed successfully.");
                    }
                    else
                    {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    System.out.println("\n--- REGISTERED STUDENTS ---");

                    if(list.isEmpty())
                    {
                        System.out.println("No student records available.");
                    }
                    else
                    {
                        Iterator<Student> itr = list.iterator();

                        while(itr.hasNext())
                        {
                            Student st = itr.next();
                            st.display();
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting College Placement System.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while(choice != 5);
        System.out.println("\nKN Sarvesh Kumar\n1WN25CS104");
        sc.close();
    }
}
