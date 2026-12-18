/*
 * TCSS 305 = Assignment 6: Craps!
 */

package model;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Objects;
import java.util.Scanner;

/**
 * Loads text files from the resources folder.
 *
 * @author Sergio Mijares
 * @version Winter 2026
 */
public class TextLoader
{
    /**
     * Reads a whole file from the resources folder. The folder is found
     * relative to the working directory.
     *
     * @param theFileName the name of the file inside the resources folder
     * @return the file's contents, with every line ending in a newline
     * @throws FileNotFoundException if the file does not exist
     * @throws NullPointerException if the file name is null
     */
    public static String read(String theFileName) throws FileNotFoundException
    {
        Objects.requireNonNull(theFileName, "File name cannot be null");
        String pathToRead = "resources/" + theFileName;
        Scanner fileScanner = new Scanner(new File(pathToRead));

        StringBuilder result = new StringBuilder();
        while(fileScanner.hasNextLine())
        {
            result.append(fileScanner.nextLine());
            result.append("\n");
        }

        return result.toString();
    }
}
