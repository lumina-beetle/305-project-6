/*
 * TCSS 305 = Assignment 6: Craps!
 */

package view;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/**
 * Helpers for playing sound effects from the {@code resources/audio} folder.
 *
 * @author Sergio Mijares
 * @version Winter 2026
 */
public class AudioHelpers
{
    /**
     * Plays a sound file without blocking. The clip and its stream are closed
     * once playback stops. Problems loading or playing the file are printed
     * rather than thrown, so a missing sound never stops the game.
     *
     * @param theFileName the name of a file in {@code resources/audio}
     */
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
