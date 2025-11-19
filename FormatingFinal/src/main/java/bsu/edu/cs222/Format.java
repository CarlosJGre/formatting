package bsu.edu.cs222;

import java.util.ArrayList;

public class Format {
    public static void formatTaskList(ArrayList<Object> tskArr, ArrayList<Object> taskName, ArrayList<Object> taskDay) {

        int i;
        int j;

        //replaces the days with numbers to more easily format the list in time order
        for( i = 0; i <= taskDay.size(); i++) {
            if (taskDay.get(i).equals("Monday")) {
                taskDay.remove(i);
                taskDay.set(i,1);
            }
            else if (taskDay.get(i).equals("Tuesday")) {
                taskDay.remove(i);
                taskDay.set(i,2);
            }
            else if (taskDay.get(i).equals("Wednesday")) {
                taskDay.remove(i);
                taskDay.set(i,3);
            }
            else if (taskDay.get(i).equals("Thursday")) {
                taskDay.remove(i);
                taskDay.set(i,4);
            }
            else if (taskDay.get(i).equals("Friday")) {
                taskDay.remove(i);
                taskDay.set(i,5);
            }
            else if (taskDay.get(i).equals("Saturday")) {
                taskDay.remove(i);
                taskDay.set(i,6);
            }
            else {
                taskDay.remove(i);
                taskDay.set(i,7);
            }

        }

        //formats the array to be in order
        for ( i = 0; i <= taskName.size(); i++ ) {
            for ( j = 1; j <= taskName.size(); j++) {
                if (taskDay.get(j) < taskDay.get(i)) {
                }


            }
        }

        //changes the numbers back to days for the print
        for( i = 0; i <= taskDay.size(); i++) {
            if (taskDay.get(i).equals(1)) {
                taskDay.remove(i);
                taskDay.set(i,"Monday");
            }
            else if (taskDay.get(i).equals(2)) {
                taskDay.remove(i);
                taskDay.set(i,"Tuesday");
            }
            else if (taskDay.get(i).equals(3)) {
                taskDay.remove(i);
                taskDay.set(i,"Wednesday");
            }
            else if (taskDay.get(i).equals(4)) {
                taskDay.remove(i);
                taskDay.set(i,"Thursday");
            }
            else if (taskDay.get(i).equals(5)) {
                taskDay.remove(i);
                taskDay.set(i,"Friday");
            }
            else if (taskDay.get(i).equals(6)) {
                taskDay.remove(i);
                taskDay.set(i,"Saturday");
            }
            else {
                taskDay.remove(i);
                taskDay.set(i,"Sunday");
            }

        }

        tskArr.remove(taskName);
        tskArr.remove(taskDay);

        for (i = 0; i < taskName.size(); i++) {

            tskArr.add(taskName.get(i));
            tskArr.add(taskDay.get(i));
        }


    }
}
