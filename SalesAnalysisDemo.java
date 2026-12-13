import java.io.File;
import java.io.IOException;
import java.util.Scanner;
/**
 * The SalesAnalysisDemo class asks the user for a sales
 * data file, verifies that it exists, and runs the
 * SalesAnalysis program.
 *
 * @author Sana Abbas
 * @since 12/12/26
 * @version 21.0.6
 */
public class SalesAnalysisDemo
{
    /**
     * this is the main method for SalesAnalysis.java
     * it is checking whether the file exists, creates SalesAnalysis
     * object, and displays the results.
     * @param args command-line arguments
     * @throws IOException if an input/output error occurs
     */
    public static void main(String[] args) throws IOException
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the path to the SalesData.txt file: ");
        String fileName = keyboard.nextLine();

        File file = new File(fileName);

        while (!file.exists())
        {
            System.out.println("File does not exist. Try again.");
            System.out.print("Enter the path to the SalesData.txt file: ");

            fileName = keyboard.nextLine();
            file = new File(fileName);
        }

        SalesAnalysis analysis = new SalesAnalysis(fileName);

        analysis.processFile();

        analysis.writeOutput();
    }
}
