package com.c;

class Node {
	int data;
	Node next;

	public Node(int data) {
		this.data = data;
		this.next = null;
	}
}

public class InsertAtNthPosition {
	Node head;

	// Insert at nth position (1-based index)
	public void insertAtPosition(int data, int pos) {
		Node newNode = new Node(data);

		if (pos == 1) {
			newNode.next = head;
			head = newNode;
			return;
		}

		Node temp = head;
		for (int i = 1; i < pos - 1 && temp != null; i++) {
			temp = temp.next;
		}

		if (temp == null) {
			System.out.println("Position out of range.");
			return;
		}

		newNode.next = temp.next;
		temp.next = newNode;
	}

	// Display the list
	public void display() {
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data + " -> ");
			temp = temp.next;
		}
		System.out.println("null");
	}

	public static void main(String[] args) {
		InsertAtNthPosition list = new InsertAtNthPosition();
		list.insertAtPosition(10, 1); // Insert at position 1
		list.insertAtPosition(20, 2); // Insert at position 2
		list.insertAtPosition(30, 2); // Insert at position 2
		list.insertAtPosition(40, 4); // Insert at position 4

		System.out.println("Linked List after insertions:");
		list.display();
	}
}
