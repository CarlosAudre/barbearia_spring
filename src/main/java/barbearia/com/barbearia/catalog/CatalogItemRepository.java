package barbearia.com.barbearia.catalog;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CatalogItemRepository extends JpaRepository<CatalogItem, Long> {
    boolean existsByName(String name);
    List<CatalogItem> findAllByActiveTrue();
}
