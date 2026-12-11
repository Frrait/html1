
package ro.esportsarena.view;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import ro.esportsarena.Echipa;
import ro.esportsarena.Jucator;
import ro.esportsarena.service.JpaService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Route(value = "jucatori", layout = MainLayout.class)
@PageTitle("ArenaEsports - Jucatori")
public class JucatorView extends VerticalLayout {

    private final JpaService service;

    private List<Jucator> jucatori = new ArrayList<>();
    private Jucator jucatorCurent;
    private int index = -1;

    private final Grid<Jucator> grid =
            new Grid<>(Jucator.class, false);

    // Campurile formularului
    private final TextField nume =
            new TextField("Nume");

    private final EmailField email =
            new EmailField("Email");

    private final TextField telefon =
            new TextField("Telefon");

    private final TextField nickname =
            new TextField("Nickname");

    private final DatePicker dataInregistrarii =
            new DatePicker("Data inregistrarii");

    private final ComboBox<Echipa> echipa =
            new ComboBox<>("Echipa");

    private final Span pozitie = new Span();

    public JucatorView(JpaService service) {

        this.service = service;

        setSizeFull();
        setPadding(true);
        setSpacing(true);

        add(new H2("Gestiunea jucatorilor"));

        addClassName("management-view");

        configureazaFormular();
        configureazaGrid();

        add(
                creeazaFormular(),
                creeazaNavigare(),
                creeazaButoaneCRUD(),
                grid
        );

        incarcaDate();
    }

    private void configureazaFormular() {

        nume.setRequiredIndicatorVisible(true);
        email.setRequiredIndicatorVisible(true);
        nickname.setRequiredIndicatorVisible(true);
        dataInregistrarii.setRequiredIndicatorVisible(true);

        echipa.setItems(service.findAll(Echipa.class));
        echipa.setItemLabelGenerator(Echipa::getDenumire);
        echipa.setClearButtonVisible(true);
    }

    private FormLayout creeazaFormular() {

        FormLayout formular = new FormLayout();

        formular.add(
                nume,
                email,
                telefon,
                nickname,
                dataInregistrarii,
                echipa
        );

        formular.setResponsiveSteps(
                new FormLayout.ResponsiveStep("0", 1),
                new FormLayout.ResponsiveStep("500px", 2),
                new FormLayout.ResponsiveStep("900px", 3)
        );

        return formular;
    }

    private void configureazaGrid() {

        grid.addColumn(Jucator::getId)
                .setHeader("ID")
                .setAutoWidth(true);

        grid.addColumn(Jucator::getNume)
                .setHeader("Nume")
                .setAutoWidth(true);

        grid.addColumn(Jucator::getNickname)
                .setHeader("Nickname")
                .setAutoWidth(true);

        grid.addColumn(Jucator::getEmail)
                .setHeader("Email")
                .setAutoWidth(true);

        grid.addColumn(Jucator::getTelefon)
                .setHeader("Telefon");

        grid.addColumn(Jucator::getDataInregistrarii)
                .setHeader("Data inregistrarii");

        grid.addColumn(j ->
                j.getEchipa() == null
                        ? "-"
                        : j.getEchipa().getDenumire()
        ).setHeader("Echipa");

        grid.setWidthFull();
        grid.setHeight("350px");

        grid.asSingleSelect().addValueChangeListener(event -> {

            Jucator selectat = event.getValue();

            if (selectat != null) {
                afiseazaJucator(
                        jucatori.indexOf(selectat)
                );
            }
        });
    }

    private HorizontalLayout creeazaNavigare() {

        Button primul = new Button("|<",
                event -> afiseazaJucator(0));

        Button anterior = new Button("<",
                event -> afiseazaJucator(index - 1));

        Button urmator = new Button(">",
                event -> afiseazaJucator(index + 1));

        Button ultimul = new Button(">|",
                event -> afiseazaJucator(jucatori.size() - 1));

        HorizontalLayout navigare = new HorizontalLayout(
                primul,
                anterior,
                pozitie,
                urmator,
                ultimul
        );

        navigare.setAlignItems(Alignment.CENTER);

        return navigare;
    }

    private HorizontalLayout creeazaButoaneCRUD() {

        Button adauga = new Button(
                "Adauga",
                event -> jucatorNou()
        );

        Button salveaza = new Button(
                "Salveaza",
                event -> salveazaJucator()
        );

        Button sterge = new Button(
                "Sterge",
                event -> confirmaStergere()
        );

        adauga.addThemeVariants(
                ButtonVariant.LUMO_PRIMARY
        );

        salveaza.addThemeVariants(
                ButtonVariant.LUMO_SUCCESS
        );

        sterge.addThemeVariants(
                ButtonVariant.LUMO_ERROR
        );

        return new HorizontalLayout(
                adauga,
                salveaza,
                sterge
        );
    }

