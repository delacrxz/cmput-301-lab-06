package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


/**
 * This class holds or City type objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This method adds a City type object to the cities list
     * @param city the object to add
     */
    public void add(City city) {
        if (cities.contains(city))
            throw new IllegalArgumentException();
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     * @return Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * When given a city, return whether or not it belongs in the list
     * @param city the city to be checked if it belongs in the list
     * @return true if the given city is in the list, false otherwise
     */
    public boolean hasCity(City city) {
        for (City list_city : cities) {
            if (list_city.equals(city))
                return true;
        }
        return false;
    }

    /**
     * Checks if a city is present in the list.
     * If it does then remove it, throw an exception otherwise.
     * @param city the city to be deleted
     */
    public void delete(City city) {
        if (this.hasCity(city)) {
            cities.remove(city);
        } else {
            throw new IllegalArgumentException();
        }
    }

    /**
     * Returns how many cities are in the list.
     * @return int representing list's city count
     */
    public int countCities() {
        return cities.size();
    }
}
