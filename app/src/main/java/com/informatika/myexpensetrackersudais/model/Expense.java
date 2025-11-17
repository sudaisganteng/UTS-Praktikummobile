package com.informatika.myexpensetrackersudais.model;

import java.io.Serializable;

public class Expense implements Serializable {
    private long id;
    private String name;
    private double nominal;
    private String category;
    private String date;

    // Constructor
    public Expense(long id, String name, double nominal, String category, String date) {
        this.id = id;
        this.name = name;
        this.nominal = nominal;
        this.category = category;
        this.date = date;
    }

    // --- GETTER METHODS (Ini bagian yang hilang) ---
    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getNominal() {
        return nominal;
    }

    public String getCategory() {
        return category;
    }

    public String getDate() {
        return date;
    }

    // --- SETTER METHODS ---
    public void setId(long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNominal(double nominal) {
        this.nominal = nominal;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDate(String date) {
        this.date = date;
    }
}