package com.example.listycity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CityListTest {
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }
    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }
    @Test
    void testGetCities() {
        CityList cityList = mockCityList();
        // This line checks if the first city in the cityList (retrieved by cityList.getCities().get(0))
        // is the same as the city returned by mockCity()
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        // This pushes down the original city
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);
        // Now the original city should be at position 1
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    void testhasCity (){
        CityList cityList = mockCityList(); //Makes the list of cities
        assertTrue(cityList.hasCity(new City ("Edmonton", "Alberta"))); // It exists in the list so it will work
        assertFalse(cityList.hasCity(new City("Dildo", "Newfoundland"))); // Does not exist in city list so it will pass
    }

    @Test
    void testdeleteCity (){
        CityList cityList = mockCityList(); //Makes the list of cities
        Exception exception = assertThrows(Exception.class,() -> cityList.deletecity(new City ("Calgary", "Alberta"))); //City doesn't exist so we will get exception
        try {cityList.deletecity(new City("Edmonton", "Alberta"));} //City does exist so we don't have any exceptions
        catch (Exception e){}
        assertEquals(0, cityList.listlength()); // Should be true as we removed Edmonton
    }

    @Test
    void testcityCount (){
        CityList cityList = mockCityList(); //Makes the list of cities
        assertTrue( 1 == cityList.listlength());//Should work as list length is 1
        assertFalse(2 == cityList.listlength());  //Should work as list length is not 2
    }
}
