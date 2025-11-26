package Stacks;
import Queues.Dynamic_Queue;
public class Stack_UsingQueue {
	private Dynamic_Queue Q;
	
	public Stack_UsingQueue() {
		Q= new Dynamic_Queue();
	}
	
	public int size() {
		return Q.size();
	}
	
	public boolean Isempty() {
		return Q.Isempty();
	}
	public void push(int item) throws Exception{
		Q.Enqueue(item);
	}
	public int pop() throws Exception {
		Dynamic_Queue hlpq=new Dynamic_Queue();
		while(Q.size()>1) {
			hlpq.Enqueue(Q.Dequeue());
			
				
		}
		int rv=Q.Dequeue();
		while(hlpq.size()>0) {
			Q.Enqueue(hlpq.Dequeue());
			
		}
		return rv;
	}
	//peek method banana baki hai
}
