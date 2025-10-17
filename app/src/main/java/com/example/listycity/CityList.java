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
        boolean yesorno = false;
        for (int i = 0; i < cities.size(); i++){
            if (city.getCityName() == cities.get(i).getCityName()){
                if (city.getProvinceName()==cities.get(i).getProvinceName()){
                    yesorno = true;
                }
            }
        }
        return yesorno;
    }

    /**
     * Deletes a city
     * @param city contains the city we want to delete
     */
    public void deletecity (City city) throws Exception {
        boolean yesorno = true;
        for (int i = 0; i < cities.size(); i++) {
            if (city.getCityName() == cities.get(i).getCityName()) {
                if (city.getProvinceName() == cities.get(i).getProvinceName()) {
                    yesorno = false;
                    cities.remove(cities.get(i));
                }
            }
            if (yesorno) {
                throw new Exception("City does not exist in the list");
            }
        }
    }

    public int listlength (){
        return cities.size();
    }

}