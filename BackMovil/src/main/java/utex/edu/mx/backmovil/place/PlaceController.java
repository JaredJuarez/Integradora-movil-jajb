package utex.edu.mx.backmovil.place;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/places")
@CrossOrigin(origins = "*")
public class PlaceController {

    private final PlaceService service;

    public PlaceController(PlaceService service) {
        this.service = service;
    }

    // ----------------------------
    // GET: lista todos los lugares
    // ----------------------------
    @GetMapping
    public List<Place> getAll() {
        return service.getAllPlaces();
    }

    // ----------------------------
    // GET: obtener por ID
    // ----------------------------
    @GetMapping("/{id}")
    public Place getById(@PathVariable Long id) {
        return service.getPlaceById(id);
    }

    // ----------------------------
    // POST: crear nuevo lugar
    // ----------------------------
    @PostMapping
    public Place create(@RequestBody Place place) {
        return service.createPlace(place);
    }

    // ----------------------------
    // DELETE: eliminar por ID
    // ----------------------------
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deletePlace(id);
    }
}
