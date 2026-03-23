package proj5fa24;

/**
 * Title: FriendList
 * 
 * The FriendList class manages a linked list of friends for a user.
 * It provides methods to add, remove, and search for friends, as well as
 * retrieve a list of all friends.
 * 
 * @author Jesse_Connell
 */

public class FriendList 
{

	private Node header; // The header node of the linked list
    private int count;   // The number of friends in the list

    /**
     * FriendList--
     * 
     * Constructs an empty FriendList.
     * Initializes the header node and sets the count to 0.
     */
    public FriendList() 
    {
        header = new Node();
        count = 0;
    }

    /**
     * size--
     * 
     * Retrieves the number of friends in the list.
     * 
     * @return the number of friends in the list
     */
    public int size() 
    {
        return count;
    }
    
    /**
     * firstFriend--
     * 
     * retrieves the next field of the header node which is the first addition to the list
     * 
     * @return the first actual friend in the list
     */
    public Node firstFriend() 
    {
        return header.getNext();
    }

    /**
     * isEmpty--
     * 
     * Checks if the friend list is empty.
     * 
     * @return true if the list is empty, false otherwise
     */
    public boolean isEmpty() 
    {
        return count == 0;
    }

    /**
     * addUserToFront--
     * 
     * Adds a user to the front of the friend list.
     * 
     * @param theUser the user to be added as a friend
     */
    public void addUserToFront(User theUser) 
    {
        Node addedUser = new Node(theUser);
        addedUser.setNext(header.getNext());
        header.setNext(addedUser);
        count++;
    }

    /**
     * remove--
     * 
     * Removes a user from the friend list.
     * 
     * @param theUser the user to be removed from the list
     * @throws FriendNotFoundException if the user is not found in the list or the list is empty
     */
    public void remove(User theUser) throws FriendNotFoundException 
    {
        Node current = header.getNext();
        Node prev = header;

        if (current == null) 
        {
            throw new FriendNotFoundException(theUser.getName() + "'s friend list is empty");
        }

        // Traverse the list to find the user
        while (current != null && !current.getItem().equals(theUser)) 
        {
            prev = current;
            current = current.getNext();
        }

        // If user is not found, throw exception
        if (current == null) 
        {
            throw new FriendNotFoundException(theUser.getName() + " is not in the friend list.");
        }

        // Remove the user from the list
        prev.setNext(current.getNext());
        count--;
    }

    /**
     * search-- 
     * 
     * Searches for a user in the friend list.
     * 
     * @param theUser the user to search for
     * @return true if the user is found, false otherwise
     * @throws FriendNotFoundException if the friend list is empty
     */
    public boolean search(User theUser) throws FriendNotFoundException 
    {
        Node current = header.getNext(); //current holds first node that contains a friend

        if (isEmpty()) 
        {
            throw new FriendNotFoundException("Friend list is empty.");
        }

        // Traverse the list to find the user
        while (current != null) 
        {
            if (current.getItem().equals(theUser)) 
            {
                return true;
            }
            current = current.getNext();
        }
        return false;
    }

    /**
     * listOfFriends--
     * 
     * Retrieves a string representation of all the friends in the list.
     * 
     * @return a string of all friend names, or a message if the list is empty
     */
    public String listOfFriends() 
    {
        String str = ""; // return string
        if (isEmpty()) 
        {
            return "Friend list is empty.\n";
        }

        Node current = header.getNext();
        // Traverse the list and collect the names
        while (current != null) 
        {
            str += current.getItem().getName() + "\n";
            current = current.getNext();
        }
        return str;
    }
}

