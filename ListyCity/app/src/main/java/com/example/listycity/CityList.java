package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This class holds our City type objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This method adds a City type object to the cities list
     * @param c: the object to add
     * //@throws: IllegalArgumentException if c already exists in the cities list
     */
    public void add(City c) {
        if(cities.contains(c)) {
            throw new IllegalArgumentException();
        }
        cities.add(c);
    }

    /**
     * This returns a sorted list of cities
     * @return
     *  Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * This checks to see whether the list contains the given city
     * @param c: the object to check
     * @return
     *  Return true if the city exists in the list and false otherwise
     */
    public boolean hasCity(City c) {
        return cities.contains(c);
    }

    /**
     * This deletes city object from list
     * @param c: City object to delete
     */
    public void delete(City c) {
        if (!cities.contains(c)) {
            throw new IllegalArgumentException();
        }
        cities.remove(c);
    }

    /**
     * this returns the number of cities in the list
     * @return
     *  a sorted list of City objects
     */
    public int countCities() {
        return cities.size();
    }
}