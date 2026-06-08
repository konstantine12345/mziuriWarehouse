package Services;

import DTO.ProductDto;
import Entity.Product;
import Repository.ProductRepository;
import Repository.ShopRepository;
import Repository.WarehouseRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository productRepo;
    private final ShopRepository shopRepo;
    private final WarehouseRepository warehouseRepo;

    public ProductService(ProductRepository productRepo,
                          ShopRepository shopRepo,
                          WarehouseRepository warehouseRepo) {
        this.productRepo = productRepo;
        this.shopRepo = shopRepo;
        this.warehouseRepo = warehouseRepo;
    }

    public Product create(ProductDto dto) {
        Product product = new Product();

        product.setName(dto.name);
        product.setPrice(dto.price);
        product.setQuantity(dto.quantity);

        product.setShop(
                shopRepo.findById(dto.shopId)
                        .orElseThrow(() -> new RuntimeException("Not Found"))
        );

        product.setWarehouse(
                warehouseRepo.findById(dto.warehouseId)
                        .orElseThrow(() -> new RuntimeException("Not Found"))
        );

        return productRepo.save(product);
    }
}
