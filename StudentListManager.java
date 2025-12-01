
import java.util.ArrayList;
import java.util.Scanner;

public class StudentListManager {

    public static void main(String[] args) {
        int choice;
        ArrayList<String>students=new ArrayList<>();
        Scanner sc=new Scanner(System.in);
       do{
        System.out.println("\n student list manager");
        System.out.println("1.add student");
        System.out.println("2.remove student");
        System.out.println("3.search student");
        System.out.println("0.exit");
        choice= sc.nextInt();
        sc.nextLine();
        switch (choice) {
            case 1:
            System.out.println("enter student name");
            String name=sc.nextLine();
            students.add(name);
            System.out.println( name + "was added");
                
                break;
            case 2:
            System.out.println("enter name for remove the name");
            String removename=sc.nextLine();
            if(students.remove(removename)){
                System.out.println(removename +"was removed");
            }
            else{
                System.out.println(removename +"not found");
            }
               break;
            case 3:
            System.out.println("entername for search");
            String searchname=sc.nextLine();
            if(students.contains(searchname)){
                System.out.println(searchname +"name was listed");
            }
            else{
                System.out.println( searchname+"not found");
            }
            break;
            case 4:
            System.out.println("students are: "+ students);
            break;
            case 0:
            System.out.println("exiting program");
            break;


            default:
            System.out.println("invalid choice");
                break;
        }

       } while (choice!=0);
 sc.close();

        
       
    }
}