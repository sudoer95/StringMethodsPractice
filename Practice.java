import java.util.Scanner;

public class Practice {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        
        // Task 1
        String name = "Alice";
        System.out.print("\n" + name.charAt(0));
        System.out.print("\n" + name.charAt(name.length()-1));
        System.out.print("\n" + name.toUpperCase());

        // Task 2
        String uname = "alice_vhs";
        if (uname.length() < 5 && uname.contains(" ")) System.out.print("\nUsername should contain 5 characters and no spaces. ");
        else System.out.print("\nUsername is valid!");

        // Task 3
        String email = "alice_ellery@university.edu";
        if(email.endsWith("university.edu")) System.out.print("\nEmail is valid.");
        else System.out.print("\nEmail should end with \"university.edu\"");
        
        // Task 4
        String fullname = "Alice Ellery";
        System.out.print("\n" + fullname.charAt(0) + "." + fullname.charAt(fullname.indexOf(" ")+1));

        // Task 5
        String java = "I hate Java.";
        System.out.print("\n" + java.replace("Java", "Programming"));

        // Task 6
        String word = "LengthMoreOrEqualToFour";
        System.out.print("\n" + word.substring(0, 2) + word.substring(word.length()-2, word.length()));

        // Task 7
        String vowels = "aeiou";
        String word7 = "Education";
        int count = 0;

        for(int i = 0; i < word7.length(); i++) if(vowels.contains(String.valueOf(word7.charAt(i)).toLowerCase())) count++;
        System.out.print("\nVowel count: " + count);

        // Task 8
        String digits = "1234567890";
        String word8 = "Java2026!";
        int count8 = 0;

        for(int i = 0; i < word8.length(); i++) if(digits.contains(String.valueOf(word8.charAt(i)))) count8++;
        System.out.print("\nDigits count: " + count8);

        // Task 9
        String origword = "Programming";
        char[] reversedword = new char[origword.length()];
        int len = origword.length()-1;

        for(int i = 0; i < origword.length(); i++){
            reversedword[len] = origword.charAt(i);
            len--;
        }
        String finalreverse = String.valueOf(reversedword);
        System.out.print("\nOriginal: " + origword + "\nReversed: " + finalreverse);

        // Task 10
        String word10 = "Noon";
        char[] reverse10 = new char[origword.length()];
        int len10 = origword.length()-1;

        for(int i = 0; i < word10.length(); i++){
            reverse10[len10] = word10.charAt(i);
            len10--;
        }

        String finalreverse10 = String.valueOf(reverse10).trim();
        System.out.print("\nOriginal: " + word10.toLowerCase());
        System.out.print("\nReversed: " + finalreverse10.toLowerCase());
        
        if(word10.toLowerCase().equals(finalreverse10.toLowerCase())) System.out.print("\nPalindrome");
        else System.out.print("\nNot palindrome");


        // Task 11
        String sentence = "Thy end is now";
        String[] separated = sentence.split(" ");
        System.out.print("\nWords in a sentence: " + separated.length);

        // Task 12
        String abc = "abcdefghijklmnopqrstuvwxyz";
        String word12 = "pneumonoultramicroscopicsilicovolcanoconiosis";
        int[] lettercount = new int[26];

        for(int i = 0; i < abc.length(); i++){
            for(int j = 0; j < word12.length(); j++){
                if(abc.charAt(i) == word12.charAt(j)) lettercount[i]++;
            }
        }
        int[] biggest = {0, 0};
        for(int i = 0; i < lettercount.length; i++){
            if(lettercount[i] > biggest[0]){
                biggest[0] = lettercount[i];
                biggest[1] = i;
            }
        }
        System.out.print("\nMost frequent character in word is: " + abc.charAt(biggest[1]) + " with count " + biggest[0]);

        // Optional task 1
        String passwd = "Verysecretpasswordhahaha1937";
        String nums = "1234567890";
        boolean contains_nums = false;
        for(int i = 0; i < nums.length(); i++){
            if(passwd.contains(String.valueOf(nums.charAt(i)))){
                contains_nums = true;
                break;
            }
        }
        if(passwd.length() <= 8) System.out.print("\nPassword should contain at least 8 characters.");
        else if(passwd.toLowerCase() == passwd) System.out.print("\nAt least one uppercase letter please.");
        else if(passwd.toUpperCase() == passwd) System.out.print("\nAt least one lowercase letter please.");
        else if(!contains_nums) System.out.print("\nAt least one number please.");
        else System.out.print("\nPassword is valid.");

        // Optional task 2
        String ABC = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String wordO2 = "JAVA";
        char[] shifted = new char[wordO2.length()];
        for(int i = 0; i < wordO2.length(); i++){
            shifted[i] = ABC.charAt(ABC.indexOf(wordO2.charAt(i))+1);
        }
        String wordO2_shifted = String.valueOf(shifted);
        System.out.print("\nShifted: " + wordO2_shifted);

        // Optional task 3
        String abcO3 = "abcdefghijklmnopqrstuvwxyz";
        String wordO3 = "banana";
        int[] lettercountO3 = new int[26];

        for(int i = 0; i < abcO3.length(); i++){
            for(int j = 0; j < wordO3.length(); j++){
                if(abc.charAt(i) == wordO3.charAt(j)) lettercountO3[i]++;
            }
        }
        System.out.print("\n" + wordO3 + "-> ");
        for(int i =0; i < lettercountO3.length; i++){
            if(lettercountO3[i] != 0){
                System.out.print(abcO3.charAt(i) + ":" + lettercountO3[i] + " ");
            }
        }

        scan.close();
    }    
}
