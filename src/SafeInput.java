import java.util.Scanner;

public class SafeInput {

public static String getNonZeroLenString(Scanner pipe, String prompt){

    String retString = "";

    do {
        System.out.print("\n" + prompt + ": ");
        retString = pipe.nextLine();
        if (retString.length() == 0) {
            System.out.println("You MUST enter a name.");
        }

    } while (retString.length() == 0);

    return retString;

}


    public static int getInt(Scanner pipe, String prompt) {

        int retValue = 0;
        boolean validInput = false;

        do {
            System.out.print("\n" + prompt + ": ");

            if (pipe.hasNextInt()) {
                retValue = pipe.nextInt();
                validInput = true;
            } else {
                System.out.println("Invalid input! Enter a whole number.");
            }

            pipe.nextLine();

        } while (!validInput);

        return retValue;
    }



    public static double getDouble(Scanner pipe, String prompt) {

        double retValue = 0;
        boolean validInput = false;

        do {
            System.out.print("\n" + prompt + ": ");

            if (pipe.hasNextDouble()) {
                retValue = pipe.nextDouble();
                validInput = true;
            } else {
                System.out.println("Invalid input! Enter a number.");
            }

            pipe.nextLine();

        } while (!validInput);

        return retValue;
    }

    public static int getRangedInt(Scanner pipe, String prompt,
                                   int low, int high) {

        int retValue = 0;
        boolean validInput = false;

        do {
            System.out.print("\n" + prompt + " [" + low
                    + " - " + high + "]: ");

            if (pipe.hasNextInt()) {

                retValue = pipe.nextInt();

                if (retValue >= low && retValue <= high) {
                    validInput = true;
                } else {
                    System.out.println(
                            "Invalid input! Number must be between "
                                    + low + " and " + high + ".");
                }

            } else {
                System.out.println(
                        "Invalid input! Enter a whole number.");
            }

            pipe.nextLine();

        } while (!validInput);

        return retValue;
    }


    public static double getRangedDouble(Scanner pipe, String prompt,
                                         double low, double high) {

        double retValue = 0;
        boolean validInput = false;

        do {
            System.out.print("\n" + prompt + " [" + low
                    + " - " + high + "]: ");

            if (pipe.hasNextDouble()) {

                retValue = pipe.nextDouble();

                if (retValue >= low && retValue <= high) {
                    validInput = true;
                } else {
                    System.out.println(
                            "Invalid input! Number must be between "
                                    + low + " and " + high + ".");
                }

            } else {
                System.out.println(
                        "Invalid input! Enter a valid number.");
            }

            pipe.nextLine();

        } while (!validInput);

        return retValue;
    }


    public static boolean getYNConfirm(Scanner pipe, String prompt) {

        String response = "";
        boolean retValue = false;
        boolean validInput = false;

        do {
            System.out.print("\n" + prompt + " [Y/N]: ");

            response = pipe.nextLine();

            if (response.equalsIgnoreCase("Y") ||
                    response.equalsIgnoreCase("YES")) {

                retValue = true;
                validInput = true;

            } else if (response.equalsIgnoreCase("N") ||
                    response.equalsIgnoreCase("NO")) {

                retValue = false;
                validInput = true;

            } else {
                System.out.println(
                        "Invalid input! Please enter Y or N.");
            }

        } while (!validInput);

        return retValue;
    }


    public static String getRegExString(Scanner pipe, String prompt,
                                        String regEx) {

        String retString = "";
        boolean validInput = false;

        do {
            System.out.print("\n" + prompt + ": ");

            retString = pipe.nextLine();

            if (retString.matches(regEx)) {
                validInput = true;
            } else {
                System.out.println(
                        "Invalid input! Please try again.");
            }

        } while (!validInput);

        return retString;
    }


}