package bsu.edu.cs222;

import java.util.ArrayList;
import java.util.Scanner;


public class UserInputs {

    static Scanner scan = new Scanner (System.in);

    public static ArrayList<Object> taskName = new ArrayList<>();
    public static ArrayList<Object> taskDay = new ArrayList<>();

    public static ArrayList<Object> tskArr = new ArrayList<>();


    public static void askToAdd() {

        System.out.println("Do you wish to add to your Task List?\nY/N");
        String userChoice = scan.next();
        if((userChoice.equals("Y")) || (userChoice.equals("y"))) {
            tskArrAdd();
        } else if ((userChoice.equals("N")) || (userChoice.equals("n"))) {
            System.out.println("Exiting Program.");
        }
        else {
            System.out.println("Please enter Y/N");
            askToAdd();
        }
    }

    private static void tskArrAdd() {

        System.out.println("Give Task Name: ");
        String userTask = scan.next();
        taskName.add(userTask);

        System.out.println("Give Day of Task: ");
        String userDay = scan.next();
        taskDay.add(userDay);

        tskArr.remove(taskName);
        tskArr.add(taskName);
        tskArr.remove(taskDay);
        tskArr.add(taskDay);

        Format.formatTaskList(tskArr,taskName,taskDay);

        Print.printTaskList(tskArr);


    }
}
