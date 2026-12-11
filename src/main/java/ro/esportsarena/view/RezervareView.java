
package ro.esportsarena.view;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.datetimepicker.DateTimePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import ro.esportsarena.Calculator;
import ro.esportsarena.Jucator;
import ro.esportsarena.Rezervare;
import ro.esportsarena.service.JpaService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Route(value = "rezervari", layout = MainLayout.class)
@PageTitle("ArenaEsports - Rezervari")
public class RezervareView extends VerticalLayout {

    private final JpaService service;

    private List<Rezervare> rezervari = new ArrayList<>();
    private Rezervare rezervareCurenta;
    private int index = -1;

    private boolean incarcareFormular = false;

    private final Grid<Rezervare> grid =
            new Grid<>(Rezervare.class, false);

    private final ComboBox<Jucator> jucator =
            new ComboBox<>("Jucator");

    private final ComboBox<Calculator> calculator =
            new ComboBox<>("Calculator");

    private final DateTimePicker inceput =
            new DateTimePicker("Data si ora de inceput");

    private final DateTimePicker sfarsit =
            new DateTimePicker("Data si ora de sfarsit");

    private final TextField cost =
            new TextField("Cost total (lei)");

    private final Span pozitie = new Span();

    private final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    public RezervareView(JpaService service) {

        this.service = service;

        setSizeFull();
        setPadding(true);
        setSpacing(true);

        add(new H2("Gestiunea rezervarilor"));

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

        jucator.setItems(service.findAll(Jucator.class));

        jucator.setItemLabelGenerator(j ->
                j.getNume() + " (" + j.getNickname() + ")"
        );

        calculator.setItems(
                service.findAll(Calculator.class)
        );

        calculator.setItemLabelGenerator(c ->
                c.getModel() + " - "
                        + c.getTarifOrar() + " lei/ora"
        );

        jucator.setRequiredIndicatorVisible(true);
        calculator.setRequiredIndicatorVisible(true);
        inceput.setRequiredIndicatorVisible(true);
        sfarsit.setRequiredIndicatorVisible(true);

        cost.setReadOnly(true);

        calculator.addValueChangeListener(
                event -> actualizeazaCost()
        );

        inceput.addValueChangeListener(
                event -> actualizeazaCost()
        );

        sfarsit.addValueChangeListener(
                event -> actualizeazaCost()
        );
    }

    private FormLayout creeazaFormular() {

        FormLayout formular = new FormLayout();

        formular.add(
                jucator,
                calculator,
                inceput,
                sfarsit,
                cost
        );

        formular.setResponsiveSteps(
                new FormLayout.ResponsiveStep("0", 1),
                new FormLayout.ResponsiveStep("500px", 2),
                new FormLayout.ResponsiveStep("900px", 3)
        );

        return formular;
    }

    private void configureazaGrid() {

        grid.addColumn(Rezervare::getId)
                .setHeader("ID")
                .setAutoWidth(true);

        grid.addColumn(r ->
                r.getJucator().getNume()
        ).setHeader("Jucator").setAutoWidth(true);

        grid.addColumn(r ->
                r.getCalculator().getModel()
        ).setHeader("Calculator").setAutoWidth(true);

        grid.addColumn(r ->
                r.getInceput().format(formatter)
        ).setHeader("Inceput");

        grid.addColumn(r ->
                r.getSfarsit().format(formatter)
        ).setHeader("Sfarsit");

        grid.addColumn(r ->
                r.getCost() + " lei"
        ).setHeader("Cost total");

        grid.setWidthFull();
        grid.setHeight("350px");

        grid.asSingleSelect().addValueChangeListener(event -> {

            Rezervare selectata = event.getValue();

            if (selectata != null) {

                afiseazaRezervare(
                        rezervari.indexOf(selectata)
                );
            }
        });
    }

    private HorizontalLayout creeazaNavigare() {

        Button primul = new Button("|<",
                event -> afiseazaRezervare(0));

        Button anterior = new Button("<",
                event -> afiseazaRezervare(index - 1));

        Button urmator = new Button(">",
                event -> afiseazaRezervare(index + 1));

        Button ultimul = new Button(">|",
                event -> afiseazaRezervare(rezervari.size() - 1));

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
                event -> rezervareNoua()
        );

        Button salveaza = new Button(
                "Salveaza",
                event -> salveazaRezervare()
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

        rezervari = service.findAll(Rezervare.class);

        grid.setItems(rezervari);

        if (rezervari.isEmpty()) {
            rezervareNoua();
        } else {
            afiseazaRezervare(0);
        }
    }

