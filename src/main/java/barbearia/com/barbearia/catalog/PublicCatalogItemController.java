package barbearia.com.barbearia.catalog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/services")
@RestController
public class PublicCatalogItemController {
    @Autowired
    CatalogItemService catalogService;

    @GetMapping
    public ResponseEntity<List<GetCatalogItemDTO>> getCatalogItemsList(){
        System.out.println("ENTROU NO PUBLIC");
        return  ResponseEntity.ok(catalogService.catalogItemsList());
    }
}
