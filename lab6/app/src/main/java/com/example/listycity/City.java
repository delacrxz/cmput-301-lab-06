package com.example.listycity;

import androidx.annotation.Nullable;

/**
 * This is a class that defines a City
 */
public class City implements Comparable {
    private String city;
    private String province;

    /**
     * The constructor of the a City object
     * @param city city name to be set
     * @param province province name to be set
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * This method returns the city name
     * @return a string of the city name
     */
    public String getCity() {
        return city;
    }

    /**
     * This method returns the province name
     * @return a string of the province name
     */
    public String getProvince() {
        return province;
    }

    /**
     * This method compares cities based on city name field
     * @param o the object to be compared.
     * @return -1 if the caller is greater than the name of the called object
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o;   // typecasting
        return this.city.compareTo(city.getCity());
    }

    /**
     * This method compares the values of the objects' attributes
     * @param obj the object to be compared to
     * @return true if the attribute values match, false otherwise
     */
    @Override
    public boolean equals(@Nullable Object obj) {
        City other_city = (City) obj;
        if (city.equals(other_city.city) && province.equals(other_city.province))
            return true;
        return false;
    }
}
