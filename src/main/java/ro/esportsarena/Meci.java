
package ro.esportsarena;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "meci")
public class Meci {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Turneul este obligatoriu!")
    @ManyToOne(optional = false)
    @JoinColumn(name = "turneu_id", nullable = false)
    private Turneu turneu;

    @NotNull(message = "Echipa gazda este obligatorie!")
    @ManyToOne(optional = false)
    @JoinColumn(name = "echipa_gazda_id", nullable = false)
    private Echipa echipaGazda;

    @NotNull(message = "Echipa oaspete este obligatorie!")
    @ManyToOne(optional = false)
    @JoinColumn(name = "echipa_oaspete_id", nullable = false)
    private Echipa echipaOaspete;

    @NotNull(message = "Data meciului este obligatorie!")
    @Column(nullable = false)
    private LocalDateTime dataMeci;

    @PositiveOrZero(message = "Scorul gazdei nu poate fi negativ!")
    private Integer scorGazda;

    @PositiveOrZero(message = "Scorul oaspetelui nu poate fi negativ!")
    private Integer scorOaspete;

    public Meci() {
    }

    public Meci(Turneu turneu, Echipa echipaGazda,
                Echipa echipaOaspete, LocalDateTime dataMeci,
                Integer scorGazda, Integer scorOaspete) {
        this.turneu = turneu;
        this.echipaGazda = echipaGazda;
        this.echipaOaspete = echipaOaspete;
        this.dataMeci = dataMeci;
        this.scorGazda = scorGazda;
        this.scorOaspete = scorOaspete;
    }

    public Integer getId() {
        return id;
    }

    public Turneu getTurneu() {
        return turneu;
    }

    public void setTurneu(Turneu turneu) {
        this.turneu = turneu;
    }

    public Echipa getEchipaGazda() {
        return echipaGazda;
    }

    public void setEchipaGazda(Echipa echipaGazda) {
        this.echipaGazda = echipaGazda;
    }

    public Echipa getEchipaOaspete() {
        return echipaOaspete;
    }

    public void setEchipaOaspete(Echipa echipaOaspete) {
        this.echipaOaspete = echipaOaspete;
    }

    public LocalDateTime getDataMeci() {
        return dataMeci;
    }

    public void setDataMeci(LocalDateTime dataMeci) {
        this.dataMeci = dataMeci;
    }

    public Integer getScorGazda() {
        return scorGazda;
    }

    public void setScorGazda(Integer scorGazda) {
        this.scorGazda = scorGazda;
    }

    public Integer getScorOaspete() {
        return scorOaspete;
    }

    public void setScorOaspete(Integer scorOaspete) {
        this.scorOaspete = scorOaspete;
    }

    @AssertTrue(message = "Echipele trebuie sa fie diferite!")
    public boolean isEchipeDiferite() {
        return echipaGazda != null && echipaOaspete != null
                && !echipaGazda.equals(echipaOaspete);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Meci)) {
            return false;
        }

        Meci altul = (Meci) obj;

        return getId() != null && getId().equals(altul.getId());
    }

    @Override
    public int hashCode() {
        return Meci.class.hashCode();
    }
}
