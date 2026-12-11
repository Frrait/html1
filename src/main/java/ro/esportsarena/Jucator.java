
package ro.esportsarena;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

@Entity
@Table(name = "jucator")
public class Jucator extends Persoana {

    @NotBlank(message = "Nickname-ul este obligatoriu!")
    @Column(nullable = false, unique = true)
    private String nickname;

    @NotNull(message = "Data inregistrarii este obligatorie!")
    @PastOrPresent(message = "Data inregistrarii nu poate fi in viitor!")
    @Column(nullable = false)
    private LocalDate dataInregistrarii;

    @ManyToOne
    @JoinColumn(name = "echipa_id")
    private Echipa echipa;

    public Jucator() {
    }

    public Jucator(String nume, String email, String telefon,
                   String nickname, LocalDate dataInregistrarii,
                   Echipa echipa) {

        super(nume, email, telefon);
        this.nickname = nickname;
        this.dataInregistrarii = dataInregistrarii;
        this.echipa = echipa;
    }

    public String getNickname() {

        return nickname;
    }

    public void setNickname(String nickname) {

        this.nickname = nickname;
    }

    public LocalDate getDataInregistrarii() {

        return dataInregistrarii;
    }

    public void setDataInregistrarii(LocalDate dataInregistrarii) {

        this.dataInregistrarii = dataInregistrarii;
    }

    public Echipa getEchipa() {

        return echipa;
    }

    public void setEchipa(Echipa echipa) {

        this.echipa = echipa;
    }

    @Override
    public String descriere() {
        return getNume() + " (" + nickname + ")";
    }
}