    private void afiseazaRezervare(int pozitieNoua) {

        if (pozitieNoua < 0 ||
                pozitieNoua >= rezervari.size()) {
            return;
        }

        index = pozitieNoua;
        rezervareCurenta = rezervari.get(index);

        incarcareFormular = true;

        try {

            Integer jucatorId =
                    rezervareCurenta.getJucator().getId();

            Integer calculatorId =
                    rezervareCurenta.getCalculator().getId();

            jucator.setValue(
                    jucator.getListDataView()
                            .getItems()
                            .filter(j -> j.getId().equals(jucatorId))
                            .findFirst()
                            .orElse(null)
            );

            calculator.setValue(
                    calculator.getListDataView()
                            .getItems()
                            .filter(c -> c.getId().equals(calculatorId))
                            .findFirst()
                            .orElse(null)
            );

            inceput.setValue(rezervareCurenta.getInceput());
            sfarsit.setValue(rezervareCurenta.getSfarsit());

            cost.setValue(
                    rezervareCurenta.getCost().toPlainString()
            );

        } finally {
            incarcareFormular = false;
        }

        pozitie.setText(
                (index + 1) + " / " + rezervari.size()
        );
    }

    private void rezervareNoua() {

        rezervareCurenta = new Rezervare();
        index = -1;

        grid.deselectAll();

        jucator.setItems(service.findAll(Jucator.class));

        calculator.setItems(
                service.findAll(Calculator.class)
        );

        jucator.clear();
        calculator.clear();

        LocalDateTime acum = LocalDateTime.now()
                .withSecond(0)
                .withNano(0);

        inceput.setValue(acum);
        sfarsit.setValue(acum.plusHours(1));

        cost.clear();

        pozitie.setText("Rezervare noua");
    }

    private BigDecimal calculeazaCost() {
        Rezervare temporara = new Rezervare();

        temporara.setCalculator(calculator.getValue());
        temporara.setInceput(inceput.getValue());
        temporara.setSfarsit(sfarsit.getValue());

        return temporara.calculeazaCost();
    }

    private void actualizeazaCost() {

        if (incarcareFormular) {
            return;
        }

        BigDecimal valoare = calculeazaCost();

        if (valoare == null) {
            cost.clear();
        } else {
            cost.setValue(valoare.toPlainString());
        }
    }

    private boolean existaSuprapunere() {

        List<Rezervare> existente =
                service.findAll(Rezervare.class);

        for (Rezervare r : existente) {

            if (Objects.equals(
                    r.getId(),
                    rezervareCurenta.getId()
            )) {
                continue;
            }

            boolean acelasiCalculator =
                    r.getCalculator().getId().equals(
                            calculator.getValue().getId()
                    );

            boolean intervalSuprapus =
                    inceput.getValue().isBefore(r.getSfarsit())
                            && sfarsit.getValue().isAfter(r.getInceput());

            if (acelasiCalculator && intervalSuprapus) {
                return true;
            }
        }

        return false;
    }

    private void salveazaRezervare() {

        if (jucator.isEmpty()
                || calculator.isEmpty()
                || inceput.isEmpty()
                || sfarsit.isEmpty()) {

            eroare("Completeaza toate campurile obligatorii!");
            return;
        }

        if (!sfarsit.getValue().isAfter(inceput.getValue())) {

            eroare("Data de sfarsit trebuie sa fie dupa inceput!");
            return;
        }

        try {

            if (existaSuprapunere()) {

                eroare("Calculatorul este deja rezervat in acest interval!");
                return;
            }

            rezervareCurenta.setJucator(jucator.getValue());

            rezervareCurenta.setCalculator(
                    calculator.getValue()
            );

            rezervareCurenta.setInceput(inceput.getValue());
            rezervareCurenta.setSfarsit(sfarsit.getValue());

            rezervareCurenta.setCost(rezervareCurenta.calculeazaCost());

            Rezervare salvata =
                    service.save(rezervareCurenta);

            incarcaDate();

            for (int i = 0; i < rezervari.size(); i++) {

                if (rezervari.get(i).getId()
                        .equals(salvata.getId())) {

                    afiseazaRezervare(i);
                    break;
                }
            }

            succes("Rezervare salvata cu succes!");

        } catch (RuntimeException e) {

            eroare("Rezervarea nu a putut fi salvata!");
        }
    }

    private void confirmaStergere() {

        if (rezervareCurenta == null
                || rezervareCurenta.getId() == null) {

            eroare("Selecteaza o rezervare existenta!");
            return;
        }

        ConfirmDialog dialog = new ConfirmDialog();

        dialog.setHeader("Confirmare stergere");

        dialog.setText(
                "Doresti sa stergi rezervarea cu ID-ul "
                        + rezervareCurenta.getId() + "?"
        );

        dialog.setCancelable(true);
        dialog.setCancelText("Anuleaza");
        dialog.setConfirmText("Sterge");
        dialog.setConfirmButtonTheme("error primary");

        dialog.addConfirmListener(event -> stergeRezervare());

        dialog.open();
    }

    private void stergeRezervare() {

        try {

            service.delete(
                    Rezervare.class,
                    rezervareCurenta.getId()
            );

            incarcaDate();

            succes("Rezervare stearsa cu succes!");

        } catch (RuntimeException e) {

            eroare("Rezervarea nu a putut fi stearsa!");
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
