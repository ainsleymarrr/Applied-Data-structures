import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;

public class HuffmanTree {
    /**
     * Bit String representation of "standard" tree. DO NOT CHANGE.
     * This bit String was generated from "cagedBirdPassage.txt" with
     * "gaps" in the character frequency map filled in, so it should
     * be able to encode most English text.
     */
    private final static String STD_TREE_BIT_STR =
            "000010110100000101111001101110000010110001000000000100111111001010100011010101101010110100001010110000100100001101000100100111010010011101110111000110101100110101000001010100101010011000101000111010100101110010111101010000111001011011000011011011001010010111001110110111000101101100000010010100010010100110111011010000101010110011010111001000010110111110110000100000010100111010101011110110101110010111010110011110110010010111010000000000101000101101101010101001001010100001001011110001010001100010100110110100000110101001110110110101011101110001010101000101001010100100010001001001111010010000010111101010101010110100111110010110001011010010101110101101100011100100000";

    private final static String TEST_TREE_BIT_STR =
            "0010010000001001011000101100011101110000001011011100101101101101101100101100001";

    // frequencies of chars used to create this tree
    private Map<Character,Integer> frequencies;

    private HuffmanNode root;

    /**
     * Constructs Huffman Tree based on the frequencies of a set of chars.
     * 
     * @param chars array to base frequencies on.
     */
    public HuffmanTree(char[] chars) {
        frequencies = genFrequencyMap(chars);

        // If option is set, don't just use the characters provided, also
        //   include certain absent characters, before converting to tree.
        if (Settings.FILL_GAPS) freqGapFill(frequencies);

        root = freqsToNodes(frequencies);
    }

    // Private constructor! Can only be used by internal methods, for
    //   instance stdTree().
    private HuffmanTree(HuffmanNode root) {
        this.root = root;
    }

    /**
     * Optional method. Prints out any internal tree data desired.
     */
    public void printTreeData() {
        // TODO (OPTIONAL): Use to display any data needed
    }

    public boolean isValid() {
        return root != null;
    }

    /**
     * Counts frequencies of each unique character from provided array.
     * Returns a map storing the frequencies.
     * 
     * @param   chars set to count frequencies from.
     * @return  Map with character frequencies.
     */
    private static Map<Character,Integer> genFrequencyMap(char[] chars) {
        Map<Character,Integer> frequencies = new HashMap<>();
        // Could use TreeMap or HashMap. There's no overall reason sorted
        //   chars are needed, but they might be nice for testing, and
        //   of course encoding systems like ASCII and Unicode usually
        //   alphabetize their characters for ease of understanding.

        for (char c : chars) {
            // TODO (REQUIRED): Complete frequency-finding.
        	if(frequencies.keySet().contains(c)) {
        		frequencies.put(c,frequencies.get(c)+1);
        	}
        	else{
        		frequencies.put(c,1);
        	}
        }
        
        return frequencies;
    }

    /**
     * Fills in "gaps" in frequency map of characters to ensure certain
     *   characters are present, even if with a frequency of 0.
     *   
     * Gaps to check:
     * - All capital letters
     * - All lowercase letters
     * - Characters with ASCII values 32-34: ' ' '!' and '"'
     * - Characters with ASCII values 39-41: '\'' '(' and ')'
     * - Characters with ASCII values 44-47: ',' '-' '.' and '/'
     * - These characters with inconvenient ASCII values:
     *      '\n' '\r' ':' ';' '?'
     * 
     * @param frequencies the frequency map to be filled in.
     */
    private static void freqGapFill(Map<Character,Integer> frequencies) {
        // TODO (OPTIONAL - BONUS TASK 1): Complete.
    }

    /**
     * Converts a frequency map to the nodes of a Huffman Tree encoding the
     * characters from the map. Node structure should be correct based on
     * Huffman Tree concept - more frequent chars higher in the tree.
     *
     * @param frequencies   mappings from unique chars to their frequencies/
     *                      counts from a text sample. Must include at least
     *                      one character.
     * @return              root node of Huffman Tree generated.
     */
    private static HuffmanNode freqsToNodes(Map<Character,Integer> frequencies) {
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<HuffmanNode>();
        // The built-in Java PriorityQueue automatically prioritizes
        //   for *lowest* comparison first. This can use a provided Comparator,
        //   or the "natural ordering" (including Comparable objects).
        // HuffmanNodes implement Comparable<HuffmanNode> based on frequency.

        // Reminder - useful PriorityQueue functions: .add(), .poll(), .size()
        //   (see online documentation for details)

        // TODO (REQUIRED): Follow Huffman Tree construction process to
        //   assemble tree based on the character frequencies/counts.
        for(char i:frequencies.keySet()) {
        	pq.add(new HuffmanLeaf(i,frequencies.get(i)));
        }
        while(pq.size()>1) {
        	HuffmanNode zero=pq.poll();
        	HuffmanNode one=pq.poll();
        	HuffmanParent a=new HuffmanParent(zero,one);
        	pq.add(a);
        }
        
        return pq.poll();
    }

