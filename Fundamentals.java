import java.util.Scanner;

public class Fundamentals {

	static void Calculator() {
		  float sum;
			Scanner scanner1 = new java.util.Scanner(System.in);
			
			System.out.println("MDAS calculator.");
			System.out.print("First number: ");
			int x = scanner1.nextInt();			
			
			System.out.print("Second number: ");
			int y = scanner1.nextInt();
			
			System.out.print("Enter an operator (+, -, *, /): ");
	        char operator = scanner1.next().charAt(0);
			
			switch(operator) {
			  case '+':
			    sum = x + y; 
			    break;
			  case '-':
				  sum = x - y;
			    break;
			  case '*':
				  sum = x * y;
				    break;
			  case '/':
				  sum = x / y;
				    break;
			  default:
			    System.out.println("Not an operator");
			    return;
			}
			System.out.println("Answer of " + x + operator + y + " = " + sum);
		  }
	
	static void StringReverser() {
		Scanner scanner2 = new java.util.Scanner(System.in);
		
		String reversed = "";
		System.out.println("String Reverser.");
		System.out.print("Enter a word: ");
		String word = scanner2.next();
		
		//Shortcut of string reverse using StringBuilder an java.lang package
        //String reversed = new StringBuilder(word).reverse().toString();
		for (int x = word.length() - 1; x >= 0; x--) {
			
			reversed += word.charAt(x);
		}
		System.out.println("Original: " + word);
		System.out.println("Reversed: " + reversed);	
	} 
	
	static void Palindrome() {
		Scanner scanner3 = new java.util.Scanner(System.in);
		String palindrome = "";
		
		System.out.println("Palindrome Checker");
		System.out.print("Enter a word: ");
		String word1 = scanner3.next();
		
		for (int y = word1.length() - 1; y >= 0; y--) {
			palindrome += word1.charAt(y);
		}
		String word2 = "";
		word2 = new StringBuilder(word1).reverse().toString();
		
		if (palindrome.equals(word2)) {
			System.out.println("Palindrome: " + word1 + " / " + palindrome);
		}
		else
			System.out.println("Not a palindrome.");
		}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new java.util.Scanner(System.in);
		
		String choices, rerun;
		
		do {
		System.out.print("Select 'C' Calculator / 'R' StringReverser / 'P' PalindromeChecker : ");
		choices = scanner.next();
		choices = choices.toLowerCase();
		
		if (choices.equals("c")) {
			Calculator();
			
			} else if (choices.equals("r")) {
				StringReverser();
				
			} else if (choices.equals("p")) {
				Palindrome();
			}
			else {
				System.out.println("Invalid.");
			}
		
		System.out.println("Rerun Y / N: ");
		rerun = scanner.next();
		
		} while (rerun.equalsIgnoreCase("y"));
		
		System.out.println("Bye.");
	
		}

	}

