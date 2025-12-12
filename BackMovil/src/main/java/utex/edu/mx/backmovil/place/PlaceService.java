package utex.edu.mx.backmovil.place;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PlaceService {

    private final PlaceRepository repository;

    public PlaceService(PlaceRepository repository) {
        this.repository = repository;
    }

    public List<Place> getAllPlaces() {
        return repository.findAll();
    }

    public Place getPlaceById(Long id) {
        return repository.findById(id)
                .orElse(null); // O puedes lanzar excepción si lo prefieres
    }

    public Place createPlace(Place place) {
        return repository.save(place);
    }

    public void deletePlace(Long id) {
        repository.deleteById(id);
    }
}
