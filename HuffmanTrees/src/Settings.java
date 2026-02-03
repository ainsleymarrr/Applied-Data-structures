/**
 * Container class for various project settings.
 * 
 * Reminder: After you run the project once from Driver.java, you can
 *   re-run it from any other class after making changes, such as this
 *   one, as long as that class has no main method.
 */
public class Settings {
    //===========\\
    // CONSTANTS \\
    //===========\\

    // Note that these static fields (class variables) are final, so they
    // cannot be changed during program execution.

    // Literal file names. Changes not recommended, although you may add
    //   more files if you like.
    final static String CAGED_BIRD_F = "cagedBirdPassage.txt";
    final static String HOBBIT_F = "theHobbitPassage.txt";
    final static String PANAMA_F = "panama.txt";
    final static String MYSTERY_F = "mysteryPassage.txt";

    // Output file names. Changes not recommended.
    final static String ENCODE_OUT_F = "encoded.txt";
    final static String DECODE_OUT_F = "decoded.txt";

    // Options for which kind of tree to use. DO NOT CHANGE.
    // 0. Attempt to construct new Huffman Tree from a text file and
    //    the character frequencies therein.
    // 1. Use a predefined "standard" tree with all typical English
    //    characters and frequencies based on a typical text passage.
    // 2. Use a small tree with only the characters and frequencies
    //    from "a man, a plan, a canal, panama" for easy manual testing.
    final static int TREE_TYPE_GENERATE = 0;
    final static int TREE_TYPE_STD = 1;
    final static int TREE_TYPE_SMALL = 2;

    /**
     * Tree build selection. CHANGE AS DESIRED.
     */
    final static int TREE_TYPE = TREE_TYPE_STD;

    /**
     * File selections. CHANGE AS DESIRED.
     * 
     * Remember not to change the name of the files, just the choices of
     * which ones to use.
     */
    final static String FREQUENCY_F = CAGED_BIRD_F; // File for character frequencies
    final static String ENCODE_F = PANAMA_F;        // File to encode
    final static String DECODE_F = MYSTERY_F;       // File to decode
    // (You may want DECODE_F = ENCODE_OUT_F to decode what was just encoded.)

    /**
     * Tree output format. CHANGE AS DESIRED.
     * true:  Display tree with all bits shown before each leaf
     * false: Only show each "branch bit" once so branching structure is clear
     */
    final static boolean DISP_ALL_BITS = true;

    /**
     * Tree build option. CHANGE AS DESIRED.
     * true:  "Fill in gaps" in character map for a more versatile tree
     * false: Build tree that ONLY encodes characters found in source text
     * 
     * Note that until you complete the appropriate function, the program will
     * always act as if this were false (do nothing to fill gaps).
     */
    final static boolean FILL_GAPS = true;

    /**
     * Displayed text size limit. CHANGE AS DESIRED.
     */
    final static int DISPLAY_LIMIT = 1000;
}
