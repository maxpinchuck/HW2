package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;
	//       - an array of Collectibles (it may be larger than the number of items actually stored)
	private Collectible[] collectibles;
	//       - an int that counts how many items are actually stored
	private int currentCount;

	public NaiveInventory() {
		collectibles = new Collectible[INITIAL_CAPACITY];
		currentCount = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		int currLen = collectibles.length;
		if (currentCount == currLen) {
			Collectible[] newCollectibles = new Collectible[currLen * 2];
			for (int i = 0; i < currLen; i++)
				newCollectibles[i] = collectibles[i];
			collectibles = newCollectibles;
		}
		collectibles[currentCount] = collectible;
		currentCount++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0;
		for (int i = 0; i < currentCount; i++)
			totalWeight += collectibles[i].getWeight();
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return currentCount;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return collectibles;
	}
}
