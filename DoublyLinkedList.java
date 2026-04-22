import java.util.*;
public class DoublyLinkedList<E> implements Iterable<E> {
	private static class Node<E>{    
        private E data;
        private Node<E> previous; // pointer to previous node
        private Node<E> next;     // pointer to next node

        public Node(E data, Node<E> previous, Node<E> next) {
            this.data = data;
            this.previous = previous;
            this.next = next;
        }

        public Node(E data) {
            this(data, null, null);
        }
	}

    private Node<E> head;   // pointer to the first node of this list
    private Node<E> tail;   // pointer to the last node of this list
    private int size;       // the number of nodes currently in this list

    public DoublyLinkedList() {
        tail = head = null;
        size = 0;
    }
    
    public void addFirst(E element){
    	if(isEmpty()){
    		head = new Node<E>(element,null,null);
    		//tail = new Node<E>(element,null,null);
    		head.data = element;
    		tail=head;
    		size++;
    	}
    	else{
    		Node<E> cur = new Node<E>(element,null,head);
    		head.previous = cur;
    		head = cur;
    		size++;
    	}
    }
    
    public void addLast(E element){
    	if(isEmpty()){
    		//head = new Node<E>(element,null,null);
    		tail = new Node<E>(element,null,null);
    		head=tail;
    	}
    	else{
    		Node<E> cur = new Node<E>(element,tail,null);
    		tail.next = cur;
    		tail = cur;
    	}
    	size++;
    }
    
    public E getFirst() throws NoSuchElementException{
    	if(isEmpty()){
    		throw new NoSuchElementException();
    	}
    	return head.data;
    }
    
    public E getLast() throws NoSuchElementException{
    	if(isEmpty()){
    		throw new NoSuchElementException();
    	}
    	return tail.data;
    }
    
    public int size(){
    	return size;
    }
    
    public boolean isEmpty(){
    	if(size!=0)
    		return false;
    	return true;
    }
	
	@Override
	public String toString(){
		StringBuilder n = new StringBuilder("[");
		
		if(!isEmpty()){
			Node<E> cur = head;
			while(cur != null){
				if(cur == tail){
					n.append(cur.data +"]");
					return n.toString();
				}
				else{
					n.append(cur.data + ", ");
					cur=cur.next;
				}
			}
		}
		n.append("]");
		return n.toString();
		
	}
	
	public String toReverseString(){
		StringBuilder n = new StringBuilder("[");
		
		if(!isEmpty()){
			Node<E> cur = tail;
			while(cur != null){
				if(cur == head){
					n.append(cur.data +"]");
					return n.toString();
				}
				else{
					n.append(cur.data + ", ");
					cur=cur.previous;
				}
			}
		}
		n.append("]");
		return n.toString();
	}
	
	public E removeFirst() throws NoSuchElementException{
		if(isEmpty())
			throw new NoSuchElementException();
		E copy = head.data;
		if(size==1){
			head=tail = null;
			size--;
			return copy;
		}
		Node<E> cur = head.next;
		head.next = null;
		head=cur;
		head.previous = null;
		size--;
		return copy;
	}

	public E removeLast() throws NoSuchElementException{
		if(isEmpty())
			throw new NoSuchElementException();
		E copy = tail.data;
		if(size==1){
			head=tail = null;
			size--;
			return copy;
		}
		Node<E> cur = tail.previous;
		cur.next=null;
		tail.previous = null;
		tail=cur;
		size--;
		return copy;
	}	
	
	public void clear(){
		head = new Node<E>(null);
		tail = new Node<E>(null);
		head=tail;
		size = 0;
	}
	
	public boolean add(E e){
		addLast(e);
		return true;
	}
	
	public boolean contains(Object o){
		Node <E> cur = head;
		if(isEmpty())
			return false;
		while(cur != null) {
		if (Objects.equals(cur.data, o))  
            return true;
			cur = cur.next;
		}
		return false;
	}
	
	public boolean remove(Object o){
		Node<E> cur = head;
		while(cur != null){
			if(cur.data.equals((E)o)){
				if(tail==head){
					head.data = null;
					size--;
					return true;
				}
				else if(cur==head){
					head = head.next;
					head.previous = null;
					size--;
					return true;
				}
				else if(cur==tail){
					tail = tail.previous;
					tail.next=null;
					size--;
					return true;
				}
				else{
					cur.next.previous = cur.previous;
					cur.previous.next = cur.next;
					size--;
					return true;
				}
			}
			cur = cur.next;
		}
		return false;
	}
	
