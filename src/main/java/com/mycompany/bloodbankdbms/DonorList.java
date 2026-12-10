package com.mycompany.bloodbankdbms;

import java.util.ArrayList;

public class DonorList {

    public static ArrayList<Donor> donors = new ArrayList<>();

    public static ArrayList<Donor> getDonors() {
        return donors;
    }

    public static void addDonor(Donor d) {
        donors.add(d);
    }
}