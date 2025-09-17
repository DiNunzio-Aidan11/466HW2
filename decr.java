import java.io.*;
import java.util.*;

public class decr {
	int a = 1;

	private static void getFileVals(String file) {
		String data = "";
		try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
			String line;
			while ((line = reader.readLine()) != null) {
				data += line;
			}
			
			List<String> sub = new ArrayList<>();
			String temp1 = "";
			for (int i = 0; i < data.length(); i++) {
				temp1 += data.charAt(i);
				if (temp1.length() == 4) {
					for (int j = i; j < data.length() - 4; j++) {
						if (data.charAt(j) == temp1.charAt(0) && data.charAt(j + 1) == temp1.charAt(1)
								&& data.charAt(j + 2) == temp1.charAt(2)
								&& data.charAt(j + 3) == temp1.charAt(3)) {
							sub.add(temp1);
							sub.add(j - i + 3 + "");
						} 
					}
					temp1 = "";
				}
			}
			System.out.println("Printing out the substrings that occur more than once and their distances between:");
			System.out.println(sub);

			// splitting into 6 blocks
			List<String> block1 = new ArrayList<>();
			List<String> block2 = new ArrayList<>();
			List<String> block3 = new ArrayList<>();
			List<String> block4 = new ArrayList<>();
			List<String> block5 = new ArrayList<>();
			List<String> block6 = new ArrayList<>();
			for (int i = 0; i < data.length(); i++) {
				if (i % 6 == 0) {
					block1.add(data.charAt(i) + "");
				} else if (i % 6 == 1) {
					block2.add(data.charAt(i) + "");
				} else if (i % 6 == 2) {
					block3.add(data.charAt(i) + "");
				} else if (i % 6 == 3) {
					block4.add(data.charAt(i) + "");
				} else if (i % 6 == 4) {
					block5.add(data.charAt(i) + "");
				} else if (i % 6 == 5) {
					block6.add(data.charAt(i) + "");
				}
			}

			// geting the frequency analysis of each block
			Map<String, Integer> freq1 = new HashMap<>();
			Map<String, Integer> freq2 = new HashMap<>();
			Map<String, Integer> freq3 = new HashMap<>();
			Map<String, Integer> freq4 = new HashMap<>();
			Map<String, Integer> freq5 = new HashMap<>();
			Map<String, Integer> freq6 = new HashMap<>();
			for (String s : block1) {
				freq1.put(s, freq1.getOrDefault(s, 0) + 1);
			}
			for (String s : block2) {
				freq2.put(s, freq2.getOrDefault(s, 0) + 1);
			}
			for (String s : block3) {
				freq3.put(s, freq3.getOrDefault(s, 0) + 1);
			}
			for (String s : block4) {
				freq4.put(s, freq4.getOrDefault(s, 0) + 1);
			}
			for (String s : block5) {
				freq5.put(s, freq5.getOrDefault(s, 0) + 1);
			}
			for (String s : block6) {
				freq6.put(s, freq6.getOrDefault(s, 0) + 1);
			}
			System.out.println("Frequency of block 1: " + freq1);
			System.out.println("Frequency of block 2: " + freq2);
			System.out.println("Frequency of block 3: " + freq3);
			System.out.println("Frequency of block 4: " + freq4);
			System.out.println("Frequency of block 5: " + freq5);
			System.out.println("Frequency of block 6: " + freq6);

			// for block 1 increment the letters by 18 to decrypt
			String decrypted1 = "";
			for (String s : block1) {
				char c = s.charAt(0); // get the character from the string
				char decryptedChar = (char) ((c - 'A' - 18 + 26) % 26 + 'A');
				decrypted1 += decryptedChar;
			}
			// block 2 increment by 20
			String decrypted2 = "";
			for (String s : block2) {
				char c = s.charAt(0);
				char decryptedChar = (char) ((c - 'A' - 20 + 26) % 26 + 'A');
				decrypted2 += decryptedChar;
			}
			// block 3 increment by 13
			String decrypted3 = "";
			for (String s : block3) {
				char c = s.charAt(0);
				char decryptedChar = (char) ((c - 'A' - 13 + 26) % 26 + 'A');
				decrypted3 += decryptedChar;
			}
			// block 4 increment by 19
			String decrypted4 = "";
			for (String s : block4) {
				char c = s.charAt(0);
				char decryptedChar = (char) ((c - 'A' - 19 + 26) % 26 + 'A');
				decrypted4 += decryptedChar;
			}
			// block 5 increment by 25
			String decrypted5 = "";
			for (String s : block5) {
				char c = s.charAt(0);
				char decryptedChar = (char) ((c - 'A' - 25 + 26) % 26 + 'A');
				decrypted5 += decryptedChar;
			}
			// block 6 increment by 20
			String decrypted6 = "";
			for (String s : block6) {
				char c = s.charAt(0);
				char decryptedChar = (char) ((c - 'A' - 20 + 26) % 26 + 'A');
				decrypted6 += decryptedChar;
			}
			// combining all the decrypted blocks
			System.out.println("The decrypted message is: ");
			for (int i = 0; i < decrypted6.length(); i++) {
				// print one character from each column in order
				System.out.print(decrypted1.charAt(i));
				System.out.print(decrypted2.charAt(i));
				System.out.print(decrypted3.charAt(i));
				System.out.print(decrypted4.charAt(i));
				System.out.print(decrypted5.charAt(i));
				System.out.print(decrypted6.charAt(i));
			}

			System.out.println();
			System.out.println("Decryption was successful therefor the key is 18,20,13,19,25,20 --> SUNTZU");

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	public static void main(String[] args) {
		String file = "text.txt";
		getFileVals(file);
	}




}
