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
    void testhasanddeletecities (){
        CityList cityList = mockCityList(); //Makes the list of cities
        City city = new City("Calgary", "AB");
        cityList.add(city);

        assertEquals(2, cityList.listlength()); //Should pass as length is 2 (There is a previous city in the list)

        if (cityList.hasCity(city)){ //Should not throw a RuntimeException
            cityList.deletecity(city);
        }
        else{
            throw new RuntimeException();
        }

        assertEquals(2, cityList.listlength()); // Will fail as the length should be 1

        if (cityList.hasCity(city)){ // Will throw runtime exception
            cityList.deletecity(city);
        }
        else{
            throw new RuntimeException();
        }
    }
}
