package com.example.listycity;

/**
 * This is a class representing a city object
 */
public class City implements Comparable {
    private String city;
    private String province;

    /**
     * This constructs a City object
     * @param city: the name of the city
     * @param province: the name of the province
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the city's name
     * @return
     *  the city name
     */
    public String getCity() {
        return city;
    }

    /**
     * Sets the city's name
     * @param city: name to be set
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Gets the province's name
     * @return
     *  the province name
     */
    public String getProvince() {
        return province;
    }

    /**
     * Sets the province's name
     * @param province: name to be set
     */
    public void setProvince(String province) {
        this.province = province;
    }

    @Override
    /** This method compares cities based on city name field
     * @return -1 if the caller is greater than the city name field of called object
     */
    public int compareTo(Object o) {
        City city = (City) o; // typecasting
        return this.city.compareTo(city.getCity());
    }
}
