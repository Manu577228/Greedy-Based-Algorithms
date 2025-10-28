/* ----------------------------------------------------------------------------  */
/*   ( The Authentic JS/JAVA CodeBuff )
 ___ _                      _              _ 
 | _ ) |_  __ _ _ _ __ _ __| |_ __ ____ _ (_)
 | _ \ ' \/ _` | '_/ _` / _` \ V  V / _` || |
 |___/_||_\__,_|_| \__,_\__,_|\_/\_/\__,_|/ |
                                        |__/ 
 */
/* --------------------------------------------------------------------------   */
/*    Youtube: https://youtube.com/@code-with-Bharadwaj                        */
/*    Github : https://github.com/Manu577228                                  */
/*    Portfolio : https://manu-bharadwaj-portfolio.vercel.app/portfolio       */
/* -----------------------------------------------------------------------  */

import java.io.*;
import java.util.*;

public class HuffmanCoding {

    // Step 1: Define Node for Huffman Tree
    static class Node implements Comparable<Node> {
        char ch;          // Character
        int freq;         // Frequency
        Node left, right; // Left and right child

        Node(char ch, int freq) {
            this.ch = ch;
            this.freq = freq;
        }

        public int compareTo(Node other) {
            return this.freq - other.freq;
        }
    }

    // Step 2: Function to generate Huffman Codes
    public static Map<Character, String> huffmanEncoding(String text) {
        Map<Character, Integer> freq = new HashMap<>();

        // Step 3: Count frequency of each character
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }

        // Step 4: Create a min-heap (priority queue)
        PriorityQueue<Node> pq = new PriorityQueue<>();
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            pq.add(new Node(entry.getKey(), entry.getValue()));
        }

        // Step 5: Build Huffman Tree
        while (pq.size() > 1) {
            Node left = pq.poll();
            Node right = pq.poll();

            Node merged = new Node('\0', left.freq + right.freq);
            merged.left = left;
            merged.right = right;

            pq.add(merged);
        }

        // Step 6: Generate binary codes
        Map<Character, String> codes = new HashMap<>();
        generateCodes(pq.peek(), "", codes);

        return codes;
    }

    // Step 7: Recursive function to generate codes
    private static void generateCodes(Node node, String code, Map<Character, String> codes) {
        if (node == null) return;

        if (node.ch != '\0') {
            codes.put(node.ch, code);
            return;
        }

        generateCodes(node.left, code + "0", codes);
        generateCodes(node.right, code + "1", codes);
    }

    // Step 8: Function to encode text
    public static String encodeText(String text, Map<Character, String> codes) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            sb.append(codes.get(text.charAt(i)));
        }
        return sb.toString();
    }

    // Step 9: Main function with I/O
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        pw.print("Enter text to encode: ");
        pw.flush();
        String text = br.readLine();

        Map<Character, String> codes = huffmanEncoding(text);
        String encoded = encodeText(text, codes);

        pw.println("Character Codes: " + codes);
        pw.println("Encoded Text: " + encoded);

        pw.flush();
    }
}