    /**
     * Decodes a sequence of 1s and 0s using this Huffman Tree.
     * 
     * @param bits the '1's and '0's to decode.
     * 
     * @return     text decoded from the provided bits and this tree.
     */
    String decode(char[] bits) {
        StringBuilder output = new StringBuilder();

        int failCount = 0;
        CharArrayIterator bitsIt = new CharArrayIterator(bits);
        while (bitsIt.hasNext()) {
            // Decode MUST consume at least one bit from the iterator
            //   or the loop will go infinite.
            Character decoded = root.decode(bitsIt);

            // null result indicates no char could be generated.
            // In particular this will happen if not enough bits were
            //   available to reach a tree leaf (and the loop will
            //   probably terminate after that).
            if (decoded == null) {
                failCount++;
                if (failCount <= 5) {
                    System.err.println("Unexpected failure to decode.");
                }
            }
            else {
                output.append(decoded);
            }
        }
        
        if (failCount > 10) {
            System.err.println(failCount + " decoding failures encountered," +
                               "suppressing further failure messages.");
        }

        // Convert StringBuilder back to String.
        return output.toString();
    }

    /**
     * Generates bit map giving quick access to encoding Strings for ALL
     * chars in leaves of a finished tree.
     * 
     * Kick-starts recursive HuffmanNode.setBitStrings(String, Map) method.
     * 
     * @return the mappings from each leaf character to the bit String
     *         encoding its position in the tree.
     */
    public Map<Character, String> bitStrings() {
        Map<Character, String> bitMap = new HashMap<>();
        // It takes no bits to get to the root node: ""
        root.setBitStrings("", bitMap);
        return bitMap;
    }

    /**
     * Displays tree with root at left, tree "descending" to right. Display of
     * 0s & 1s in tree can be toggled with DISP_ALL_BITS constant.
     * 
     * Kick-starts recursive HuffmanNode.display(StringBuilder) method.
     */
    void display() {
        if (Settings.DISP_ALL_BITS) {
            System.out.println("Tree displayed in left-to-right order of " +
                        "leaves, with all parent bits shown for each leaf.");
        }
        else {
            System.out.println("Tree displayed with root at left, leaves at " +
                               "right. Each 0 or 1 is a branch in tree.");
        }
        root.display(new StringBuilder());
    }


    /**
     * Generates the full standard tree from the predefined constant.
     * The standard tree has all typical characters, at reasonable
     * frequencies.
     * 
     * @return Standard tree.
     */
    public static HuffmanTree stdTree() {
        char[] chars = STD_TREE_BIT_STR.toCharArray();

        CharArrayIterator treeBits = new CharArrayIterator(chars);

        // Try this with the expectation of a possible error (Exception)
        try {
            HuffmanTree result = new HuffmanTree(HuffmanNode.loadNode(treeBits));
            if (treeBits.hasNext()) {
                System.err.println("Warning: Some bits were not used while loading standard tree.");
            }
            return result;
        }
        // If process runs out of bits to form a valid tree, it will "throw" an
        //   Exception. We can "catch" it to keep the program from crashing, and
        //   instead just give up on this tree.
        catch (NoSuchElementException nsee) {
            System.err.println("Warning: Could not read standard tree.");
            return null;
        }
        // Most types of Exception can be caught; each catch statement catches
        //   any its type could apply to. It is best practice to only catch
        //   the most specific type of Exception you are expecting and intending
        //   to handle, rather than a very general Exception type that could
        //   mask underlying problems with the code.

        // You could catch multiple Exceptions after a try block with additional
        //   catch blocks, and handle each differently, much like a chain of
        //   else if blocks.
    }

    /**
     * Generates small test tree from the predefined constant.
     * The test tree has characters and frequencies from the text
     * "a man, a plan, a canal, panama". 
     * 
     * @return Test tree.
     */
    public static HuffmanTree testTree() {
        char[] chars = TEST_TREE_BIT_STR.toCharArray();

        CharArrayIterator treeBits = new CharArrayIterator(chars);

        try {
            HuffmanTree result = new HuffmanTree(HuffmanNode.loadNode(treeBits));
            if (treeBits.hasNext()) {
                System.err.println("Warning: Some bits were not used while loading test tree.");
            }
            return result;
        }
        catch (NoSuchElementException nsee) {
            System.err.println("Warning: Could not read test tree.");
            return null;
        }
    }

    /**
     * Builds bit String representation of tree starting from root.
     * Each node is represented in pre-order by:
     *    0 for parent node (followed by its children), OR
     *    1 for child node, followed by 8-bit ASCII code for its character
     * 
     * Kick-starts recursive HuffmanNode.buildBitRep(StringBuilder) method.
     * 
     * @return bit String representing this tree. 
     */
    public String bitRep() {
        StringBuilder sb = new StringBuilder();
        root.buildBitRep(sb);
        return sb.toString();
    }
}
