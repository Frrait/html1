
package ro.esportsarena.view;

import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;

public class MainLayout extends AppLayout {

    public MainLayout() {

        setPrimarySection(Section.DRAWER);

        creeazaHeader();
        creeazaMeniu();
    }

    private void creeazaHeader() {

        DrawerToggle toggle = new DrawerToggle();

        H1 titlu = new H1("ArenaEsports");
        titlu.addClassName("header-title");

        Span versiune = new Span("Management System");
        versiune.addClassName("header-subtitle");

        HorizontalLayout header = new HorizontalLayout(
                toggle,
                titlu,
                versiune
        );

        header.setWidthFull();
        header.setAlignItems(
                HorizontalLayout.Alignment.CENTER
        );

        header.addClassName("app-header");

        addToNavbar(header);
    }

    private void creeazaMeniu() {

        Span logo = new Span("ARENA");
        logo.addClassName("brand-name");

        Span esports = new Span("ESPORTS");
        esports.addClassName("brand-accent");

        HorizontalLayout brand = new HorizontalLayout(
                VaadinIcon.GAMEPAD.create(),
                logo,
                esports
        );

        brand.setAlignItems(
                HorizontalLayout.Alignment.CENTER
        );

        brand.addClassName("sidebar-brand");

        Span sectiune = new Span("MANAGEMENT");
        sectiune.addClassName("sidebar-section");

        SideNav navigare = new SideNav();

        navigare.addItem(

                new SideNavItem(
                        "Dashboard",
                        DashboardView.class,
                        VaadinIcon.DASHBOARD.create()
                ),

                new SideNavItem(
                        "Jucatori",
                        JucatorView.class,
                        VaadinIcon.USERS.create()
                ),

                new SideNavItem(
                        "Rezervari",
                        RezervareView.class,
                        VaadinIcon.CALENDAR.create()
                )
        );

        navigare.addClassName("sidebar-nav");

        Span footer = new Span("ArenaEsports v1.0");
        footer.addClassName("sidebar-footer");

        Div spatiu = new Div();

        VerticalLayout sidebar = new VerticalLayout(
                brand,
                sectiune,
                navigare,
                spatiu,
                footer
        );

        sidebar.setSizeFull();
        sidebar.setPadding(true);
        sidebar.setFlexGrow(1, spatiu);
        sidebar.addClassName("app-sidebar");

        addToDrawer(sidebar);
    }
}
