package com.systemdesign.hashmap;

public class ParkingLotManager {

    private String[] spots;
    private int size;

    public ParkingLotManager(int capacity) {
        spots = new String[capacity];
        size = capacity;
    }

    private int hash(String license) {
        return Math.abs(license.hashCode()) % size;
    }

    public int parkVehicle(String license) {

        int index = hash(license);

        while (spots[index] != null) {
            index = (index + 1) % size;
        }

        spots[index] = license;

        return index;
    }

    public void exitVehicle(String license) {

        for (int i = 0; i < size; i++) {
            if (license.equals(spots[i])) {
                spots[i] = null;
                break;
            }
        }
    }
}