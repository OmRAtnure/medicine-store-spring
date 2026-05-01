package com.example.medicianStore.Services;


import com.example.medicianStore.DAO.MedicineRepo;
import com.example.medicianStore.Entities.Medicine;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Year;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Service
public class MedicineService {
    @Autowired
    MedicineRepo medicineRepo;

    //Add new medicine
    public void addMedicine() {
        Scanner sc=new Scanner(System.in);
        Medicine medicine=new Medicine();
        System.out.print("Enter Name of Medicine: ");
        medicine.setName(sc.next());
        System.out.print("Enter price of Medicine: ");
        medicine.setPrice(sc.nextInt());
        System.out.print("Enter company of Medicine: ");
        medicine.setCompany(sc.next());
        System.out.print("Enter Manufacturing date of Medicine(YYYY-MM-DD): ");
        String mfgInput = sc.next();
        System.out.print("Enter expiry date of Medicine(YYYY-MM-DD):");
        String expInput = sc.next();
        LocalDate mfgDate=LocalDate.parse(mfgInput);
        LocalDate expDate=LocalDate.parse(expInput);
        medicine.setMfgDate(mfgDate);
        medicine.setExpDate(expDate);

        try {
            medicineRepo.save(medicine);
        } catch (Exception e) {
            System.err.println("Unable to insert new medicine of a company "+e);
        }

    }

    //Add multiple medicine of same company
    public void addMultipleMedicineOfSameCompany() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Company of Medicine: ");
        String company=sc.next();
        int op;
        do {
            Medicine medicine=new Medicine();
            medicine.setCompany(company);
            System.out.print("Enter Name of Medicine: ");
            medicine.setName(sc.next());
            System.out.print("Enter price of Medicine: ");
            medicine.setPrice(sc.nextInt());
            System.out.print("Enter Manufacturing date of Medicine(YYYY-MM-DD): ");
            String mfgInput = sc.next();
            System.out.print("Enter expiry date of Medicine(YYYY-MM-DD):");
            String expInput = sc.next();
            LocalDate mfgDate=LocalDate.parse(mfgInput);
            LocalDate expDate=LocalDate.parse(expInput);
            medicine.setMfgDate(mfgDate);
            medicine.setExpDate(expDate);

            try {
                medicineRepo.save(medicine);
                System.out.println(medicine.getName()+" added Successfully.");
            } catch (Exception e) {
                System.err.println("Unable to insert new medicine of a company "+e);
            }
            System.out.print("Enter 1 to add more Medicine of "+medicine.getCompany()+" : ");
            op=sc.nextInt();
        }while (op==1);
    }

    //Update Medicine price
    public void updateMedicinePrice() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter id of medicine to be updated: ");
        int id=sc.nextInt();
        Optional<Medicine> optional=medicineRepo.findById(id);
        System.out.print("Enter new price: ");
        if(optional.isPresent()) {
            Medicine medicine=optional.get();
            medicine.setPrice(sc.nextInt());
            try{
                medicineRepo.save(medicine);
                System.out.println("Price updated successfully");
            } catch (Exception e) {
                System.err.println("Unable to update Price"+e);
            }

        }
    }


    //Fetch all medicine using JPQL
    public void getAllMedicineUsingJPQL() {
        List<Medicine> medicineList=medicineRepo.getAllMedicine();
        if(!medicineList.isEmpty()) {
            for(Medicine medicine:medicineList) {
                System.out.println("Name: "+medicine.getName() +" Price: "+medicine.getPrice() +" Company: "+medicine.getCompany());
            }
        } else {
            System.out.println("No medicina present");
        }
    }


    //Fetch all medicine of same company
    public void getAllMedicineByCompany() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter company name: ");
        String company=sc.next();
        List<Medicine> medicineList=medicineRepo.findByCompany(company);
        if(!medicineList.isEmpty()) {
            System.out.println("Medicine of Company "+company+":-");
            for(Medicine medicine:medicineList) {
                System.out.println("Name: "+medicine.getName() +" Price: "+medicine.getPrice());
            }
        } else {
            System.out.println("No medicina present of "+company);
        }
    }


    //Fetch all expired medicines
    public void getAllExpiredMedicineJPQL() {
        List<Medicine> medicineList=medicineRepo.getAllExpiredMedicine();
        if(!medicineList.isEmpty()) {
            System.out.println("Expired medicine:-");
            for(Medicine medicine:medicineList) {
                System.out.println("Name: "+medicine.getName() +" Price: "+medicine.getPrice() +" Company: "+medicine.getCompany()+" Expiery Date: "+medicine.getExpDate());
            }
        } else {
            System.out.println("No medicina is expired");
        }
    }


    //Fetch all medicine between Years (eg 2024-2026)
    public void getMedicinesBetweenYearsJPQL() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Start year:");
        String startS= sc.next();
        Year start=Year.parse(startS);
        System.out.print("Enter End year:");
        String endS= sc.next();
        Year end=Year.parse(endS);

        List<Medicine> medicineList=medicineRepo.getAllMedicinesBetweenYears(start,end);
        if(!medicineList.isEmpty()) {
            for(Medicine medicine:medicineList) {
                System.out.println("Name: "+medicine.getName() +" Price: "+medicine.getPrice() +" Company: "+medicine.getCompany()+" Manufacturing Date: "+medicine.getMfgDate());
            }
        } else {
            System.out.println("No medicina is Manufactured");
        }
    }

    //Delete a medicine by ID only if it is expired.
    public void deleteExpiredmedicineById() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter id of expired medicine to be deleted: ");
        int id=sc.nextInt();
        int count=medicineRepo.deleteExpiredMedicineById(id);
        if(count>0) {
            System.out.println("Expired medicine deleted");
        } else {
            Optional<Medicine> optional=medicineRepo.findById(id);
            if(optional.isPresent()) {
                System.out.println("Medicine is not expired");
            } else {
                System.out.println("Medicine not found");
            }

        }
    }

}
