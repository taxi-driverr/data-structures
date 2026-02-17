package LinkedList;

class Node{
	/*
	 *  ___
	 * |   |
	 * |___|
	 * 
	 */
	int val;
	Node next;
	public Node(int val) {
		this.val = val;
		this.next = null;
	}
}
public class LinkedList {
	Node head;
	public void insertAtBeginning(int value) {
		Node newNode = new Node(value);
		 //assume there is already a LinkedList exists and 
		//we are pointing newNode to the head of that LinkedList
		newNode.next = head;
		head = newNode;
	}
}
