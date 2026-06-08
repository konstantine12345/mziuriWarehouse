package Controller;

import DTO.WarehouseDto;
import Entity.Warehouse;
import Repository.WarehouseRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/warehouses")
public class WarehouseController {
    private final WarehouseRepository repo;

    public WarehouseController(WarehouseRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<Warehouse> create(@RequestBody WarehouseDto dto) {
        Warehouse w = new Warehouse();
        w.setName(dto.name);
        return ResponseEntity.ok(repo.save(w));
    }
}
