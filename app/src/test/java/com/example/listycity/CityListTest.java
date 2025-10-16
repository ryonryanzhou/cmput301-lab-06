package com.example.listycity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CityListTest {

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

        // Original city object
        City yellowknife = new City("Yellowknife", "Northwest Territories");
        cityList.add(yellowknife);

        // Adding same object again should throw
        assertThrows(IllegalArgumentException.class, () -> cityList.add(yellowknife));

        // New city object with same name/province should also throw
        City duplicate = new City("Yellowknife", "Northwest Territories");
        assertThrows(IllegalArgumentException.class, () -> cityList.add(duplicate));
    }

    @Test
    void testGetCities() {
        CityList cityList = mockCityList();

        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));

        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);

        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    void testHasCity() {
        CityList cityList = mockCityList();
        City edmonton = new City("Edmonton", "Alberta");
        City regina = new City("Regina", "Saskatchewan");

        assertTrue(cityList.hasCity(edmonton));
        assertFalse(cityList.hasCity(regina));
    }

    @Test
    void testDeleteCity() {
        CityList cityList = mockCityList();
        City edmonton = new City("Edmonton", "Alberta");

        cityList.delete(edmonton);
        assertFalse(cityList.hasCity(edmonton));
    }

    @Test
    void testDeleteCityException() {
        CityList cityList = mockCityList();
        City regina = new City("Regina", "Saskatchewan");

        assertThrows(IllegalArgumentException.class, () -> cityList.delete(regina));
    }

    @Test
    void testCountCities() {
        CityList cityList = mockCityList(); // 1 city
        assertEquals(1, cityList.countCities());

        cityList.add(new City("Regina", "Saskatchewan")); // add another
        assertEquals(2, cityList.countCities());
    }
}
