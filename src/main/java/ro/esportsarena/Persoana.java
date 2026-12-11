
package ro.esportsarena;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "persoana")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Persoana {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Numele este obligatoriu!")
    @Column(nullable = false)
    private String nume;

    @NotBlank(message = "Emailul este obligatoriu!")
    @Email(message = "Emailul nu este valid!")
    @Column(nullable = false)
    private String email;

    private String telefon;

    protected Persoana() {
    }

    public Persoana(String nume, String email, String telefon) {
        this.nume = nume;
        this.email = email;
        this.telefon = telefon;
    }

    public Integer getId() {
        return id;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public abstract String descriere();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Persoana)) {
            return false;
        }

        Persoana alta = (Persoana) obj;

        return getId() != null && getId().equals(alta.getId());
    }

    @Override
    public int hashCode() {
        return Persoana.class.hashCode();
    }
}
