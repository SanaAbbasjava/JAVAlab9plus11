import java.io.File;
import java.io.IOException;
import java.util.Scanner;
/**
 * The SalesAnalysis class reads sales information
 * from a file that processes sales information 
 * from a file and calculates weekly and monthly sales.
 *
 * @author Sana Abbas
 * @since 12/12/26
 * @version 21.0.6
 */
public class SalesAnalysis
{
    //stores number of weeks of sales information using int (so whole number)
    // so four weeks being processed
    //using static as variable belongs to class 
    //Number of weeks being processed and thats gona be final
    public static final int WEEKS_IN_MONTH = 4;

    /**
    *Instance variables belonging to SalesAnalysis object
    *weeklyTotal is the name of the array as our program needs
    *to store the total sales for each week in an array. 
    *we use lineNumber to track the next array position
    *as inputFile stores the file name so the program
    *will know which file is being read
    */
    private double[] weeklyTotal;
    private int lineNumber;
    private String inputFile;

    /**
     * creating a SalesAnalysis object that passes the users file
     * path in the constructor 
     * 1." inputFile = fileName;": saves the file name into the instance variable
     * 2."weeklyTotal = new double[WEEKS_IN_MONTH];": creates array with 4 positions
     * 3."lineNumber = 0;":initializes array position tracker
     * @param fileName the name or path of the sales data file
     * 
     */
    public SalesAnalysis(String fileName)
    {
        inputFile = fileName;
        weeklyTotal = new double[WEEKS_IN_MONTH];
        lineNumber = 0;
    }

    /**
     * 
     * this method is for reading the sales file using fileI/O and split()
     * as it creates File object stored in inputFile coming from our constructor
     * then it creates a scanner to read the content of the File object
     * we then use a while loop and hasNextLine() to check another line of info is availble in the file as the loop continues
     * and store it in a string called line and the use split(",") method to the string when finding a comma
     * then we send the array of the 7 sale values to setArrayElement() so method can calculate for the week
     * then we close the scanner after all the lines are done being processed
     * @throws IOException if an input/output error occurs
     */
    public void processFile() throws IOException
    {
        File file = new File(inputFile);
        Scanner input = new Scanner(file);

        while (input.hasNextLine())
        {
            String line = input.nextLine();
            String[] inArray = line.split(",");

            setArrayElement(inArray);
        }

        input.close();
    }

    /**
     * the method takes the 7 daily sale values adding to calculate the one week total
     * this is a helper method being used by processFile() the total sales for one week
     * and we use a for-each loop going through the elements in inArray as we convert the
     * string into a double using Double.parseDouble() so the values can be added. So after 
     * finding the total,it stores the final amount in the weeklyTotal array which will 
     * increase lineNumber to move to the next array position.
     * inArray includes the 7 daily sale values
     *  @param inArray an array containing the daily sales values
     */
    private void setArrayElement(String[] inArray)
    {
        double total = 0;

        for (String value : inArray)
        {
            total += Double.parseDouble(value);
        }

        weeklyTotal[lineNumber] = total;
        lineNumber++;
    }

    /**
     * 
     * method takes weekly total stored in weeklyTotal
     * in order to calculate and display the sale information, 
     *  as it is displaying the weekly sales, average daily sales,
     * total monthly sales, average weekly sales,
     * and the highest and lowest sales weeks.
     * 
     */
    public void writeOutput()
    {
        double totalSales = 0;

        double min = weeklyTotal[0];
        double max = weeklyTotal[0];

        int minWeek = 1;
        int maxWeek = 1;

        for (int i = 0; i < WEEKS_IN_MONTH; i++)
        {
            double dailySales = weeklyTotal[i] / 7;

            totalSales += weeklyTotal[i];

            if (weeklyTotal[i] < min)
            {
                min = weeklyTotal[i];
                minWeek = i + 1;
            }

            if (weeklyTotal[i] > max)
            {
                max = weeklyTotal[i];
                maxWeek = i + 1;
            }

            System.out.println("Week" + (i + 1) + " Info");
            System.out.printf("Total Sales: $%,.2f%n",
                              weeklyTotal[i]);
            System.out.printf("Avg Daily Sales for Week: $%,.2f%n",
                              dailySales);
        }

        double avgWeeklySales = totalSales / WEEKS_IN_MONTH;

        System.out.printf("Total Sales for all Weeks: $%,.2f%n",
                          totalSales);

        System.out.printf("Avg Weekly Sales: $%,.2f%n",
                          avgWeeklySales);

        System.out.println("Week" + maxWeek
                           + " had the highest amount of sales");

        System.out.println("Week" + minWeek
                           + " had the lowest amount of sales");
    }
}
