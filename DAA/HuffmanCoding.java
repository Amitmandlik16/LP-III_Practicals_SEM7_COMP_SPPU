/* 2. Write a program to implement Huffman Encoding using a greedy strategy.*/

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Scanner;

class Node implements Comparable<Node> {
    char ch;
    int freq;
    Node left, right;

    public Node(char ch, int freq, Node left, Node right) {
        this.ch = ch;
        this.freq = freq;
        this.left = left;
        this.right = right;
    }

    public boolean isLeaf() {
        return this.left == null && this.right == null;
    }

    @Override
    public int compareTo(Node other) {
        return this.freq - other.freq;
    }
}

public class HuffmanCoding {

    public static void generateCodes(Node root, String code, Map<Character, String> huffmanCodes) {
        if (root == null) {
            return;
        }

        if (root.isLeaf()) {
            huffmanCodes.put(root.ch, code);
        }

        generateCodes(root.left, code + "0", huffmanCodes);
        generateCodes(root.right, code + "1", huffmanCodes);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the string to encode: ");
        String text = scanner.nextLine();
        scanner.close();

        Map<Character, String> huffmanCodes = new HashMap<>();

        Map<Character, Integer> freq = new HashMap<>();
        for (char ch : text.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }

        PriorityQueue<Node> pq = new PriorityQueue<>();
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            pq.add(new Node(entry.getKey(), entry.getValue(), null, null));
        }

         if (pq.isEmpty()) {
            System.out.println("String is empty. No codes to generate.");
            return;
        }

        if(pq.size()==1)
        {
            Node node=pq.poll();
            
            huffmanCodes.put(node.ch,"0");

            System.out.println("Huffman Codes");
            for(Map.Entry<Character,String> m: huffmanCodes.entrySet())
            {
                System.out.println(m.getKey()+":"+m.getValue());
            }

            StringBuilder encode=new StringBuilder("");
            for(char ch:text.toCharArray())
            {
                encode.append("0");
            }

            System.out.println("String "+text+" is encoded in the form "+encode.toString());

            return;
        }

        while (pq.size() > 1) {
            Node left = pq.poll();
            Node right = pq.poll();

            Node sum = new Node('\0', left.freq + right.freq, left, right);
            pq.add(sum);
        }

        Node root = pq.peek();
        
        generateCodes(root, "", huffmanCodes);

        System.out.println("\nHuffman Codes:");
        for (Map.Entry<Character, String> entry : huffmanCodes.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        StringBuilder encoded = new StringBuilder();
        for (char ch : text.toCharArray()) {
            encoded.append(huffmanCodes.get(ch));
        }

        System.out.println("\nEncoded string:\n" + encoded.toString());
    }
}