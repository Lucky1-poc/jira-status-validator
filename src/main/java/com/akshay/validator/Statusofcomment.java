package com.akshay.validator;


import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Statusofcomment 
{
	

	

	    public static void main(String[] args) {

	        Scanner scanner = new Scanner(System.in);

	        // Valid Scenario Status List
	        List<String> validScenarioStatus = Arrays.asList(
	                "In Progress",
	                "Pass",
	                "Not Tested",
	                "Failed"
	        );

	        // Valid Story Status List
	        List<String> validStoryStatus = Arrays.asList(
	                "Hold",
	                "In Progress",
	                "Completed"
	        );

	        System.out.println("==================================");
	        System.out.println(" Jira Status Validation POC ");
	        System.out.println("==================================");

	        // User Input
	        System.out.print("Enter Scenario Status: ");
	        String scenarioStatus = scanner.nextLine().trim();

	        System.out.print("Enter Story Status: ");
	        String storyStatus = scanner.nextLine().trim();

	        // Validation Logic
	        boolean isScenarioValid =
	                validScenarioStatus.contains(scenarioStatus);

	        boolean isStoryValid =
	                validStoryStatus.contains(storyStatus);

	        // Final Validation
	        if (!isScenarioValid || !isStoryValid) {

	            System.out.println();
	            System.out.println(
	                    "Please add the status of scenario or story in comment."
	            );

	        } else {

	            System.out.println();
	            System.out.println(
	                    "Status Updated Successfully."
	            );
	        }

	        scanner.close();
	    }
	}

