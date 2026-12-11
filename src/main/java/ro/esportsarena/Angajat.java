
package ro.esportsarena;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "angajat")
public class Angajat extends Persoana {

    @NotBlank(message = "Functia este obligatorie!")
    @Column(nullable = false)
    private String functie;

    @NotNull(message = "Salariul este obligatoriu!")
    @Positive(message = "Salariul trebuie sa fie pozitiv!")
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal salariu;

    @NotNull(message = "Data angajarii este obligatorie!")
    @PastOrPresent(message = "Data angajarii nu poate fi in viitor!")
    @Column(nullable = false)
    private LocalDate dataAngajarii;

    @NotNull(message = "Arena este obligatorie!")
    @ManyToOne(optional = false)
    @JoinColumn(name = "arena_id", nullable = false)
    private ArenaEsports arena;

    public Angajat() {
    }

    public Angajat(String nume, String email, String telefon,
                   String functie, BigDecimal salariu,
                   LocalDate dataAngajarii, ArenaEsports arena) {

        super(nume, email, telefon);
        this.functie = functie;
        this.salariu = salariu;
        this.dataAngajarii = dataAngajarii;
        this.arena = arena;
    }

    public String getFunctie() {

        return functie;
    }

    public void setFunctie(String functie) {

        this.functie = functie;
    }

    public BigDecimal getSalariu() {

        return salariu;
    }

    public void setSalariu(BigDecimal salariu) {

        this.salariu = salariu;
    }

    public LocalDate getDataAngajarii() {

        return dataAngajarii;
    }

    public void setDataAngajarii(LocalDate dataAngajarii) {

        this.dataAngajarii = dataAngajarii;
    }

    public ArenaEsports getArena() {

        return arena;
    }

    public void setArena(ArenaEsports arena) {

        this.arena = arena;
    }

    @Override
    public String descriere() {
        return getNume() + " - " + functie;
    }
}
