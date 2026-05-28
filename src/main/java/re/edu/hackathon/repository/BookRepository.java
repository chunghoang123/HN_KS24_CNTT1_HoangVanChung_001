package re.edu.hackathon.repository;

import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface MedicationRepository
        extends JpaRepository<Medication, Long> {

    @Query("""
        select m from Medication m
        where m.isDeleted = false
        and (
            lower(m.name) like lower(concat('%', :keyword, '%'))
            or
            lower(m.manufacturer) like lower(concat('%', :keyword, '%'))
        )
    """)
    Page<Medication> search(
            @Param("keyword") String keyword,
            Pageable pageable
    );
}