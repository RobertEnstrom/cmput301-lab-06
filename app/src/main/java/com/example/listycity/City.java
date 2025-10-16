package com.example.listycity;


/**
 * This Class defines a City
 * @author Robert Enstrom
 * @version 1.0?
 */
public class City implements Comparable{
    private String city;
    private String province;

    /**
     * This makes a City object
     *
     * @param city     holds the city's name
     * @param province holds the provinces name
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * @return returns the cities name
     */
    String getCityName() {
        return this.city;
    }

    /**
     * @return return the provinces name
     */
    String getProvinceName() {
        return this.province;
    }

    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }

}