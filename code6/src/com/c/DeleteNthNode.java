package com.c;

class Node1 {
	int data;
	Node1 next;

	Node1(int data) {
		this.data = data;
		this.next = null;
	}
}

public class DeleteNthNode {
	Node1 head;

	// Insert at end
	public void insert(int data) {
		Node1 newNode = new Node1(data);
		if (head == null) {
			head = newNode;
			return;
		}
		Node1 temp = head;
		while (temp.next != null) {
			temp = temp.next;
		}
		temp.next = newNode;
	}

	// Delete node at given position
	public void deleteAtPosition(int pos) {
		if (head == null) {
			System.out.println("List is empty.");
			return;
		}

		if (pos == 1) {
			head = head.next;
			return;
		}

		Node1 temp = head;
		for (int i = 1; i < pos - 1 && temp != null; i++) {
			temp = temp.next;
		}

		if (temp == null || temp.next == null) {
			System.out.println("Position out of range.");
			return;
		}

		temp.next = temp.next.next;
	}

	// Display list
	public void display() {
		Node1 temp = head;
		while (temp != null) {
			System.out.print(temp.data + " -> ");
			temp = temp.next;
		}
		System.out.println("null");
	}

	public static void main(String[] args) {
		DeleteNthNode list = new DeleteNthNode();
		list.insert(10);
		list.insert(20);
		list.insert(30);
		list.insert(40);

		System.out.println("Original List:");
		list.display();

		list.deleteAtPosition(2); // Delete 2nd node

		System.out.println("After deleting 2nd node:");
		list.display();
	}
}
