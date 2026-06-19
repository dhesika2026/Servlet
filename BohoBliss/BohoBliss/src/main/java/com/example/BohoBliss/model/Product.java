package com.example.BohoBliss.model;

import jakarta.persistence.*;

@Entity
@Table(name="Products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String name;
    private String des;
    private int qlt;
    private double price;

    public Product(Long id, String name, String des, int qlt, double price){
        this.id=id;
        this.name=name;
        this.des=des;
        this.qlt=qlt;
        this.price=price;
    }

    public Product() {

    }

    public Long getId(){

        return id;
    }
    public void setId(Long id){
        this.id=id;
    }
    public String getName(){

        return name;
    }
    public void setName(String name){

        this.name=name;
    }
    public String getDes(){

        return des;
    }
    public int getqlt() {

        return qlt;
    }
    public void setQlt(int qlt){
        this.qlt=qlt;

    }
    public double getPrice()
    {
        return price;
    }
    public void setPrice(double price){

        this.price=price;
    }

}


