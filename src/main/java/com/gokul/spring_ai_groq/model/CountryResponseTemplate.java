package com.gokul.spring_ai_groq.model;

public class CountryResponseTemplate {

    private String countryName;
    private String majorLanguage;
    private String continent;
    private String nationalBird;
    private String nationalAnimal;

    public CountryResponseTemplate(String countryName, String majorLanguage, String continent, String nationalBird, String nationalAnimal) {
        this.countryName = countryName;
        this.majorLanguage = majorLanguage;
        this.continent = continent;
        this.nationalBird = nationalBird;
        this.nationalAnimal = nationalAnimal;
    }

    public CountryResponseTemplate() {

    }

    public String getCountryName() {
        return countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    public String getMajorLanguage() {
        return majorLanguage;
    }

    public void setMajorLanguage(String majorLanguage) {
        this.majorLanguage = majorLanguage;
    }

    public String getContinent() {
        return continent;
    }

    public void setContinent(String continent) {
        this.continent = continent;
    }

    public String getNationalBird() {
        return nationalBird;
    }

    public void setNationalBird(String nationalBird) {
        this.nationalBird = nationalBird;
    }

    public String getNationalAnimal() {
        return nationalAnimal;
    }

    public void setNationalAnimal(String nationalAnimal) {
        this.nationalAnimal = nationalAnimal;
    }


}
