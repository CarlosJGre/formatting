package bsu.edu.cs222;

import java.util.ArrayList;

public class Print {

    public static void printTaskList(ArrayList<Object> tskArr){

        int i;

        for (i = 0; i <= tskArr.size(); i++) {

            System.out.println("Task: " + tskArr.get(i) + " Day: " + tskArr.get(i + 1) + "\n");

        }

        System.out.println("-----Task List Printed-----");

        UserInputs.askToAdd();

    }
}
