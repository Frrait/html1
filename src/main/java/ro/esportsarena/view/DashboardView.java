
package ro.esportsarena.view;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import ro.esportsarena.*;
import ro.esportsarena.service.JpaService;

import java.time.format.DateTimeFormatter;
import java.util.Comparator;

@Route(value = "", layout = MainLayout.class)
@PageTitle("ArenaEsports - Dashboard")
public class DashboardView extends VerticalLayout {

    private final JpaService service;

    public DashboardView(JpaService service) {

        this.service = service;

        setSizeFull();
        setPadding(true);
        setSpacing(true);

        addClassName("dashboard-view");

        incarcaDashboard();
    }

    private void incarcaDashboard() {

        removeAll();

        H2 titlu = new H2("Dashboard");

        Span subtitlu = new Span(
                "Prezentare generala a arenei ArenaEsports"
        );

        subtitlu.addClassName("dashboard-subtitle");

        Button refresh = new Button(
                "Actualizeaza",
                VaadinIcon.REFRESH.create(),
                event -> incarcaDashboard()
        );

        refresh.addThemeVariants(
                ButtonVariant.LUMO_TERTIARY
        );

        HorizontalLayout header =
                new HorizontalLayout(titlu, refresh);

        header.setWidthFull();
        header.setAlignItems(Alignment.CENTER);
        header.expand(titlu);

        add(header, subtitlu);

        Div statistici = new Div();

        statistici.addClassName("dashboard-grid");
        statistici.setWidthFull();

        statistici.add(

                creeazaCard(
                        "Jucatori",
                        String.valueOf(
                                service.count(Jucator.class)
                        ),
                        VaadinIcon.USERS,
                        "purple"
                ),

                creeazaCard(
                        "Rezervari",
                        String.valueOf(
                                service.count(Rezervare.class)
                        ),
                        VaadinIcon.CALENDAR,
                        "blue"
                ),

                creeazaCard(
                        "Calculatoare",
                        String.valueOf(
                                service.count(Calculator.class)
                        ),
                        VaadinIcon.DESKTOP,
                        "green"
                ),

                creeazaCard(
                        "Echipe",
                        String.valueOf(
                                service.count(Echipa.class)
                        ),
                        VaadinIcon.TROPHY,
                        "yellow"
                ),

                creeazaCard(
                        "Angajati",
                        String.valueOf(
                                service.count(Angajat.class)
                        ),
                        VaadinIcon.USER,
                        "pink"
                ),

                creeazaCard(
                        "Turnee",
                        String.valueOf(
                                service.count(Turneu.class)
                        ),
                        VaadinIcon.GAMEPAD,
                        "purple"
                ),

                creeazaCard(
                        "Meciuri",
                        String.valueOf(
                                service.count(Meci.class)
                        ),
                        VaadinIcon.FLAG,
                        "blue"
                ),

                creeazaCard(
                        "Valoare rezervari",
                        service.getTotalRezervari()
                                .toPlainString() + " RON",
                        VaadinIcon.MONEY,
                        "green"
                )
        );

        add(statistici);

        add(creeazaRezervariRecente());
    }

    private Component creeazaCard(
            String denumire,
            String valoare,
            VaadinIcon vaadinIcon,
            String culoare
    ) {

        Icon icon = vaadinIcon.create();

        icon.addClassNames(
                "stat-icon",
                "stat-" + culoare
        );

        Span eticheta = new Span(denumire);
        eticheta.addClassName("stat-label");

        Span numar = new Span(valoare);
        numar.addClassName("stat-value");

        HorizontalLayout parteaSuperioara =
                new HorizontalLayout(icon, eticheta);

        parteaSuperioara.setAlignItems(
                Alignment.CENTER
        );

        Div card = new Div(
                parteaSuperioara,
                numar
        );

        card.addClassName("stat-card");

        return card;
    }

    private Component creeazaRezervariRecente() {

        H3 titlu = new H3("Rezervari recente");

        Grid<Rezervare> grid =
                new Grid<>(Rezervare.class, false);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(
                        "dd.MM.yyyy HH:mm"
                );

        grid.addColumn(Rezervare::getId)
                .setHeader("ID")
                .setAutoWidth(true);

        grid.addColumn(r ->
                r.getJucator().getNume()
        ).setHeader("Jucator");

        grid.addColumn(r ->
                r.getCalculator().getModel()
        ).setHeader("Calculator");

        grid.addColumn(r ->
                r.getInceput().format(formatter)
        ).setHeader("Inceput");

        grid.addColumn(r ->
                r.getSfarsit().format(formatter)
        ).setHeader("Sfarsit");

        grid.addColumn(r ->
                r.getCost() + " RON"
        ).setHeader("Cost");

        grid.setItems(
                service.findAll(Rezervare.class)
                        .stream()
                        .sorted(
                                Comparator.comparing(
                                        Rezervare::getId
                                ).reversed()
                        )
                        .limit(5)
                        .toList()
        );

        grid.setWidthFull();
        grid.setHeight("300px");

        Div sectiune = new Div(titlu, grid);

        sectiune.setWidthFull();
        sectiune.addClassName("dashboard-section");

        return sectiune;
    }
}
