package com.codegnan.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class CollectionMethods_Demo {

	public static void main(String[] args) {
		Collection <String>fruits=new ArrayList<>();//type safety
		System.out.println("-----add()--------");
		fruits.add("Apple");     //use generics topic
		fruits.add("banana");
		fruits.add("cherry");
		fruits.add("kiwi");
		fruits.add("pineapple");
		System.out.println("fruits after add :"+fruits);
		System.out.println("----add()---------");
		Collection<String>moreFruits=new ArrayList<String>();
		moreFruits.add("mango");
		moreFruits.add("graphes");
		moreFruits.add("orange");
		moreFruits.add("papaya");
		fruits.addAll(moreFruits);
		System.out.println("fruits after addAll() :"+fruits);
		System.out.println("-----remove()----------");
		fruits.remove("banana");
		System.out.println("fruits after remove(banana) :"+fruits);
		System.out.println("-----removeAll()------");
		Collection<String>removeList=new ArrayList<>();
		removeList.add("mango");
		removeList.add("cherry");
		removeList.add("papaya");
		fruits.removeAll(removeList);
		System.out.println("Ater remove all(mango.cherry,papaya)------"+fruits);
		
		
		System.out.println("---------retainAll()----------");
		Collection<String>retainAll=new ArrayList<>();
		retainAll.add("apple");
		retainAll.add("graphes");
		retainAll.add("orange");
		fruits.retainAll(retainAll);
		System.out.println("Fruits after retauinAll(apple,graphes,orange) :"+fruits);
		System.out.println("Contains Apple :"+fruits.contains("apple"));
		System.out.println("Contains pineApple :"+fruits.contains("pineapple"));
		
		Collection<String>checkList=new ArrayList<>();
		checkList.add("apple");
		checkList.add("graphes");
		System.out.println("contains all(apple,graphes) :"+fruits.containsAll(checkList));
		System.out.println("fruits size :"+fruits.size());
		
		System.out.println("is collection empty ? :"+fruits.isEmpty());
		
		
		//toArray : Converts collecttion to array. 
		Object[] fruitArray=fruits.toArray();
		System.out.println("Fruits as array");
		for(int i=0;i<fruitArray.length;i++) {
			System.out.println(fruitArray[i]+" : ");
		}
		System.out.println("------iterator()-------");
		System.out.println("Iterator using iterator");
		Iterator<String>itr=fruits.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next()+ " ");
		}
		
		fruits.clear();
		System.out.println("fruit after clear() : "+fruits);
		System.out.println("fruits list is empty? : "+fruits.isEmpty());
	}

}
