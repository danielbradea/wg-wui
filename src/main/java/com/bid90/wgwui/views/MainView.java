package com.bid90.wgwui.views;


import com.bid90.wgwui.views.user.UserView;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route("/")
@PageTitle("MainView")
public class MainView extends AppLayout {

    public MainView() {
        DrawerToggle toggle = new DrawerToggle();

        H1 title = new H1("WG-WUI");
        title.getStyle().set("font-size", "var(--lumo-font-size-l)")
                .set("margin", "0");

        addToDrawer(drawerMenu());
        addToNavbar(toggle, title);
    }

    private Component drawerMenu() {
        var nav = new SideNav();
        SideNavItem userLink = new SideNavItem("User",
                UserView.class, FontAwesome.Solid.USER.create());
        SideNavItem settingsLink = new SideNavItem("Settings",
                SettingsView.class, FontAwesome.Solid.GEAR.create());

        nav.addItem(userLink, settingsLink);
        return nav;
    }
}
