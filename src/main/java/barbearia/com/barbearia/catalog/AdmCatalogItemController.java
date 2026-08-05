package barbearia.com.barbearia.catalog;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/adm/services")
public class AdmCatalogItemController {
    @Autowired
    CatalogItemService catalogService;

    @PostMapping
    public ResponseEntity<CatalogItemDTO> createCatalogItem(@RequestBody @Valid CatalogItemDTO dto){
        CatalogItemDTO catalogDTO = catalogService.createCatalogItem(dto);
        return ResponseEntity.ok(catalogDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GetCatalogItemDTO> updateCatalogItem(@RequestBody @Valid CatalogItemDTO dto,
                                                        @PathVariable Long id
                                                        ){
        GetCatalogItemDTO catalogDTO = catalogService.updateCatalogItem(dto, id);
        return ResponseEntity.ok(catalogDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GetCatalogItemDTO> deleteCatalogItem(@PathVariable Long id){
        GetCatalogItemDTO catalogItemDTO = catalogService.deleteCatalogItem(id);
        return ResponseEntity.ok(catalogItemDTO);
    }

    @GetMapping
    public ResponseEntity<List<GetCatalogItemDTO>> getCatalogItemsList(){
        return  ResponseEntity.ok(catalogService.catalogItemsList());
    }
}
