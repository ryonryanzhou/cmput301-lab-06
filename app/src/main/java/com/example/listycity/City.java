package com.example.listycity;

import java.util.Objects;

/**
 * Represents a city with its name and corresponding province.
 * <p>
 * This class stores the name of a city and the province it belongs to.
 * It provides methods for retrieving city and province names, comparing cities,
 * and checking for equality between {@code City} objects.
 * </p>
 *
 * @author
 * @version 1.0
 */
public class City implements Comparable<City> {

    /** The name of the city. */
    private String city;

    /** The name of the province where the city is located. */
    private String province;

    /**
     * Constructs a new {@code City} object with the specified city and province names.
     *
     * @param city the name of the city
     * @param province the name of the province
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city.
     *
     * @return the name of the city
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Returns the name of the province where the city is located.
     *
     * @return the name of the province
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city to another city based on their names in lexicographical order.
     * <p>
     * This method allows {@code City} objects to be sorted alphabetically by city name.
     * </p>
     *
     * @param o the city to be compared
     * @return a negative integer, zero, or a positive integer as this city's name
     *         is less than, equal to, or greater than the specified city's name
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName());
    }

    /**
     * Indicates whether some other object is "equal to" this one.
     * <p>
     * Two {@code City} objects are considered equal if both their city and province names are equal.
     * </p>
     *
     * @param obj the reference object with which to compare
     * @return {@code true} if this object is the same as the obj argument; {@code false} otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        City other = (City) obj;
        return Objects.equals(city, other.city) &&
                Objects.equals(province, other.province);
    }

    /**
     * Returns a hash code value for the city.
     * <p>
     * The hash code is computed based on both the city and province names.
     * </p>
     *
     * @return a hash code value for this city
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}
