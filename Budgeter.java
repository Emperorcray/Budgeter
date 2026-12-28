// Name: Onosetale Eboh
// Lab: Final Project - Budgeter

import java.util.Scanner;


// This a a budgeter built specifically to help workers plan on how to save and invest in order to be financially stable
public class Budgeter {
    
    // 1D arrays: category names and their matching pecentages/amounts.
    static final String[] Categories = {"Bills & Needs", "Savings", "Investing", "Wants / Fun"};


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("YOUR PERSONAL BUDGETER ");

        // Asks the user for their Full Nmae
        System.out.println("Enter Your Full Name: ");
        String name = input.nextLine();

        // Asks the user for their Occupation
        System.out.println("Enter your Occupation: ");
        String job = input.nextLine();

        // Asks the user for their monthly gross salary
        double salary = realNumber(input, "Enter your gross Monthly Salary(before taxes): $");

        // Asks the user for their teax percentage rate
        double taxRate = taxPercent(input, "Enter your tax rate (0-100%): ");

        // Asks the user for their monthly bills
        double monthlyBills = realNumber(input, "Enter your actual monthly bills & needs: $");

        // Calculations for the monthly net salary after taxes
        double tax = salary * (taxRate / 100.0);
        double netIncome = salary - tax;

        // The percentage per category
       double[] percents = getAllocation(netIncome);

        // The amount in dollars per category
        double[] amounts = calculateAmounts(netIncome, percents);

        // Final Output
        System.out.println();
        System.out.println("Budget for " + name + " (" + job + ")");
        System.out.println();
        System.out.println("Gross Salary: $" + salary);
        System.out.println("Taxes: " + tax);
        System.out.println("Take-home pay: " + netIncome);

        printBudget(percents, amounts);
        printFinancialStatus(monthlyBills, amounts[0], netIncome);

        double[][] projection = buildProjection(amounts[1], amounts[2]);
        printProjection(projection);

        input.close();
        
    }

    // If the user add a number less than or equal zero, it will keep asking the user for a number greater than zero
    public static double realNumber(Scanner input, String PROMPT) {
        double value = -1;
        while (value <= 0) {
            System.out.println(PROMPT);
            if (input.hasNextDouble()) {
                value = input.nextDouble();
                if (value <= 0) {
                    System.out.println("Please enter a number greater than 0");
                }
            } else {
                System.out.println("Please enter an actual number");
                input.next();
            }
        }


        input.nextLine();
        return value;
    }

    // Asks the user to enter a percent from 0 t0 100 incase they enter the wrong value
    public static double taxPercent(Scanner input, String PROMPT) {
        double value = -1;
        while (value < 0 || value > 100) {
            System.out.println(PROMPT);
            if (input.hasNextDouble()) {
                value = input.nextDouble();
                if (value < 0 || value > 100) {
                    System.out.println("Please enter a value between 0 and 100.");
                }
            } else {
                System.out.println("Please enter a number");
                input.next();
            }
        }

        input.nextLine();
        return value;
    }


    // Chooses budget percentages based on take-home pay (complex selection). 
    public static double[] getAllocation(double netIncome) {
        double[] p = new double[4];
        if (netIncome < 2000) {

            // Lower income: most money goes to needs
            p[0] = 65; p[1] = 10; p[2] = 5;  p[3] = 20;
        } else if (netIncome < 5000) {

            // Middle income: classic 50/30/20-style split
            p[0] = 50; p[1] = 20; p[2] = 10; p[3] = 20;
        } else if (netIncome < 10000) {
            p[0] = 45; p[1] = 20; p[2] = 20; p[3] = 15;
        } else {

            // Higher income: build wealth faster
            p[0] = 35; p[1] = 25; p[2] = 25; p[3] = 15;
        }
        return p;
    }


    // Turns percentages into dollar amounts.
    public static double[] calculateAmounts(double netIncome, double[] percents) {
        double[] amounts = new double[percents.length];
        for (int i = 0; i < percents.length; i++) {
            amounts[i] = netIncome * (percents[i] / 100.0);
        }
        return amounts;
    }


    // Prints each category with its percent and dollar amount. 
    public static void printBudget(double[] percents, double[] amounts) {
        System.out.println("Recommended Monthly Budget:");
        for (int i = 0; i < Categories.length; i++) {
            System.out.printf("  %-15s %5.1f%%   $%,10.2f%n", Categories[i], percents[i], amounts[i]);
        }
        System.out.println();
    }


    // Compares real bills to the recommended amount and gives feedback. 
    public static void printFinancialStatus(double actualBills, double recommendedNeeds, double netIncome) {
        double billPercent = (actualBills / netIncome) * 100;
        System.out.printf("Your bills & needs use %.1f%% of your take-home pay.%n", billPercent);

        if (actualBills > netIncome) {
            System.out.println("STATUS: DANGER - your bills are more than you earn! Cut expenses or raise income.");
        } else if (actualBills > recommendedNeeds) {
            System.out.printf("STATUS: WARNING - you're $%.2f over the recommended amount. "
                    + "Savings and investing may suffer.%n", actualBills - recommendedNeeds);
        } else if (actualBills >= recommendedNeeds * 0.8) {
            System.out.println("STATUS: GOOD - your bills fit within your budget.");
        } else {
            double extra = recommendedNeeds - actualBills;
            System.out.printf("STATUS: GREAT - you have $%.2f extra each month to save or invest!%n", extra);
        }
        System.out.println();
    }


    public static double[][] buildProjection(double monthlySaving, double monthlyInvesting) {
        double[][] table = new double[12][2];
        double monthlyGrowth = 0.07 / 12.0;
        double saved = 0;
        double invested = 0;

        for (int month = 0; month < 12; month++) {
            saved += monthlySaving;
            invested = (invested + monthlyInvesting) * (1 + monthlyGrowth);
            table[month][0] = saved;
            table[month][1] = invested;
        }
        return table;
    }


    // Prints the 12-month projection table. 
    public static void printProjection(double[][] table) {
        System.out.println("12-Month Projection (investments assume 7% yearly return):");
        System.out.printf("%-8s %-14s %-14s%n", "Month", "Total Saved", "Total Invested");
        for (int m = 0; m < table.length; m++) {
            System.out.printf("%-8d $%-13.2f $%-13.2f%n", m + 1, table[m][0], table[m][1]);
        }
        System.out.printf("%nAfter one year you could have $%,.2f in total. Keep it up!%n",
                table[11][0] + table[11][1]);
    }
}
