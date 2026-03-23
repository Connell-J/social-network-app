package proj5fa24;

/**
 * Title: User
 * 
 * The User class represents a user in a social network. Each user has a name 
 * and a list of friends, allowing users to add, remove, and check friendships.
 * 
 * @author Jesse_Connell
 */

public class User 
{

	private String name; // The name of the user
	private FriendList friends; // The list of friends associated with the user
	private int securityLevel;  // Security level: 0 (friends of friends allowed) or 1 (direct friends only)

	/**
	 * User--
	 * 
	 * Constructs a User object with a given name.
	 * Initializes the user's friend list as empty.
	 * 
	 * 
	 * @param userName the name of the user
	 * @param security the security level
	 */
	public User(String userName) 
	{
		name = userName;
		friends = new FriendList();
		securityLevel = 0;  // Default security level
	}

	/**
	 * getName--
	 * 
	 * Retrieves the name of the user.
	 * 
	 * @return the name of the user
	 */
	public String getName() 
	{
		return name;
	}

	/**
	 * addFriend--
	 * 
	 * Adds another user to this user's friend list.
	 * 
	 * @param theUser the user to be added as a friend
	 */
	public void addFriend(User theUser) 
	{
		friends.addUserToFront(theUser);
	}

	/**
	 * unFriend--
	 * 
	 * Removes a user from this user's friend list.
	 * 
	 * @param theUser the user to be removed from the friend list
	 */
	public void unFriend(User theUser) 
	{
		friends.remove(theUser);
	}

	/**
	 * friendsWith--
	 * 
	 * Checks if a given user is in this user's friend list.
	 * 
	 * @param theUser the user to check for friendship
	 * @return true if the given user is a friend, false otherwise
	 */
	public boolean friendsWith(User theUser) 
	{
		return friends.search(theUser);
	}

	/**
	 * getFriends--
	 * Returns a formatted string of all the user's friends.
	 * 
	 * @return a string representing the user's friends
	 */
	public String getFriends() 
	{
		return friends.listOfFriends();
	}

	/**
	 * getSecurityLevel--
	 * 
	 * retrieves the security level of the user
	 * 
	 * @return securityLevel
	 */
	public int getSecurityLevel() {
		return securityLevel;
	}

	/**
	 * setSecurityLevel--
	 * 
	 * sets the security level to the param
	 * 
	 * @param level
	 */
	public void setSecurityLevel(int level) {
		this.securityLevel = level;
	}

	/**
	 * listFriendsWithSecurity--
	 * 
	 * Returns a list of friends of this user and, if security level allows, their friends.
	 * 
	 * @return a formatted string of friends and optionally friends of friends
	 */

	public String listFriendsWithSecurity() {
		String str = name + " is friends with:\n";

		// Start with the first friend
		Node current = friends.firstFriend();

		while (current != null) {
			User friend = current.getItem(); // Get the current friend
			str += friend.getName() + "\n";

			// If security level is 0, include friends of friends
			if (securityLevel == 0) 
			{
				Node friendCurrent = friend.friends.firstFriend(); // Get the first friend of the friend

				while (friendCurrent != null)
				{
					User friendOfFriend = friendCurrent.getItem();

					// Ensure not the same user and not a direct friend
					if (!friendOfFriend.getName().equals(name) && !friends.search(friendOfFriend)) 
					{
						str += friendOfFriend.getName() + "\n";
					}

					// Traverse friends of friends using a traversal method
					friendCurrent = next(friend.friends, friendCurrent);
				}
			}

			// Traverse the next friend in the list using a traversal method
			current = next(friends, current);
		}

		return str;
	}

	/** 
	 * next--
	 * 
	 * Helper method to traverse to the next friend
	 * 
	 * @param friendList
	 * @param current
	 * @return temp
	 */
	private Node next(FriendList friendList, Node current) 
	{
		Node temp = friendList.firstFriend();
		while (temp != null && temp != current) 
		{
			temp = temp.getNext();
		}
		if (temp != null) {
		    return temp.getNext();  // Return the next node if found
		} else {
		    return null;  // Return null if no valid node was found
		}
	}





	/**
	 * equals--
	 * Determines if this user is equal to another object based on their names.
	 * 
	 * @param theUser the object to compare to this user
	 * @return true if the names are equal, false otherwise
	 */
	@Override
	public boolean equals(Object theUser) 
	{
		if (theUser instanceof User) 
		{
			return name.equals(((User) theUser).name);
		}
		return false;
	}
}

