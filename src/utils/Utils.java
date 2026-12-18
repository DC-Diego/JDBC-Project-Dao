package utils;

import java.util.Scanner;

public class Utils {

	public static String columnFormat(String msg, int totalLeft, int totalRight) {
		return String.format("%"+totalLeft+"s", String.format("%-"+totalRight+"s",msg));
		
	}
	
	public static void waiting(Scanner sc) {
		System.out.print("\n\n   ================================================================\r\n"
				+ "   Pressione ENTER para continuar: ");
		sc.nextLine();
		System.out.println("\n\n\n");
	}

	public static void clearConsole() {
	    try {
	        new ProcessBuilder("cmd", "/c", "cls")
	            .inheritIO()
	            .start()
	            .waitFor();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

}
