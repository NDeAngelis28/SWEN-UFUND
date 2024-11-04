package com.ufund.api.ufundapi.model;

public class Donator {
    String name;
    Double donation;

    public Donator(String name, Double donation) {
        this.name = name;
        this.donation = donation;
    }

    public String getName() {
        return name;
    }

    public Double getDonation() {
        return donation;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDonation(Double donation) {
        this.donation = donation;
    }

    @Override
    public String toString() {
        return "Donator{" +
                "name='" + name + '\'' +
                ", donation=" + donation +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Donator donator = (Donator) o;

        if (name != null ? !name.equals(donator.name) : donator.name != null) return false;
        return donation != null ? donation.equals(donator.donation) : donator.donation == null;
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    
}
