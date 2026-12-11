
package ro.esportsarena;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDateTime;

@Entity
@Table(name = "rezervare")
public class Rezervare {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Jucatorul este obligatoriu!")
    @ManyToOne(optional = false)
    @JoinColumn(name = "jucator_id", nullable = false)
    private Jucator jucator;

    @NotNull(message = "Calculatorul este obligatoriu!")
    @ManyToOne(optional = false)
    @JoinColumn(name = "calculator_id", nullable = false)
    private Calculator calculator;

    @NotNull(message = "Data de inceput este obligatorie!")
    @Column(nullable = false)
    private LocalDateTime inceput;

    @NotNull(message = "Data de sfarsit este obligatorie!")
    @Column(nullable = false)
    private LocalDateTime sfarsit;

    @NotNull(message = "Costul este obligatoriu!")
    @Positive(message = "Costul trebuie sa fie pozitiv!")
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal cost;

    public Rezervare() {
    }

    public Rezervare(Jucator jucator, Calculator calculator,
                     LocalDateTime inceput, LocalDateTime sfarsit,
                     BigDecimal cost) {
        this.jucator = jucator;
        this.calculator = calculator;
        this.inceput = inceput;
        this.sfarsit = sfarsit;
        this.cost = cost;
    }

    public Integer getId() {
        return id;
    }

    public Jucator getJucator() {
        return jucator;
    }

    public void setJucator(Jucator jucator) {
        this.jucator = jucator;
    }

    public Calculator getCalculator() {
        return calculator;
    }

    public void setCalculator(Calculator calculator) {
        this.calculator = calculator;
    }

    public LocalDateTime getInceput() {
        return inceput;
    }

    public void setInceput(LocalDateTime inceput) {
        this.inceput = inceput;
    }

    public LocalDateTime getSfarsit() {
        return sfarsit;
    }

    public void setSfarsit(LocalDateTime sfarsit) {
        this.sfarsit = sfarsit;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }

    @AssertTrue(message = "Sfarsitul trebuie sa fie dupa inceput!")
    public boolean isPerioadaValida() {
        return inceput != null && sfarsit != null
                && sfarsit.isAfter(inceput);
    }

    public BigDecimal calculeazaCost() {
        if (calculator == null || calculator.getTarifOrar() == null
                || !isPerioadaValida()) {
            return null;
        }

        long secunde = Duration.between(inceput, sfarsit).getSeconds();

        return calculator.getTarifOrar()
                .multiply(BigDecimal.valueOf(secunde))
                .divide(BigDecimal.valueOf(3600), 2, RoundingMode.HALF_UP);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Rezervare)) {
            return false;
        }

        Rezervare alta = (Rezervare) obj;

        return getId() != null && getId().equals(alta.getId());
    }

    @Override
    public int hashCode() {
        return Rezervare.class.hashCode();
    }
}
