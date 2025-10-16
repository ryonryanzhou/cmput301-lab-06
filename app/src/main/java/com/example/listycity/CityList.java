package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a list of City objects.
 * Provides methods to add, remove, check, and count cities,
 * as well as retrieve a sorted list of cities.
 */
public class CityList {

    /** Internal list that stores the City objects. */
    private List<City> cities = new ArrayList<>();

    /**
     * Adds a city to the list if it does not already exist.
     *
     * @param city The City object to add.
     * @throws IllegalArgumentException if the city already exists in the list.
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException("City already exists in the list");
        }
        cities.add(city);
    }

    /**
     * Returns a sorted list of cities by their name.
     * Does not modify the internal list.
     *
     * @return A new List containing all cities in sorted order.
     */
    public List<City> getCities() {
        List<City> list = new ArrayList<>(cities);
        Collections.sort(list);
        return list;
    }

    /**
     * Checks whether a given city exists in the list.
     *
     * @param city The City object to check for.
     * @return true if the city exists in the list; false otherwise.
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Deletes a city from the list if it exists.
     *
     * @param city The City object to remove.
     * @throws IllegalArgumentException if the city is not found in the list.
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException("City not found in the list");
        }
        cities.remove(city);
    }

    /**
     * Returns the number of cities currently in the list.
     *
     * @return The size of the city list.
     */
    public int countCities() {
        return cities.size();
    }
}
