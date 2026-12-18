/*
 * TCSS 305 = Assignment 6: Craps!
 */

package view;

import com.sun.jdi.FloatType;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;

public class AudioHelpers
{
    static void playSound(String theFileName)
    {
        String path = "resources/audio/" + theFileName;
        File audioFile = new File(path);
        try
        {
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
            clip.addLineListener(event -> {
                if(event.getType() == LineEvent.Type.STOP)
                {
                    clip.close();
                    try
                    {
                        audioStream.close();
                    } catch (IOException e)
                    {
                        System.out.println("Audio stream already closed");
                    }
                }
            });
        } catch (UnsupportedAudioFileException e)
        {
            System.out.println("Unsupported audio file at: \n" +
                    Arrays.toString(e.getStackTrace()));
        } catch (IOException e)
        {
            System.out.println("IO error at : \n" +
                    Arrays.toString(e.getStackTrace()));
        } catch (LineUnavailableException e)
        {
            System.out.println("Line unavailable exception at: : \n" +
                    Arrays.toString(e.getStackTrace()));
        }
    }
}
