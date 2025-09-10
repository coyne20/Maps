package com.cwj;

import java.util.Map;
import java.util.HashMap;

public class Maps {

    public static void main(String[] args) {

        //The Map declaration shown below needs to hold types of Java classes and not primitive types
        Map<String, Integer> employees = new HashMap<>(); //Polymorphism example

        //Order of insertion is not determined here
        //Put can either insert or update a keys value
        employees.put("Anoop",1234);
        employees.put("Anand",5678);
        employees.put("Anjali",9012);
        employees.put("Arjun",3456);

        //Display all entries in a hashmap
        System.out.println(employees);

        //Retrieve the value of a given key
        System.out.println("Value of key Arjun: "+employees.get("Arjun"));

        //Checks to see if a key exists for a known value
        System.out.println(employees.containsKey("Anjali"));

        //Checks to see if a value exists for a key value
        System.out.println(employees.containsValue(1234));

        //Update an existing value
        employees.put("Anoop",1000);

        //Update an existing value if the key exists
        employees.replace("Milan",9876);

        //Display all entries in a hashmap
        System.out.println(employees);

        //Remove a key value pair
        employees.remove("Anjali");
        System.out.println(employees);
    }


}
