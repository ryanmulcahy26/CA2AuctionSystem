package org.example.campsitemanagementsystem;

public class RapidHashSC<T> {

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
		return hashTable[hash(key)].get(key);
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
		hashTable[hash(key)].remove(item);
	}

	public void add(T item){
		int index = hash(item.hashCode());

		hashTable[index].add(item);

		System.out.println("Adding " + item + " to chain " + index);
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

	public static void main(String[] args){
		RapidHashSC<String> x = new RapidHashSC<>(10);

		String item;

		do{
			item = ScannerInput.readNextLine("Enter string: ");

			if(!item.equals(""))
				x.add(item);

		}while(!item.equals(""));

		x.displayHashTable();
	}

	public LinkedList<T> getAll() {
		LinkedList<T> results = new LinkedList<>();

		for (int i = 0; i < hashTable.length; i++) {
			hashTable[i].getAll(results);
		}

		return results;
	}
}