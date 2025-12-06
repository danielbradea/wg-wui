package com.bid90.wgwui.views;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.accordion.Accordion;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "/settings", layout = MainView.class)
@PageTitle("SettingsView")
public class SettingsView extends VerticalLayout {

    public SettingsView() {

        setSizeFull();

        Accordion accordion = new Accordion();
        accordion.add("Connection Settings",connectionForm());
        accordion.add("Keys",keysForm());
        accordion.add("Advanced Settings",advancedSettingsForm());
        accordion.add("System",sistemForm());
        add(accordion);
    }

    private Component sistemForm() {
        FormLayout formLayout = new FormLayout();

        return formLayout;
    }

    private Component advancedSettingsForm() {
        FormLayout formLayout = new FormLayout();

        return formLayout;
    }

    private Component keysForm() {
        FormLayout formLayout = new FormLayout();




        PasswordField privateKey = new PasswordField("Private Key");
        privateKey.setReadOnly(true);


        TextField publicKey = new TextField("Public Key");
        publicKey.setReadOnly(true);

        Button regenKeys = new Button("Regenerate Keys");

        formLayout.add(privateKey, publicKey, regenKeys);
        return formLayout;
    }

    private Component connectionForm() {
        FormLayout formLayout = new FormLayout();

        return formLayout;
    }
}
