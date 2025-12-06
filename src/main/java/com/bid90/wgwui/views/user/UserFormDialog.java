package com.bid90.wgwui.views.user;

import com.bid90.wgwui.dto.UserFormData;
import com.bid90.wgwui.model.UserRole;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextField;

/**
 * Dialog form for creating or editing a user.
 * Provides fields for name, email, password, and role selection.
 * Supports a SaveListener callback for handling form submission.
 */
public class UserFormDialog extends Dialog {

    private final TextField name = new TextField("Name");
    private final EmailField email = new EmailField("Email");
    private final PasswordField password = new PasswordField("Password");
    private final PasswordField rePassword = new PasswordField("Re-Password");
    private final Select<UserRole> roleSelect = new Select<>();

    private final UserFormData userFormData;
    private final SaveListener saveListener;

    /**
     * Callback interface for saving user form data.
     */
    public interface SaveListener {
        /**
         * Called when the user clicks the save button.
         *
         * @param userFormData the user form data entered in the dialog
         */
        void onSave(UserFormData userFormData);
    }

    /**
     * Constructs a UserFormDialog.
     *
     * @param userFormData existing user data for editing, or null for new user
     * @param saveListener callback to handle form submission
     */
    public UserFormDialog(UserFormData userFormData, SaveListener saveListener) {
        this.userFormData = userFormData != null ? userFormData : new UserFormData();
        this.saveListener = saveListener;

        setHeaderTitle(userFormData != null ? "Edit User" : "Add User");

        buildForm();
        populateFields();
    }

    /**
     * Builds the form layout and dialog footer with Save/Cancel buttons.
     */
    private void buildForm() {
        // Set required fields
        name.setRequired(true);
        email.setRequired(true);
        password.setRequired(true);
        rePassword.setRequired(true);

        // Configure role select
        roleSelect.setLabel("Role");
        roleSelect.setItems(UserRole.values());

        // Form layout
        FormLayout form = new FormLayout(name, email, password, rePassword, roleSelect);
        form.setResponsiveSteps(
                new FormLayout.ResponsiveStep("0", 1),
                new FormLayout.ResponsiveStep("500px", 2)
        );

        // Buttons
        Button save = new Button("Save", e -> saveAction());
        save.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        Button cancel = new Button("Cancel", e -> close());

        HorizontalLayout footer = new HorizontalLayout(cancel, save);
        footer.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
        footer.setWidthFull();

        add(form);
        getFooter().add(footer);
    }

    /**
     * Handles the save action.
     * Validates passwords and collects form data before invoking the save listener.
     */
    private void saveAction() {
        if (!password.getValue().isBlank() || !rePassword.getValue().isBlank()) {
            if (!password.getValue().equals(rePassword.getValue())) {
                rePassword.setInvalid(true);
                rePassword.setErrorMessage("Passwords do not match");
                return;
            }
            userFormData.setPassword(password.getValue());
        }

        userFormData.setName(name.getValue());
        userFormData.setEmail(email.getValue());
        userFormData.setRole(roleSelect.getValue());

        saveListener.onSave(userFormData);
        close();
    }

    /**
     * Populates the form fields with existing user data, or sets defaults for new users.
     */
    private void populateFields() {
        name.setValue(userFormData.getName() != null ? userFormData.getName() : "");
        email.setValue(userFormData.getEmail() != null ? userFormData.getEmail() : "");

        // Ensure role items are set before setting value
        roleSelect.setItems(UserRole.values());
        roleSelect.setValue(userFormData.getRole() != null ? userFormData.getRole() : UserRole.USER);

        password.clear();
        rePassword.clear();
    }

}

