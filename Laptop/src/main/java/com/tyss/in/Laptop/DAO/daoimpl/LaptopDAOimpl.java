package com.tyss.in.Laptop.DAO.daoimpl;

import com.tyss.in.Laptop.DAO.LaptopDAO;
import com.tyss.in.Laptop.Entity.Laptop;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Scanner;

@Repository
public class LaptopDAOimpl implements LaptopDAO {
    private final EntityManager theManager;

    @Autowired
    public LaptopDAOimpl(EntityManager theManager) {
        this.theManager = theManager;
    }

    @Override
    @Transactional
    public void save(Laptop theLaptop) {
        theManager.persist(theLaptop);
    }

    @Override
    public Laptop findById(int theID) {
        return theManager.find(Laptop.class,theID);
    }

    @Override
    public List<Laptop> fetchALl() {
        Query query = theManager.createQuery("select e from Laptop e");
        return query.getResultList();
    }



    @Override
    public Laptop findbyimei(long imei) {
        try{
            Query query = theManager.createQuery("select e from Laptop e where e.imei=:imei");
            query.setParameter("imei",imei);
            return (Laptop) query.getSingleResult();
        }
        catch (NoResultException noe){
            return null;
        }
    }

    @Override
    @Transactional
    public void update(int theID) {
        Scanner scc = new Scanner(System.in);
        Laptop found = theManager.find(Laptop.class,theID);
        Laptop found2 = theManager.find(Laptop.class,theID);
        Laptop found3 = theManager.find(Laptop.class,theID);
        Laptop found4 = theManager.find(Laptop.class,theID);
        Laptop found5 = theManager.find(Laptop.class,theID);
        Laptop found6 = theManager.find(Laptop.class,theID);
        if(found == null){
            System.out.println("No such Laptop id exists to update ");
        }
        else{
            System.out.println("Enter the Laptop new Processor : ");
            found.setProcessor(scc.nextLine());
            System.out.println("Enter the new Model of laptop : ");
            found2.setModelName(scc.nextLine());
            System.out.println("Enter the new Company of laptop : ");
            found3.setName(scc.nextLine());
            System.out.println("Enter the new Laptop Price : ");
            found4.setPrice(scc.nextInt());
            System.out.println("Enter the IMEI Number of the Laptop : ");
            found5.setImei(scc.nextLong());
            System.out.println("Enter the Processor name of the laptop : ");
            found6.setProcessor(scc.nextLine());

            System.out.println("Data Updated Successfully :: ");

        }
    }

    @Override
    @Transactional
    public void remove(int theId) {
        Laptop foundLap = theManager.find(Laptop.class,theId);
        if (foundLap==null){
            System.out.println("No Such Laptop is present with this Laptop Id ");
        }else{
            theManager.remove(foundLap);
            System.out.println("Laptop has been removed from the database ");
        }

    }
}
