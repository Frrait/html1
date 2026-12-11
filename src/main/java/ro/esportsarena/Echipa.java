
package ro.esportsarena;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

@Entity
@Table(name = "echipa")
public class Echipa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Denumirea echipei este obligatorie!")
    @Column(nullable = false, unique = true)
    private String denumire;

    @NotNull(message = "Data infiintarii este obligatorie!")
    @PastOrPresent(message = "Data infiintarii nu poate fi in viitor!")
    @Column(nullable = false)
    private LocalDate dataInfiintarii;

    public Echipa() {
    }

    public Echipa(String denumire, LocalDate dataInfiintarii) {
        this.denumire = denumire;
        this.dataInfiintarii = dataInfiintarii;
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

    public LocalDate getDataInfiintarii() {
        return dataInfiintarii;
    }

    public void setDataInfiintarii(LocalDate dataInfiintarii) {
        this.dataInfiintarii = dataInfiintarii;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Echipa)) {
            return false;
        }

        Echipa alta = (Echipa) obj;

        return getId() != null && getId().equals(alta.getId());
    }

    @Override
    public int hashCode() {
        return Echipa.class.hashCode();
    }
}
