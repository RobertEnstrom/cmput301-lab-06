package com.example.listycity;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps a list of city objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     *
     * @param city Contains the city object
     *             This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     *
     * @return Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * Returns a boolean depending if the city is in the list or not
     * @param city  Contains the city object we want to test for
     * @return True if the city is in the list. False is not.
     */

    public boolean hasCity (City city){
        //boolean inlist = cities.contains(city);
        return cities.contains(city);
    }

    /**
     * Deletes a city
     * @param city contains the city we want to delete
     */
    public void deletecity (City city){
        cities.remove(city);
    }

    public int listlength (){
        return cities.size();
    }

}