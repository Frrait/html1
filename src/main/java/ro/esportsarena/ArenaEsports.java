
package ro.esportsarena;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "arena_esports")
public class ArenaEsports {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Denumirea arenei este obligatorie!")
    @Column(nullable = false)
    private String denumire;

    @NotBlank(message = "Adresa arenei este obligatorie!")
    @Column(nullable = false)
    private String adresa;

    public ArenaEsports() {
    }

    public ArenaEsports(String denumire, String adresa) {
        this.denumire = denumire;
        this.adresa = adresa;
    }

    public Integer getId() {
        return id;
    }

    public String getDenumire() {
        return denumire;
    }

    public void setDenumire(String denumire) {
        this.denumire = denumire;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof ArenaEsports)) {
            return false;
        }

        ArenaEsports alta = (ArenaEsports) obj;

        return getId() != null && getId().equals(alta.getId());
    }

    @Override
    public int hashCode() {
        return ArenaEsports.class.hashCode();
    }
}
