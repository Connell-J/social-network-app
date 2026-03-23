package proj5fa24;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Title: Project5
 * 
 * The Project5 class processes a file containing commands for manipulating
 * a social network, represented by an instance of the SFacebook class. 
 * It reads the commands and performs actions like adding users, making
 * friends, breaking friendships, listing friends, and checking if two
 * users are friends.
 * 
 * The social network's state is printed after each change in the command type.
 * 
 * @author Jesse_Connell
 */

public class Project5 
{
	public static void main(String args[])
	{
		SFacebook facebook = new SFacebook(); //new SFacebook object to store the users

		try (Scanner scnr = new Scanner(new File("fBDataSecurity.txt"))) 
		{
			char previousCommand = '\0'; // Variable to track the last command type

			//process each line in the file
			while (scnr.hasNextLine()) 
			{
				String cmd = scnr.nextLine(); // Read each command line
				Scanner linescnr = new Scanner(cmd); // Create a scanner for the line
				char currentCommand = linescnr.next().charAt(0); // stores the current command type

				// If the command type changes and it's not the first iteration, print the network state
				if (currentCommand != previousCommand) 
				{
					System.out.println("\nDisplaying current state of the social network:");
					System.out.println(facebook.toString());
				}

				// Process the command based on its type
				try 
				{
					if (currentCommand == 'P') 
					{
						// Add user with security level
						String name = linescnr.next();  // Store the user's name
						int securityLevel = linescnr.nextInt();  // Store the user's security level
						facebook.addToFaceBook(name, securityLevel); // Add the user to the network
						System.out.println("Adding user: " + name);
						System.out.println("User added: " + name + "\n");
					} 
					// Make two users friends
					else if (currentCommand == 'F') 
					{
						String name1 = linescnr.next();  // Stores the first user's name
						String name2 = linescnr.next();  // Stores the second user's name
						facebook.makeFriends(name1, name2);  // Make them friends
						System.out.println("Friending " + name1 + " and " + name2);
						System.out.println(name1 + " and " + name2 + " are now friends.\n");
					} 
					// Break friendship between two users
					else if (currentCommand == 'U') 
					{
						String name1 = linescnr.next();  // Stores the first user's name
						String name2 = linescnr.next();  // Stores the second user's name
						facebook.breakFriendship(name1, name2);  // Break the friendship
						System.out.println(name1 + " and " + name2 + " are no longer friends.\n");
					}
					// List a user's friends
					else if (currentCommand == 'L') 
					{
						String name = linescnr.next(); // Stores the user's name
						System.out.println("Listing friends of " + name + ":");
						System.out.println(facebook.getFriends(name));
					} 
					// Check if two users are friends
					else if (currentCommand == 'Q') 
					{
						String name1 = linescnr.next();  // Get the first user's name
						String name2 = linescnr.next();  // Get the second user's name
						boolean areFriends = facebook.getFriendStatus(name1, name2);  // Check if they are friends
						if (areFriends)
							System.out.println(name1 + " and " + name2 + " are friends.\n" );
						else
							System.out.println(name1 + " and " + name2 + " are not friends.\n" );
					}
					else if (currentCommand == 'V') 
					{
						// List friends and friends of friends based on security level
						String name = linescnr.next();  // Get the user's name
						System.out.println("Listing friends of " + name + " based on security level:");
						facebook.listFriendsWithSecurity(name); // Display the result
					}
			} 
			// Handle the case where a friend is not found
			catch (FriendNotFoundException ex) 
			{
				System.out.println(ex.toString() + "\n");
			} 

			// Update the previous command
			previousCommand = currentCommand;
			linescnr.close();
		}

		// Print the final state of the network after processing all commands
		System.out.println("\nFinal state of the social network:");
		System.out.println(facebook.toString());
	} 
	// Handle the case where the input file is not found
	catch (FileNotFoundException ex) 
	{
		System.out.println(ex.toString());
	}
}
}


