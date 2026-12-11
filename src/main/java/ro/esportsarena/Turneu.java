
package ro.esportsarena;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "turneu")
public class Turneu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Denumirea turneului este obligatorie!")
    @Column(nullable = false)
    private String denumire;

    @NotNull(message = "Data de start este obligatorie!")
    @Column(nullable = false)
    private LocalDate dataStart;

    @NotNull(message = "Data de sfarsit este obligatorie!")
    @Column(nullable = false)
    private LocalDate dataSfarsit;

    @NotNull(message = "Premiul este obligatoriu!")
    @PositiveOrZero(message = "Premiul nu poate fi negativ!")
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal premiu;

    @NotNull(message = "Arena este obligatorie!")
    @ManyToOne(optional = false)
    @JoinColumn(name = "arena_id", nullable = false)
    private ArenaEsports arena;

    public Turneu() {
    }

    public Turneu(String denumire, LocalDate dataStart,
                  LocalDate dataSfarsit, BigDecimal premiu,
                  ArenaEsports arena) {
        this.denumire = denumire;
        this.dataStart = dataStart;
        this.dataSfarsit = dataSfarsit;
        this.premiu = premiu;
        this.arena = arena;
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

    public LocalDate getDataStart() {
        return dataStart;
    }

    public void setDataStart(LocalDate dataStart) {
        this.dataStart = dataStart;
    }

    public LocalDate getDataSfarsit() {
        return dataSfarsit;
    }

    public void setDataSfarsit(LocalDate dataSfarsit) {
        this.dataSfarsit = dataSfarsit;
    }

    public BigDecimal getPremiu() {
        return premiu;
    }

    public void setPremiu(BigDecimal premiu) {
        this.premiu = premiu;
    }

    public ArenaEsports getArena() {
        return arena;
    }

    public void setArena(ArenaEsports arena) {
        this.arena = arena;
    }

    @AssertTrue(message = "Data de sfarsit nu poate fi inaintea datei de start!")
    public boolean isPerioadaValida() {
        return dataStart != null && dataSfarsit != null
                && !dataSfarsit.isBefore(dataStart);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Turneu)) {
            return false;
        }

        Turneu altul = (Turneu) obj;

        return getId() != null && getId().equals(altul.getId());
    }

    @Override
    public int hashCode() {
        return Turneu.class.hashCode();
    }
}
