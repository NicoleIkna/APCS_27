/*
   * Author:
   * Date:
   * Collaborator(s):
*/
import java.util.Scanner;
import java.util.Arrays;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
      System.out.println("Please enter a sentence");
      String input = sc.nextLine();
      String translation = translatedSentence(input);
      System.out.println("Here's your sentence in Pig Latin: ");
      System.out.println(translation);
	}
  
   public static void translatedSentence(String sentence){
      String pigLatinSentence = " ";
      
      while (sentence.indexOf(" ") != -1) {
            int spaceIndex = sentence.indexOf(" ");
            String word = sentence.substring(0, spaceIndex);
            pigLatinSentence += translateWord(word) + " ";
            sentence = sentence.substring(spaceIndex + 1);
        }
   }
}