    private void incarcaDate() {

        jucatori = service.findAll(Jucator.class);

        grid.setItems(jucatori);

        if (jucatori.isEmpty()) {
            jucatorNou();
        } else {
            afiseazaJucator(0);
        }
    }

    private void afiseazaJucator(int pozitieNoua) {

        if (pozitieNoua < 0 ||
                pozitieNoua >= jucatori.size()) {
            return;
        }

        index = pozitieNoua;
        jucatorCurent = jucatori.get(index);

        nume.setValue(jucatorCurent.getNume());
        email.setValue(jucatorCurent.getEmail());

        telefon.setValue(
                jucatorCurent.getTelefon() == null
                        ? ""
                        : jucatorCurent.getTelefon()
        );

        nickname.setValue(jucatorCurent.getNickname());

        dataInregistrarii.setValue(
                jucatorCurent.getDataInregistrarii()
        );

        if (jucatorCurent.getEchipa() == null) {

            echipa.clear();

        } else {

            Integer echipaId =
                    jucatorCurent.getEchipa().getId();

            echipa.setValue(
                    echipa.getListDataView()
                            .getItems()
                            .filter(e -> e.getId().equals(echipaId))
                            .findFirst()
                            .orElse(null)
            );
        }

        pozitie.setText(
                (index + 1) + " / " + jucatori.size()
        );
    }

    private void jucatorNou() {

        jucatorCurent = new Jucator();
        index = -1;

        grid.deselectAll();

        nume.clear();
        email.clear();
        telefon.clear();
        nickname.clear();
        echipa.clear();

        dataInregistrarii.setValue(LocalDate.now());

        pozitie.setText("Jucator nou");
    }

    private void salveazaJucator() {

        if (nume.isEmpty()
                || email.isEmpty()
                || email.isInvalid()
                || nickname.isEmpty()
                || dataInregistrarii.isEmpty()) {

            eroare("Completeaza corect campurile obligatorii!");
            return;
        }

        try {

            jucatorCurent.setNume(nume.getValue().trim());
            jucatorCurent.setEmail(email.getValue().trim());
            jucatorCurent.setTelefon(telefon.getValue().trim());
            jucatorCurent.setNickname(nickname.getValue().trim());

            jucatorCurent.setDataInregistrarii(
                    dataInregistrarii.getValue()
            );

            jucatorCurent.setEchipa(echipa.getValue());

            Jucator salvat = service.save(jucatorCurent);

            incarcaDate();

            for (int i = 0; i < jucatori.size(); i++) {

                if (jucatori.get(i).getId()
                        .equals(salvat.getId())) {

                    afiseazaJucator(i);
                    break;
                }
            }

            succes("Jucator salvat cu succes!");

        } catch (RuntimeException e) {

            eroare(
                    "Salvarea a esuat. Verifica datele si nickname-ul."
            );
        }
    }

    private void confirmaStergere() {

        if (jucatorCurent == null ||
                jucatorCurent.getId() == null) {

            eroare("Selecteaza un jucator existent!");
            return;
        }

        ConfirmDialog dialog = new ConfirmDialog();

        dialog.setHeader("Confirmare stergere");

        dialog.setText(
                "Doresti sa stergi jucatorul "
                        + jucatorCurent.getNume() + "?"
        );

        dialog.setCancelable(true);
        dialog.setCancelText("Anuleaza");
        dialog.setConfirmText("Sterge");
        dialog.setConfirmButtonTheme("error primary");

        dialog.addConfirmListener(event -> stergeJucator());

        dialog.open();
    }

    private void stergeJucator() {

        try {

            service.delete(
                    Jucator.class,
                    jucatorCurent.getId()
            );

            incarcaDate();

            succes("Jucator sters cu succes!");

        } catch (RuntimeException e) {

            eroare(
                    "Jucatorul nu poate fi sters. "
                            + "Verifica daca are rezervari asociate."
            );
        }
    }

    private void succes(String mesaj) {

        Notification notification =
                Notification.show(mesaj);

        notification.addThemeVariants(
                NotificationVariant.LUMO_SUCCESS
        );
    }

    private void eroare(String mesaj) {

        Notification notification =
                Notification.show(mesaj);

        notification.addThemeVariants(
                NotificationVariant.LUMO_ERROR
        );
    }
}
