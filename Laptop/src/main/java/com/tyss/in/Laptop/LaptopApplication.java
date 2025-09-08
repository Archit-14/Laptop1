package com.tyss.in.Laptop;

import com.tyss.in.Laptop.DAO.daoimpl.LaptopDAOimpl;
import com.tyss.in.Laptop.Entity.Laptop;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.Scanner;
@SpringBootApplication
public class LaptopApplication {

    @Bean
    public CommandLineRunner commandLineRunner(LaptopDAOimpl theLaptop) {

        return runner -> {
            Scanner scc = new Scanner(System.in);

            System.out.println("Choose an option:");
            System.out.println("1. Save Laptop");
            System.out.println("2. Find Laptop by ID");
            System.out.println("3. Find Laptop by IMEI");
            System.out.println("4. Update Laptop Processor");
            System.out.println("5. Remove Laptop by ID");
            System.out.println("6. Fetch all the laptop's");
            int choice = scc.nextInt();
            scc.nextLine();


            switch (choice) {
                case 1:
                    System.out.println("Enter the laptop Company Name : ");
                    String name = scc.nextLine();
                    System.out.println("Enter the Model Name of the Laptop : ");
                    String modelName = scc.nextLine();
                    System.out.println("Enter the IMEI Number : ");
                    long imei = scc.nextLong();
                    System.out.println("Enter the Laptop Price : ");
                    int price = scc.nextInt();
                    scc.nextLine();
                    System.out.println("Enter the Laptop Processor : ");
                    String processor = scc.nextLine();

                    theLaptop.save(new Laptop(processor, price, imei, modelName, name));
                    System.out.println("Laptop Saved successfully ");
                    break;

                case 2:
                    System.out.println("Enter the Laptop ID to fetch data: ");
                    Laptop id = theLaptop.findById(scc.nextInt());
                    if (id != null) {
                        System.out.println(id);
                    } else {
                        System.out.println("No Laptop present with this ID");
                    }
                    break;

                case 3:
                    System.out.println("Enter the Laptop IMEI number: ");
                    Laptop number = theLaptop.findbyimei(scc.nextLong());
                    if (number != null) {
                        System.out.println(number);
                    } else {
                        System.out.println("No Laptop present with this IMEI");
                    }
                    break;

                case 4:
                    System.out.println("Enter the Laptop ID to update processor : ");
                    theLaptop.update(scc.nextInt());
                    break;

                case 5:
                    System.out.println("Enter the Laptop ID to remove record : ");
                    theLaptop.remove(scc.nextInt());
                    System.out.println("Laptop removed successfully");
                    break;

                case 6:
                    List<Laptop> employees = theLaptop.fetchALl();
                    for (Laptop e : employees){
                         System.out.println(e);
                        }


                default:
                    System.out.println("Invalid Option : Please choose appropriate option which are mention above. ");
            }

        };
    }

    public static void main(String[] args) {
        SpringApplication.run(LaptopApplication.class, args);
    }
}
