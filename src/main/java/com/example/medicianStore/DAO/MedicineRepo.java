package com.example.medicianStore.DAO;

import com.example.medicianStore.Entities.Medicine;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.Year;
import java.util.List;

@Repository
public interface MedicineRepo extends CrudRepository <Medicine,Integer>{

    @Query(value = "select m from Medicine m")
    List<Medicine> getAllMedicine();

    @Query(value = "select  m from Medicine  m where m.ExpDate<=CURRENT_DATE ")
    List<Medicine> getAllExpiredMedicine();

    @Query(value = "select * from medicines where date_part('year',mfg_date) between :start and :end",nativeQuery = true)
    List<Medicine> getAllMedicinesBetweenYears(@Param("start") Year start, @Param("end") Year end);

    @Modifying
    @Transactional
    @Query("DELETE FROM Medicine m WHERE m.id = :id AND m.ExpDate <= CURRENT_DATE")
    int deleteExpiredMedicineById(@Param("id") int id);

    List<Medicine> findByCompany(String company);
}
