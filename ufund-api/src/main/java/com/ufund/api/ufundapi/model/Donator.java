package com.ufund.api.ufundapi.model;


public class Donator {
    String name;
    Double donations;
    static final String STRING_FORMAT = "Need [name=%s, dontions=%d]";


    public Donator(String name, Double donations) {
        this.name = name;
        this.donations = donations;
    }

    public String getName() {
        return name;
    }

    public Double getDonations() {
        return donations;
    }

    public void setDonations(Double donations) {
        if (this.donations != 0) {
            this.donations += donations;
        }else{
            this.donations = donations;
        }
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return String.format(STRING_FORMAT, name, donations);
    }

    public void setDonations(String donations) {
        this.donations = Double.parseDouble(donations);
    }

}
