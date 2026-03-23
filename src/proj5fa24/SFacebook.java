package proj5fa24;

/**
 * Title: SFaceBook
 * 
 * The SFacebook class manages a social network, allowing users to add friends,
 * break friendships, and retrieve friend lists. It supports dynamic expansion
 * of its internal user array.
 * 
 * @author Jesse_Connell
 */

public class SFacebook 
{

	private User[] theMembers; // Array to store users in the social network
	private int count; // Number of users currently in the network

	/**
	 * SFacebook--
	 * 
	 * Constructs an empty social network with an initial capacity of 10 users.
	 */
	public SFacebook() 
	{
		this.theMembers = new User[10]; // Initialize the array with size 10
		this.count = 0; // Initialize the count of users to 0
	}

	/** updated for EC
	 * addToFaceBook--
	 * 
	 * Adds a new user to the social network.
	 * 
	 * @param name the name of the user to be added
	 * @param securityLevel the level of security of each users friend list
	 */
	public void addToFaceBook(String name, int securityLevel) 
	{
		// Check if the array is full; expand capacity if needed
		if (count == theMembers.length)
		{
			expandCapacity();
		}
		//creates new user and sets its security level
		User newUser = new User(name);
	    newUser.setSecurityLevel(securityLevel);
	    
		// Add the new user and increment the count
		theMembers[count++] = new User(name);
	}

	/**
	 * makeFriends--
	 * 
	 * Establishes a friendship between two users.
	 * 
	 * @param name1 the name of the first user
	 * @param name2 the name of the second user
	 * @throws FriendNotFoundException if one or both users are not found, or if a user attempts to befriend themselves
	 */
	public void makeFriends(String name1, String name2) throws FriendNotFoundException 
	{
		// Find both users in the network
		User user1 = findFriend(name1);
		User user2 = findFriend(name2);

		// Check if either user is not found
		if (user1 == null || user2 == null)
		{
			throw new FriendNotFoundException("One or both of the users were not found.");
		}
		// Prevent a user from befriending themselves
		else if (name1.equals(name2)) 
		{
			throw new FriendNotFoundException("User cannot be friends with themselves.");
		}

		// Add each user as a friend to the other
		user1.addFriend(user2);
		user2.addFriend(user1);
	}

	/**
	 * breakFriendship--
	 * 
	 * Breaks a friendship between two users.
	 * 
	 * @param name1 the name of the first user
	 * @param name2 the name of the second user
	 * @throws FriendNotFoundException if one or both users are not found
	 */
	public void breakFriendship(String name1, String name2) throws FriendNotFoundException 
	{
		// Find both users in the network
		User user1 = findFriend(name1);
		User user2 = findFriend(name2);

		// Check if either user is not found
		if (user1 == null || user2 == null) 
		{
			throw new FriendNotFoundException("One or both of the users were not found.");
		}

		// Remove each user from the other's friend list
		user1.unFriend(user2);
		user2.unFriend(user1);
	}

	/**
	 * getFriends--
	 * 
	 * Retrieves a string representation of the friends of a specific user.
	 * 
	 * @param name the name of the user
	 * @return a string representation of the user's friends
	 * @throws FriendNotFoundException if the user is not found
	 */
	public String getFriends(String name) throws FriendNotFoundException
	{
		// Find the user by name
		User theUser = findFriend(name);

		// Check if the user is found
		if (theUser == null) 
		{
			throw new FriendNotFoundException("User not found.");
		}

		// Return the list of friends as a string
		return theUser.getFriends();
	}

	/**
	 * getFriendStatus--
	 * 
	 * Checks if two users are friends.
	 * 
	 * @param name1 the name of the first user
	 * @param name2 the name of the second user
	 * @return true if the two users are friends, false otherwise
	 * @throws FriendNotFoundException if one or both users are not found
	 */
	public boolean getFriendStatus(String name1, String name2) throws FriendNotFoundException 
	{
		// Find both users in the network
		User user1 = findFriend(name1);
		User user2 = findFriend(name2);

		// Check if either user is not found
		if (user1 == null || user2 == null) 
		{
			throw new FriendNotFoundException("One or both of the users were not found.");
		}

		// Return the friendship status
		return user1.friendsWith(user2);
	}
	
	public void listFriendsWithSecurity(String name) throws FriendNotFoundException
	{
        User user = findFriend(name);

        if (user == null) 
        {
            throw new FriendNotFoundException("User not found.");
        }

        System.out.println(user.listFriendsWithSecurity());
    }

	/**
	 * toString--
	 * 
	 * Returns a string representation of the entire social network.
	 * 
	 * @return a formatted string showing each user and their friends
	 */
	@Override
	public String toString() 
	{
		String str = "";

		// Iterate through all users and list their friends
		for (int i = 0; i < count; i++)
		{
			User theUser = theMembers[i];
			try 
			{
				str += theUser.getName() + " is friends with:\n" + getFriends(theUser.getName()) + "\n";
			} 
			catch (FriendNotFoundException ex) 
			{
				str += theUser.getName() + " has no friends or cannot be found.\n";
			}
		}

		return str;
	}

	/**
	 * findFriend--
	 * 
	 * Finds a user in the network by their name.
	 * 
	 * @param name the name of the user to search for
	 * @return the User object if found, or null if not found
	 */
	private User findFriend(String name) 
	{
		// Iterate through the members array to find the user
		for (int i = 0; i < count; i++) 
		{
			if (theMembers[i].getName().equals(name))
			{
				return theMembers[i];
			}
		}
		return null; // Return null if the user is not found
	}

	/**
	 * expandCapacity--
	 * 
	 * Expands the capacity of the user array when it becomes full.
	 */
	private void expandCapacity()
	{
		// Create a new array with double the current size
		User[] newMembers = new User[theMembers.length * 2];

		// Copy all users from the old array to the new array
		for (int i = 0; i < count; i++) 
		{
			newMembers[i] = theMembers[i];
		}

		// Update the reference to the new array
		theMembers = newMembers;
	}
}
