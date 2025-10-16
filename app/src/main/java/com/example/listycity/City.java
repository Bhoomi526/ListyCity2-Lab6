package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {
    private String city;
    private String province;

    /**
     * Creates a new City object with the given name and province.
     *
     * @param city     the name of the city
     * @param province the province the city belongs to
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city.
     *
     * @return the city name
     */
    String getCityName(){
        return this.city;
    }

    /**
     * Returns the name of the province the city belongs to.
     *
     * @return the province name
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * Compares this city with another city for sorting purposes.
     * Cities are compared alphabetically by their names.
     *
     * @param o the City object to compare to
     * @return a negative integer, zero, or a positive integer as this city
     *         is less than, equal to, or greater than the specified city
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName()); // this.city refers to the city name
    }

    /**
     * Determines equality between two {@link City} objects.
     * Cities are considered equal if both the city and province names match.
     *
     * @param obj the object to compare
     * @return {@code true} if both city and province match, otherwise {@code false}
     */
    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        City other = (City) obj;
        return city.equals(other.city) && province.equals(other.province);
    }

    /**
     * Returns a hash code value for this city.
     *
     * @return hash code based on city and province
     */
    @Override
    public int hashCode() {
        return city.hashCode() + province.hashCode();
    }
}

