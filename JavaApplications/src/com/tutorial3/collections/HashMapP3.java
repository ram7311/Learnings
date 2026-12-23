package com.tutorial3.collections;
//Duplicates         : Keys are not allowed but values allowed
//Null values        : for keys only one but for values allowed
//Insertion Order    : Preserved
//Heterogenious      : Allowed


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class HashMapP3 {

	public static void main(String[] args) {

		Map<Integer, String> map = new HashMap<>();
		map.put(1, "Java");
		map.put(2, "Spring");
		map.put(3, "Boot");

		for (Map.Entry<Integer, String> entry : map.entrySet()) {
			System.out.println(entry.getKey() + " = " + entry.getValue());
		}

	}}
