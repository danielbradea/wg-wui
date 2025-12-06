package com.bid90.wgwui.views;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H6;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class ConfirmationDialog extends Dialog {

    public interface ConfirmListener {
        void onConfirm();
    }

    public ConfirmationDialog(String title, String message, ConfirmListener listener) {
        setHeaderTitle(title);

        add(new H6(message));

        Button cancel = new Button("Cancel", e -> close());
        Button confirm = new Button("Confirm", e -> {
            listener.onConfirm();
            close();
        });

        confirm.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_PRIMARY);

        HorizontalLayout footer = new HorizontalLayout(cancel, confirm);
        footer.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        footer.setWidthFull();

        getFooter().add(footer);
    }
}