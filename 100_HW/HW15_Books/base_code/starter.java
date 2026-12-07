/*
 *	Author:
 *  Date:
*/

import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws FileNotFoundException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter the file name of one of the text files in the \'books\' folder: (Ex: test.txt)");
		String textFile = sc.nextLine();		// This is one of the files in the 'books' folder. It MUST exist.
		String[] arr = fillArray(textFile);		// Uses the fillArray method that has been built below. This fills the array 'arr' with each word individually in the text file.
		System.out.println();


		/*
			The only time you should use Scanner with (System.in) is within the 'main' method.
			At no point should any other method use Scanner(System.in)
		*/
		while(true){
			System.out.println("What action would you like to take?");
			System.out.println("1. Check text file (file)");
			System.out.println("2. Print the text given (print)");
			System.out.println("3. Print the text backwards (printBack)");
			System.out.println("4. Print a certain number of words (printNum)");
			System.out.println("5. Change the text file (change)");
			System.out.println("6. Check the number of words in a text (check)");
			System.out.println("7. Most common word (common)");
			String choice = sc.nextLine();
			System.out.println();

			// Your code goes here.
			if(choice.equals("1")){
				System.out.println("file: " + textFile);

			}
			else if(choice.equals("2")){
				printsArray(arr);
			}
			else if(choice.equals("3")){
				printsArrayBack(arr);
			}
			else if(choice.equals("4")){
				System.out.println("Choose a number");
				int choice3 = sc.nextInt();
				printsNumber(arr, choice3);
			}
			else if(choice.equals("5")){
				System.out.println("Choose another textfile");
				String choice1 = sc.nextLine();
				arr = fillArray(choice1);
			}
			else if(choice.equals("6")){
				System.out.println("give a word");
				String wordle = sc.nextLine();
				System.out.println("there are " + checksArray(arr,textFile) + " occurences of this word");
			}
			else if(choice.equals("7")){
				System.out.println("Most common word: " + mostCommon(arr));
			}

			System.out.println("----------");
		}
	}


	/* ---------------------------------------------------------------------------------------
		The printsArray method prints the entire array given.
	*/
	public static void printsArray(String[] arr){
		for(int i = 0; i < arr.length; i++){
			System.out.print(arr[i] + " ");
		}
	}


	/* ---------------------------------------------------------------------------------------
		The printsArrayBack method prints the entire array given in opposite order.
	*/
	public static void printsArrayBack(String[] arr){
		int len = arr.length-1;
		String temp = arr[len];
		for(int x = 0; x < len-1; x++){
			arr[x] = arr[len-1];
			System.out.print(arr[x]);
			len--;

		}
		arr[0] = temp;
		System.out.print (arr[0]);



	}


	/* ---------------------------------------------------------------------------------------
		The printsNumber method prints "num" words out of the entire given array.
		If the number is larger than the number of words in the array, it tells the user too large and to try again.
			This should immediately end the method.
	*/
	public static void printsNumber(String[] arr, int num){
		int count = 0;
		if(num > arr.length){
			System.out.println("This number is too large try again");
		}
		else{
			while(count < num){
				if (count == num){
					System.out.println(arr[count]);
					break;
				}
				System.out.print(arr[count] + " ");
				count++;
			}
		}
	

	}


	/* ---------------------------------------------------------------------------------------
		The checksArray method checks the given array for a given String.
		It counts the number of occurences that the given String shows up.
		The count is returned to the call.
	*/
	public static int checksArray(String[] arr, String check){
		int count = 0;
		int otherCount =0;
		while(true){
			if(arr[count].equals(check)){
				count++;
			}
			else{
				arr[count] = arr[count];
			}
			otherCount++;
			if(otherCount == arr.length-1){
				break;
			}
		}
		

		return count;	// Dummy value, delete when needed.
	}


	/* ---------------------------------------------------------------------------------------
		The mostCommon method finds the most common word in the given array.
		It returns the String of the most common word.
		This is a harder method but is doable!
		Do this one last!
	*/
	public static String mostCommon(String[] arr){
		String word = "";
		for(int x = 0; x < arr.length-1; x++){
			if(arr[x].equals(arr[x + 1])){
				word = arr[x];
			}
		}

		return word;	// Dummy value, delete when needed.
	}




	// ---------------------------------------------------------------------------------------
	/*
		The fillArray method returns an array filled of all of the words in a given text file (String).
		Each word is slotted into its own index in the array.
		The array length is the number of words in the text file.
		A precondition is that "String args" must be a valid .txt file stored in the "books" folder.
	*/
	public static String[] fillArray(String arg) throws FileNotFoundException {
		File text = new File("./books/" + arg);
		Scanner sc = new Scanner(text);
		int lineNumber = 0;
		while(sc.hasNext()){
			sc.next();
			lineNumber++;
		}

		String[] arr = new String[lineNumber];
		sc = new Scanner(text);
		for(int i = 0; i < lineNumber; i++){
			arr[i] = sc.next();
        }
		return arr;
	}

}
