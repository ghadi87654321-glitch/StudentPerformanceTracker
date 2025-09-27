package mypackage;

import java.util.Scanner;

public class StudentPerformanceTracker {

		static String studentName = null;
		static String studentId = null;
		static int numCourses = 0;
		static int[] marks = null;
		
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			int choice;
			
			do {
				System.out.println("\nMenu:");
				System.out.println("1. Enter Student Details");
				System.out.println("2. Enter Marks");
				System.out.println("3. Display Marks Info");
				System.out.println("4. Display Student Details");
				System.out.println("5. Exit");
				System.out.println("Enter your choice: ");
				
				while (!sc.hasNextInt()) {
					System.out.print("Please enter a number (1-5): ");
					sc.next();
				}
				choice = sc.nextInt();
				sc.nextLine();
				
				switch (choice) {
				case 1:
					enterStudentDetails(sc);
					break;
				case 2:
					if (numCourses == 0) {
					    System.out.println("Please enter student first (option 1).");
					} else {
						enterMarks(sc);
						displayMarksInfo();
					}
					break;
				case 3:
					if (marks == null) {
					    System.out.println("No marks enterd yet. Please choose option 2 first.");
					} else	{
						displayMarksInfo();
					}
					break;
				case 4:
					if (studentName == null || studentId == null || numCourses == 0) {
					    System.out.println("Please enter student details first (option 1).");
					} else if (marks == null) {
						System.out.println("Name: " + studentName);
						System.out.println("KKU ID: " + studentId);
						System.out.println("No marks entered yet. Choose option 2 to enter marks.");
					} else {
						displayStudentDetails();
					}
					break;
					
				case 5:
					System.out.println("Exiting program...");
					break;
					
				default:
					System.out.println("Invalid choice, try again!");
			}
		} while (choice != 5);
			
		sc.close();
	}
		// ===== Option 1: Enter student Details =====
	static void enterStudentDetails(Scanner sc)	{
		System.out.print("Enter Student Name: ");
		String nameInput = sc.nextLine().trim();
		while (nameInput.isEmpty()) {
			System.out.print("Name cannot be empty. Enter Student Name: ");
			nameInput = sc.nextLine().trim();
		}
		String nameTitleCase = toTitleCase(nameInput);
		
		System.out.print("Enter ID Number: ");
		String idInput = sc.nextLine().trim();
		while (!idInput.matches("4\\d{8}")) {
			System.out.print("Invalid ID. It must start with 4 and be 9 digits. Enter ID Number: ");
			idInput = sc.nextLine().trim();
		}
		
		int courses = readIntInRange(sc, "How many courses last semester? (1-5): ", 1, 5);
		
		studentName = nameTitleCase;
		studentId = idInput;
		numCourses = courses;
		marks = null;
		
		System.out.println("\nStudent details saved successfully!");
		System.out.println("Name: " + studentName);
		System.out.println("KKU ID: " + studentId);
		System.out.println("Number of courses: " + numCourses);
	}
		
		// ===== displayMarksInfo and enterMarks =====
		// ===== Option 2: Display Marks Info =====
		static void enterMarks(Scanner sc) {
			marks = new int[numCourses];
			System.out.println("Enter Marks for " + numCourses + " subjects:");
			for (int i = 0; i < numCourses; i++) {
				 marks[i] = readIntInRange(sc, "Subject " + (i + 1) + ": ", 0, 100);
			}
		} 
					
		// ===== Option 3: Display Marks Info =====
		static void displayMarksInfo() {
			int total = 0;
			int max = marks[0];
			int min = marks[0];
			
			System.out.println("\nMarks Informatin: ");
			for (int i = 0; i < numCourses; i++) {
				int mark = marks [i];
				total += mark;
				if (mark > max) max = mark;
				if (mark < min) min = mark;
				
				String status = (mark >= 60) ? "Pass" : "Fail";
				System.out.println("Course " + (i + 1) + ": " + mark + " -> " + status);
			}
			double average = (double) total / numCourses;
			System.out.println("Total: " + total);
			System.out.println("Average: " + average);
			System.out.println("Highest Mark: " + max);
			System.out.println("Lowest Mark: " + min);		
		}
		// ===== Option 4: Display Marks Info =====
		static void displayStudentDetails( ) {
			System.out.println("Name: " + studentName);
			System.out.println("KKU ID: " + studentId);
			
			int total = 0;
			int max = marks[0], min = marks[0];
			int maxIdx = 0, minIdx = 0;
			
			for (int i = 0; i < numCourses; i++) {
				int m = marks[i];
				total += m;
				if (m > max) {max = m; maxIdx = i; }
				if (m < min) {min = m; minIdx = i; }
			}
			double average = (double) total / numCourses;
		
			System.out.println("Course  Mark  P/F  Avg: " + String.format("%.1f", average));
			System.out.println("==========================================");
			for (int i = 0; i <numCourses; i++) {
				int m = marks[i];
				String pf = (m >= 60) ? "Pass" : "Fail";
				String tag = "";
				if (i == maxIdx) tag = "  Max";
				if (i == minIdx) tag = "  Min";
				System.out.printf("%-8d %-8d %8s %s%n", (i + 1), m, pf, tag);
			}
		}
		static int readIntInRange(Scanner sc, String prompt, int min, int max) {
			System.out.print(prompt);
			while (true) {
				while (!sc.hasNextInt()) {
					System.out.print("Please enter a number between " + min + " and " + max + ": ");
					sc.next();
				}
				int val = sc.nextInt();
				sc.nextLine();
				if (val < min || val > max) {
					System.out.print("Out of range. Enter a number between " + min + " and " + max + ": ");
				} else {
					return val;
				}
			}
		}

		static String toTitleCase(String raw) {
			raw = raw.toLowerCase().trim();
			if (raw.isEmpty()) return raw;
			String[] parts = raw.split("\\s+");
			StringBuilder sb = new StringBuilder();
			for (String p : parts) {
				char first = Character.toUpperCase(p.charAt(0));
				String rest = p.length() > 1 ? p.substring(1) : "";
				sb.append(first).append(rest).append(" ");
			}
			return sb.toString().trim();
		}
    } 