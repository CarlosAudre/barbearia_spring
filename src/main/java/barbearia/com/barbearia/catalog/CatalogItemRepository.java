package barbearia.com.barbearia.catalog;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface CatalogItemRepository extends JpaRepository<CatalogItem, Long> {
    boolean existsByName(String name);
    List<CatalogItem> findAllByActiveTrue();

    @Query("""
    SELECT SUM(ci.duration) FROM CatalogItem ci
    JOIN ci.scheduledItems si
    JOIN si.appointment a
    WHERE a.date >= :startDate
    AND a.date < :endDate
""")
    Integer totalMonthlyWorkTime(  @Param("startDate") LocalDate startDate,
                               @Param("endDate") LocalDate endDate);
}


