package com.example.laborator4;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(tableName = "Imprimanta")
public class Imprimanta implements Serializable {
    @PrimaryKey(autoGenerate = true)
    private int id;


    String marca;
    String model;
    boolean estePornita;
    boolean areWIFI;
    float notaTiparire;

    public Imprimanta(String marca, String model, boolean estePornita, boolean areWIFI, float notaTiparire) {
        this.marca = marca;
        this.model = model;
        this.estePornita = estePornita;
        this.areWIFI = areWIFI;
        this.notaTiparire = notaTiparire;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public boolean isEstePornita() {
        return estePornita;
    }

    public void setEstePornita(boolean estePornita) {
        this.estePornita = estePornita;
    }

    public boolean isAreWIFI() {
        return areWIFI;
    }

    public void setAreWIFI(boolean areWIFI) {
        this.areWIFI = areWIFI;
    }

    public float getNotaTiparire() {
        return notaTiparire;
    }

    public void setNotaTiparire(float notaTiparire) {
        this.notaTiparire = notaTiparire;
    }

    @Override
    public String toString() {
        return "Imprimanta{" +
                "id=" + id +
                ", marca='" + marca + '\'' +
                ", model='" + model + '\'' +
                ", estePornita=" + estePornita +
                ", areWIFI=" + areWIFI +
                ", notaTiparire=" + notaTiparire +
                '}';
    }
}
