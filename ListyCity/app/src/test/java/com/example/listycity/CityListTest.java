package com.example.listycity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CityListTest {
    private CityList mockCityList(){
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return  cityList;
    }

    private City mockCity() {
        return new City("Edmonton", "AB");
    }

    @Test
    public void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1,cityList.getCities().size());
        City c = new City("Regina","SK");
        cityList.add(c);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(c));
    }

    @Test
    public void testAddException() {
        CityList cityList = mockCityList();
        City c = new City("Yellowknife", "NW");
        cityList.add(c);
        assertThrows(IllegalArgumentException.class, ()->{cityList.add(c);});

    }

    @Test
    public void testGetCities() {
        CityList cityList = mockCityList();
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        City c = new City("Charlottetown", "PEI");
        cityList.add(c);
        assertEquals(0, c.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    public void testHasCity() {
        CityList cityList = mockCityList();
        City c = new City("Edmonton", "AB");
        assertTrue(cityList.hasCity(c));
        assertFalse(cityList.hasCity(new City("Calgary", "AB")));
    }

    @Test
    public void testDeleteCity() {
        CityList cityList = mockCityList();
        City c = new City("Edmonton", "AB");
        cityList.delete(c);
        assertFalse(cityList.hasCity(c));
    }

    @Test
    public void testDeleteCityThrowsException() {
        CityList cityList = mockCityList();
        City c = new City("Vancouver", "BC");
        assertThrows(IllegalArgumentException.class, ()->{cityList.delete(c);});
    }

    @Test
    public void testCountCities() {
        CityList cityList = new CityList();
        assertEquals(0, cityList.countCities());
        cityList.add(new City("Regina", "SK"));
        cityList.add(new City("Edmonton", "AB"));
        assertEquals(2, cityList.countCities());
    }
}
