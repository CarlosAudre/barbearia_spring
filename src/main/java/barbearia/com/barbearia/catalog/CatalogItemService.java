package barbearia.com.barbearia.catalog;

import barbearia.com.barbearia.exceptions.CatalogItemAlreadyExistsException;
import barbearia.com.barbearia.exceptions.CatalogItemNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CatalogItemService {
    @Autowired
    CatalogItemRepository catalogItemRepository;

    public CatalogItemDTO createCatalogItem(CatalogItemDTO dto){
      if(catalogItemRepository.existsByName(dto.name())){
          throw new CatalogItemAlreadyExistsException();
      }
        CatalogItem newCatalogItem = new CatalogItem(
              dto.value(),
              dto.duration(),
              dto.name(),
              dto.description(),
              dto.active()
      );

      catalogItemRepository.save(newCatalogItem);
      return dto;
    }

    public GetCatalogItemDTO updateCatalogItem(CatalogItemDTO dto, Long id){
        CatalogItem catalogItem = catalogItemRepository.findById(id)
                .orElseThrow(CatalogItemNotFoundException::new);

        if (!catalogItem.getName().equals(dto.name())
                && catalogItemRepository.existsByName(dto.name())) {
            throw new CatalogItemAlreadyExistsException();
        }

        catalogItem.setName(dto.name());
        catalogItem.setDescription(dto.description());
        catalogItem.setValue(dto.value());
        catalogItem.setDuration(dto.duration());
        catalogItem.setActive(dto.active());

        catalogItemRepository.save(catalogItem);

        return new GetCatalogItemDTO(
                id,
                dto.value(),
                dto.duration(),
                dto.name(),
                dto.description(),
                dto.active()
        );
    }

    public GetCatalogItemDTO deleteCatalogItem(Long id){
        CatalogItem catalogItem = catalogItemRepository.findById(id)
                .orElseThrow(CatalogItemNotFoundException::new);
        catalogItemRepository.delete(catalogItem);
        return new GetCatalogItemDTO(
                catalogItem.getId(),
                catalogItem.getValue(),
                catalogItem.getDuration(),
                catalogItem.getName(),
                catalogItem.getDescription(),
                catalogItem.getActive()
        );
    }

    public List<GetCatalogItemDTO> catalogItemsList(){
        List<CatalogItem> catalogItems = catalogItemRepository.findAll();
        return catalogItems.stream().map(ct -> new GetCatalogItemDTO(
                ct.getId(),
                ct.getValue(),
                ct.getDuration(),
                ct.getName(),
                ct.getDescription(),
                ct.getActive()
        )).toList();
    }

    public List<GetCatalogItemDTO> activeCatalogItemsList(){
        List<CatalogItem> catalogItems = catalogItemRepository.findAllByActiveTrue();
        return catalogItems.stream().map(ct -> new GetCatalogItemDTO(
                ct.getId(),
                ct.getValue(),
                ct.getDuration(),
                ct.getName(),
                ct.getDescription(),
                ct.getActive()
        )).toList();
    }

}
