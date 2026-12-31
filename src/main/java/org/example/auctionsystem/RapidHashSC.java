package org.example.auctionsystem;

public class RapidHashSC<T extends HasId> {

	LinkedList<T>[] hashTable;

	public RapidHashSC(int size){
		hashTable = new LinkedList[size];

		for(int i = 0; i < size; i++)
			hashTable[i] = new LinkedList<>();
	}

	public int hash(int key){
		return Math.floorMod(key, hashTable.length);
	}

	public T get(int key){
		Node<T> current = hashTable[hash(key)].getHead();
		while (current != null){
			if (current.getData().getIdentifier() == key){
				return current.getData();
			}
			current = current.getNext();
		}
		return null;
	}

	public Integer getSize(){
		Integer size=0;
		for(int i=0;i<hashTable.length;i++){
			size += hashTable[i].getSize();
		}
		return size;
	}

	public void add(T item, int key){
		hashTable[hash(key)].add(item);
	}

	public void remove(int key){
		T item = get(key);
		if (item != null){
			hashTable[hash(key)].remove(item);
		}
	}

	public void displayHashTable(){
		System.out.println("\nHash Table (with Separate Chaining)\n==================");

		for(int i = 0; i < hashTable.length; i++){
			System.out.println("\nChain " + i + "\n--------");

			for(int j = 0; j < hashTable[i].getSize(); j++){
				System.out.println(hashTable[i].get(j));
			}
		}
	}

	public LinkedList<T> getAll() {
		LinkedList<T> results = new LinkedList<>();

		for (int i = 0; i < hashTable.length; i++) {
			hashTable[i].getAll(results);
		}

		return results;
	}
}