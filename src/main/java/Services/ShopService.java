package Services;

import DTO.ShopDto;
import Entity.Shop;
import Entity.Warehouse;
import Repository.ShopRepository;
import Repository.WarehouseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShopService {
    private final ShopRepository shopRepo;
    private final WarehouseRepository warehouseRepo;

    public ShopService(ShopRepository shopRepo, WarehouseRepository warehouseRepo) {
        this.shopRepo = shopRepo;
        this.warehouseRepo = warehouseRepo;
    }

    public Shop create(ShopDto dto) {
        Shop shop = new Shop();
        shop.setName(dto.name);

        List<Warehouse> warehouses = warehouseRepo.findAllById(dto.warehouseIds);
        shop.setWarehouses(warehouses);

        return shopRepo.save(shop);
    }
}
