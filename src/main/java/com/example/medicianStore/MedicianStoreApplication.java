package com.example.medicianStore;

import com.example.medicianStore.Services.MedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class MedicianStoreApplication implements CommandLineRunner {

	@Autowired
	MedicineService medicineService;
	public static void main(String[] args) {
		SpringApplication.run(MedicianStoreApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Scanner sc=new Scanner(System.in);
		int op;

		do{
			System.out.println("Enter 1 to add single Medicine");
			System.out.println("Enter 2  to add multiple Medicine of same company.");
			System.out.println("Enter 3 to updtae price of a medicine");
			System.out.println("Enter 4 to fetch all medicine (JPQL)");
			System.out.println("Enter 5 to fetch medicine of same company");
			System.out.println("Enter 6 to get all expired medicine");
			System.out.println("Enter 7 to get all medicin manufacture between years");
			System.out.println("Enter 8 to deleted expired medicine by id");
			System.out.println("Enter 0 to Exit");
			System.out.print("Enter choice: ");
			op=sc.nextInt();

			System.out.println("");
			switch (op) {
				case 1:
					medicineService.addMedicine();
					break;

				case 2:
					medicineService.addMultipleMedicineOfSameCompany();
					break;

				case 3:
					medicineService.updateMedicinePrice();
					break;

				case 4:
					medicineService.getAllMedicineUsingJPQL();
					break;

				case 5:
					medicineService.getAllMedicineByCompany();
					break;

				case 6:
					medicineService.getAllExpiredMedicineJPQL();
					break;

				case 7:
					medicineService.getMedicinesBetweenYearsJPQL();
					break;

				case 8:
					medicineService.deleteExpiredmedicineById();
					break;

				case 0:
					System.out.println("Good Bye0");
			}

			System.out.println("");
		}while(op!=0);
	}
}
