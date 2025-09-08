package com.tyss.in.Laptop.DAO;

import com.tyss.in.Laptop.Entity.Laptop;

import java.util.List;

public interface LaptopDAO {


    public void save(Laptop theLaptop);

    public Laptop findById(int theID);

    public Laptop findbyimei(long imei);

    public List<Laptop> fetchALl();

    public void update(int theID);

    public void remove(int theId);

}
