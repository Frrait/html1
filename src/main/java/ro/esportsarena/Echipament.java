
package ro.esportsarena;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "echipament")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Echipament {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Modelul este obligatoriu!")
    @Column(nullable = false)
    private String model;

    private boolean disponibil = true;

    protected Echipament() {
    }

    public Echipament(String model) {
        this.model = model;
    }

    public Integer getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public boolean isDisponibil() {
        return disponibil;
    }

    public void setDisponibil(boolean disponibil) {
        this.disponibil = disponibil;
    }

    public abstract String specificatii();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Echipament)) {
            return false;
        }

        Echipament altul = (Echipament) obj;

        return getId() != null && getId().equals(altul.getId());
    }

    @Override
    public int hashCode() {
        return Echipament.class.hashCode();
    }
}
