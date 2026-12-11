
package ro.esportsarena;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

@Entity
@Table(name = "calculator")
public class Calculator extends Echipament {

    @NotBlank(message = "Procesorul este obligatoriu!")
    @Column(nullable = false)
    private String procesor;

    private String placaVideo;

    @Positive(message = "Memoria RAM trebuie sa fie pozitiva!")
    private int ramGb;

    @NotNull(message = "Tariful orar este obligatoriu!")
    @Positive(message = "Tariful orar trebuie sa fie pozitiv!")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal tarifOrar;

    @NotNull(message = "Arena este obligatorie!")
    @ManyToOne(optional = false)
    @JoinColumn(name = "arena_id", nullable = false)
    private ArenaEsports arena;

    public Calculator() {
    }

    public Calculator(String model, String procesor,
                      String placaVideo, int ramGb,
                      BigDecimal tarifOrar, ArenaEsports arena) {
        super(model);
        this.procesor = procesor;
        this.placaVideo = placaVideo;
        this.ramGb = ramGb;
        this.tarifOrar = tarifOrar;
        this.arena = arena;
    }

    public String getProcesor() {

        return procesor;
    }

    public void setProcesor(String procesor) {

        this.procesor = procesor;
    }

    public String getPlacaVideo() {

        return placaVideo;
    }

    public void setPlacaVideo(String placaVideo) {

        this.placaVideo = placaVideo;
    }

    public int getRamGb() {

        return ramGb;
    }

    public void setRamGb(int ramGb) {

        this.ramGb = ramGb;
    }

    public BigDecimal getTarifOrar() {

        return tarifOrar;
    }

    public void setTarifOrar(BigDecimal tarifOrar) {

        this.tarifOrar = tarifOrar;
    }

    public ArenaEsports getArena() {

        return arena;
    }

    public void setArena(ArenaEsports arena) {

        this.arena = arena;
    }

    @Override
    public String specificatii() {

        return procesor + ", " + placaVideo + ", " + ramGb + " GB RAM";
    }
}
