import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Driver {

    //=============\\
    // MAIN METHOD \\
    //=============\\

    // This "annotation" tells Eclipse not to show warnings about "unused"
    //   code, or "dead code". Since we're using constants to define program
    //   behavior instead of configuration files or a user interface, it's
    //   expected that only one of these choices could possibly happen on a
    //   given run, so the warning isn't needed.
    // Sadly, there is no annotation setting which suppresses the warning
    //   for "comparing identical expressions" which you will get if you set
    //   TREE_TYPE to the GENERATE option (and similar issues in the makeTree
    //   method lower down).
    @SuppressWarnings("unused")
    private static void printTreeHeader() {
        if (Settings.TREE_TYPE == Settings.TREE_TYPE_GENERATE) {
            System.out.println("===============");
            System.out.println("GENERATING TREE");
            System.out.println("===============");
        }
        else {
            System.out.println("============");
            System.out.println("LOADING TREE");
            System.out.println("============");
        }
    }
    
    /**
     * Driver method to build Huffman tree, encode, and decode files.
     * Tree mode and file selection is specified by class constants.
     */
    public static void main(String[] args) {
        //======================================\\
        // GENERATE TREE, STANDARD OR FROM FILE \\
        //======================================\\
        
        printTreeHeader();

        HuffmanTree tree = makeTree();
        if (!tree.isValid()) {
            System.err.println("Error: Invalid tree. Program aborted.");
            return;
        }
        tree.display(); // (OPTIONAL) View generated tree.

        // Map each character in tree to bit String representation based on
        //   tree structure. Required for text encoding.
        Map<Character, String> bitStrings = tree.bitStrings();

        // Optional:
        System.out.println("\nBit string mappings based on tree: ");
        System.out.println(bitStrings);
        
        tree.printTreeData();

        // TODO (OPTIONAL - BONUS TASK 2):
        //   Convert tree ITSELF to bit String and display.

        //======================\\
        // READ AND ENCODE FILE \\
        //======================\\
        System.out.println();
        System.out.println("=============");
        System.out.println("ENCODING FILE");
        System.out.println("=============");

        System.out.println("Attempting to encode " + Settings.ENCODE_F);
        char[] encodeFileChars = fileChars(Settings.ENCODE_F);
        if (encodeFileChars == null) {
            System.err.println("Warning: Could not read file to encode: " +
                                Settings.ENCODE_F);
        }
        else {
            String encodedText = encode(bitStrings, encodeFileChars);

            if (encodedText.length() < Settings.DISPLAY_LIMIT) {
                System.out.println("Encoded text:");
                System.out.println(encodedText);
            }
            else {
                System.out.println(
                    "Encoded text too long to display, see file.");
                System.out.println("Encoded text preview:");
                System.out.println(
                    encodedText.substring(0,Settings.DISPLAY_LIMIT));
            }

            writeFile(Settings.ENCODE_OUT_F, encodedText);
            System.out.println(
                "Encoded text written to " + Settings.ENCODE_OUT_F);
        }

        //======================\\
        // READ AND DECODE FILE \\
        //======================\\
        System.out.println();
        System.out.println("=============");
        System.out.println("DECODING FILE");
        System.out.println("=============");

        System.out.println("Attempting to decode " + Settings.DECODE_F);
        char[] decodeFileChars = fileChars(Settings.DECODE_F);
        if (decodeFileChars == null) {
            System.err.println("Warning: Coult not read file to decode: " +
                               Settings.DECODE_F);
        }
        else {
            String decodedText = tree.decode(decodeFileChars);

            if (decodedText.length() < Settings.DISPLAY_LIMIT) {
                System.out.println("Decoded text:");
                System.out.println(decodedText);
            }
            else {
                System.out.println(
                    "Decoded text too long to display, see file.");
                System.out.println("Decoded text preview:");
                System.out.println(
                    decodedText.substring(0,Settings.DISPLAY_LIMIT));
            }

            writeFile(Settings.DECODE_OUT_F, decodedText);

            System.out.println(
                "Decoded text written to " + Settings.DECODE_OUT_F);
        }
    }

    @SuppressWarnings("unused")
    static private HuffmanTree makeTree() {
        if (Settings.TREE_TYPE == Settings.TREE_TYPE_STD) {
            System.out.println("Using standard tree.");
            return HuffmanTree.stdTree();
        }
        if (Settings.TREE_TYPE == Settings.TREE_TYPE_SMALL) {
            System.out.println("Using small tree for manual testing.");
            return HuffmanTree.testTree();
        }

        // Attempt to read characters of the "frequency file".
        System.out.println(
            "Using " + Settings.FREQUENCY_F + " for frequencies.");
        char[] treeGenChars = fileChars(Settings.FREQUENCY_F);
        if (treeGenChars == null) {
            // Fall back on "standard tree" if necessary.
            // Note: System.err is similar to System.out but intended
            //       for error messages.
            System.err.println("Warning: Could not read file for getting "
                    + "frequencies. Using standard tree instead.");
            return HuffmanTree.stdTree();
        }

        // Generate tree from text file.
        HuffmanTree tree = new HuffmanTree(treeGenChars);
        if (!tree.isValid()) {
            System.err.println("Warning: Failed to generate new tree. "+
                               "Using standard tree.");
            return HuffmanTree.stdTree();
        }

        return tree;
    }

    /**
     * Encodes text to bit String using provided mapping (most likely generated
     * by traversing Huffman Tree, one mapping per leaf). Ignores/skips any
     * chars absent from map.
     * 
     * @param bitStrings mappings from chars to bit Strings for each character.
     * @param text       text to encode.
     * @return           the encoded version of the text
     */
    static String encode(Map<Character,String> bitStrings, char[] text) {
        StringBuilder output = new StringBuilder();

        // TODO (REQUIRED): encode the text using the bitStrings given
        for(char i:text) {
        	output.append(bitStrings.get(i));
        }
        
        return output.toString();
    }


    //=============================\\
    // FILE INPUT / OUTPUT METHODS \\
    //=============================\\

    /**
     * Reads in entire file from project base directory.
     * 
     * @param fileName name of file to read.
     * @return         chars from the file, including newlines.
     *                 or null if file could not be read.
     */
    static char[] fileChars(String fileName) {
        // Scanner reads from sources like files.
        Scanner scan = null;

        try {
            scan = new Scanner(new File(fileName));
        }
        // If file could not be read, return nothing.
        catch (FileNotFoundException fnfe) {
            return null;
        }

        // Set scanner to only stop at end of file (\Z is regex code for EoF).
        scan.useDelimiter("\\Z");
        char[] chars;
        try {
            // .next() returns the String starting from current Scanner position in
            //   file including all contents up to next delimiter - in this case, the
            //   end of the file.
            chars = scan.next().toCharArray();
        }
        catch (NoSuchElementException nsee) {
            System.err.println("Warning: Empty file " + fileName + ".");
            chars = new char[0]; // 0-length array.
        }
        scan.close(); // Close file.

        return chars;
    }

    /**
     * Writes provided String to any file in project base directory.
     * 
     * @param fileName file to write to.
     * @param text     contents to put in file.
     */
    static void writeFile(String fileName, String text) {
        try {
            // PrintWriter allows writing to various destinations such as files
            // using functions similar to System.out's.
            PrintWriter out = new PrintWriter(new File(fileName));
            out.print(text);  // Write text to file.
            out.close();      // Close file.
        }
        catch (FileNotFoundException fnfe) {
            System.err.println("Warning: Could not write to file: " + fileName);
        }
    }

}
