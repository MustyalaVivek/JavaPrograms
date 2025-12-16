package Files;

import java.io.*;

public class Problem6 {
    public static void main(String[] args) throws Exception {
        FileReader fr = new FileReader("D:/Files/Result7.txt");
        BufferedReader br = new BufferedReader(fr);

        String word[] = new String[1000];
        String line;
        int index = 0;

        // Read all words into array
        while ((line = br.readLine()) != null) {
            String parts[] = line.trim().split("\\s+");
            for (int i = 0; i < parts.length; i++) {
                word[index++] = parts[i].toLowerCase(); // ignore case
            }
        }

        System.out.println("Unique words in the file:");

        // Array to keep track of already checked words
        boolean checked[] = new boolean[index];

        for (int i = 0; i < index; i++) {
            if (checked[i] || word[i] == null) continue;

            int count = 0;
            for (int j = 0; j < index; j++) {
                if (word[i].equals(word[j])) {
                    count++;
                    checked[j] = true; // mark as counted
                }
            }

            if (count == 1) {
                System.out.println(word[i]);
            }
        }

        br.close();
        fr.close();
    }
}
