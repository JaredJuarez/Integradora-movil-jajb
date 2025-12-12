package utex.edu.mx.backmovil.place;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "places")
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class Place {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private double lat;
    private double lng;
}