	public int indexOf(Object o){
		int count = 0;
		Node <E> cur = head;
		if(isEmpty())
			return -1;
		while(cur != null) {
			if (Objects.equals(cur.data, o))  
	            return count;
	        count++;
			cur = cur.next;
		}
		return -1;
	}
	
	public int lastIndexOf(Object o){
		Node <E> cur = tail;
		int count = size-1;
		while(cur!=null){
			if(cur.data.equals((E)o))
				return count;
			count--;
			cur = cur.previous;
		}
		return -1;
			
	}
	
	public E get(int index) throws IndexOutOfBoundsException{
		int count;
		if(index < 0 || index >= size){
			throw new IndexOutOfBoundsException();
		}
		else{
			Node<E> cur;
			if(index > size/2){
				count = 0;
				cur=head;
				while(count < index){
					cur = cur.next;
					count++;
				}
				return cur.data;
			}
			else{
				count = size-1;
				cur=tail;
				while(count > index){
					cur = cur.previous;
					count--;
				}
				return cur.data;
			}
		}
			
	}
	public E remove(int index) throws IndexOutOfBoundsException{
		if(index < 0 || index >= size){
			throw new IndexOutOfBoundsException();
		}
		else if(index==0 || size==1){
			E copy = head.data;
			removeFirst();
			return copy;
		}
		else if(index==size-1){
			E copy = tail.data;
			removeLast();
			return copy;
		}
		else{
			int count;
			Node<E> cur;
			E copy;
			if(index > size/2){
				cur = tail;
				count = size-1;
				while(count > index){
					count--;
					cur = cur.previous;
				}
				copy = cur.data;
				cur.previous.next = cur.next;
				cur.next.previous = cur.previous;
				size--;
				return copy;
			}
			else{
				count = 0;
				cur = head;
				while(count < index){
					count++;
					cur = cur.next;
				}
				copy = cur.data;
				cur.previous.next = cur.next;
				cur.next.previous = cur.previous;
				size--;
				return copy;
			}
		}
		
	}
	public void add(int index, E element) throws IndexOutOfBoundsException{
		if(index < 0 || index > size){
			throw new IndexOutOfBoundsException();
		}
		else if(index==size ||isEmpty()){
			add(element);
		}
		else if(index==0){
			addFirst(element);
		}
		else{
			Node<E> addOn = new Node<E>(element, null, null);
			int count;
			Node<E> cur;
			E copy = get(index);
			if(index>=size/2){
				count=size-1;
				cur = tail;
				while(count > index){
					cur = cur.previous;
					count--;
				}
				addOn.next = cur;
				addOn.previous = cur.previous;
				cur.previous.next =addOn;
				cur.previous = addOn;
				size++;
			}
			else{
				count=0;
				cur=head;
				while(count < index){
					cur = cur.next;
					count++;
				}
				addOn.next = cur;
				addOn.previous = cur.previous;
				cur.previous.next =addOn;
				cur.previous = addOn;
				size++;
			}
		}
	}
	public E set(int index, E element) throws IndexOutOfBoundsException{
		if(index < 0 || index >= size){
			throw new IndexOutOfBoundsException();
		}
		else{
			int count;
			Node<E> cur;
			E copy = get(index);
			if(index>=size/2){
				count=size-1;
				cur = tail;
				while(count > index){
					cur = cur.previous;
					count--;
				}
				cur.data = element;
			}
			else{
				count=0;
				cur=head;
				while(count < index){
					cur = cur.next;
					count++;
				}
				cur.data = element;
			}
			cur.data = element;
			return copy;
		}
	}
	
	@Override
    public Iterator<E> iterator() {
        return new DoublyLinkedListIterator();
    }

    private class DoublyLinkedListIterator implements Iterator<E> {
        private Node<E> cur = head; 

        @Override
        public boolean hasNext() {
            return cur != null;
        }

        @Override
        public E next() {
            if (cur == null) {
                throw new NoSuchElementException();
            }
            E data = cur.data;
            cur = cur.next;
            return data;
        }
    }
	
}
