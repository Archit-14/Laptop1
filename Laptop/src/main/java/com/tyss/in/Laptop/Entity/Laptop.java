package com.tyss.in.Laptop.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "laptop_table")
public class Laptop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "laptop_id")
    private int id;

    @Column(name = "com_name")
    private String name;

    @Column(name = "model_name")
    private String modelName;

    @Column(name = "imei")
    private long imei;

    @Column(name = "price")
    private int price;

    @Column(name = "processor")
    private String processor;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public long getImei() {
        return imei;
    }

    public void setImei(long imei) {
        this.imei = imei;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getProcessor() {
        return processor;
    }

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    public Laptop(String processor, int price, long imei, String modelName, String name) {
        this.processor = processor;
        this.price = price;
        this.imei = imei;
        this.modelName = modelName;
        this.name = name;
    }

    public Laptop(){

    }


    @Override
    public String toString() {
        return "LaptopApplication{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", modelName='" + modelName + '\'' +
                ", imei=" + imei +
                ", price=" + price +
                ", processor='" + processor + '\'' +
                '}';
    }
}
