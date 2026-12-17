package model;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Objects;
import java.util.Scanner;

public class TextLoader
{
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
