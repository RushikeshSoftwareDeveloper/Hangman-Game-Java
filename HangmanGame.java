package com.Medium;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

class Hangman{
	private String word;
	private ArrayList<Character> guessedLetters;
	private int attemptsleft;
	
	public Hangman() {
		String[] words= {"Java","computer","programming","developer","hangman"};
		Random random=new Random();
		word=words[random.nextInt(words.length)];
		
		guessedLetters=new ArrayList<Character>();
		attemptsleft=6;
		
		
	}
	public void startGame() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Welcome to hangman Game!");
		while(attemptsleft>0) {
			displayWord();
			System.out.println("Attempts left: "+ attemptsleft);
			System.out.println("Enter a letter: ");
			char guess=sc.next().toLowerCase().charAt(0);
			if(guessedLetters.contains(guess)) {
				System.out.println("Already guessed!!");
				continue;
			}
			guessedLetters.add(guess);
			if(!word.contains(String.valueOf(guess))) {
				attemptsleft--;
				
				System.out.println("Worng guess!!");
			}else {
				System.out.println("Correct guess!!");
			}
			if(isWordGuessed()) {
				System.out.println("\n Corgratulations!! You guesses the word: "+word);
				sc.close();
				return;
			}
		}
		System.out.println("\n Game Over! The word was: "+ word);
		sc.close();
	}
	private void displayWord() {
		System.out.println("Word:");
		for(char c: word.toCharArray()) {
			if(guessedLetters.contains(c)) {
				System.out.println(c+" ");
			}else {
				System.out.println("_");
			}
		}
		System.out.println();
		
	}
	private boolean isWordGuessed() {
		for(char c:word.toCharArray()) {
			if(!guessedLetters.contains(c)) {
				return false;
			}
		}
		return true;
	}
	
}

public class HangmanGame {
	public static void main(String[] args) {
		Hangman hangman=new Hangman();
		hangman.startGame();
	}

}
