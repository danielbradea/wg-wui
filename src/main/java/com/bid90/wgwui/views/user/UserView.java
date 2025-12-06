package com.bid90.wgwui.views.user;

import com.bid90.wgwui.dto.UserDTO;
import com.bid90.wgwui.dto.UserFormData;
import com.bid90.wgwui.model.User;
import com.bid90.wgwui.service.UserService;
import com.bid90.wgwui.views.ConfirmationDialog;
import com.bid90.wgwui.views.MainView;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;

import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.grid.Grid;

import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;


/**
 * View for managing users.
 * Displays a grid of users with their details, roles, and actions (edit/delete).
 * Allows adding new users through a dialog form.
 */
@Route(value = "/user", layout = MainView.class)
@PageTitle("UserView")
@JsModule("@vaadin/vaadin-lumo-styles/badge.js")
public class UserView extends VerticalLayout {

    private final UserService userService;
    private final Grid<UserDTO> grid = new Grid<>(UserDTO.class, false);

    /**
     * Constructs the UserView with a given UserService.
     *
     * @param userService service for CRUD operations on users
     */
    public UserView(UserService userService) {
        this.userService = userService;

        add(createToolbar());
        add(createGrid());
        refreshGrid();
        setSizeFull();
    }

    /**
     * Refreshes the grid with current users from the service.
     */
    private void refreshGrid() {
        grid.setItems(userService.listAll()
                .stream()
                .map(UserDTO::new)
                .toList());
    }

    /**
     * Creates the main grid displaying users with columns for ID, name, email, role, and actions.
     *
     * @return the configured grid component
     */
    private Component createGrid() {
        grid.removeAllColumns();

        grid.addColumn(UserDTO::getId).setHeader("ID").setAutoWidth(true);
        grid.addColumn(UserDTO::getName).setHeader("Name").setAutoWidth(true);
        grid.addColumn(UserDTO::getEmail).setHeader("Email").setAutoWidth(true);

        grid.addColumn(new ComponentRenderer<>(userDTO -> {
            Span roleBadge = new Span(userDTO.getRole().name());
            roleBadge.getElement().getThemeList().add("badge");
            return roleBadge;
        })).setHeader("Role").setAutoWidth(true);

        grid.addColumn(new ComponentRenderer<>(userDTO -> createActionButtons(userDTO)))
                .setHeader("Actions").setAutoWidth(true);

        return grid;
    }

    /**
     * Creates toolbar with search field and Add User button.
     *
     * @return the toolbar component
     */
    private Component createToolbar() {
        HorizontalLayout toolbar = new HorizontalLayout();
        toolbar.setSpacing(true);

        TextField search = new TextField();
        search.setPlaceholder("Search");

        Button addUser = new Button("Add User", FontAwesome.Solid.USER_PLUS.create());
        addUser.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        addUser.addClickListener(e -> addUserDialog());

        toolbar.add(search, addUser);
        return toolbar;
    }

    /**
     * Opens a dialog to add a new user.
     */
    private void addUserDialog() {
        UserFormDialog dialog = new UserFormDialog(null, formData -> {
            User user = new User();
            mapFormDataToUser(formData, user);
            userService.save(user);
            refreshGrid();
            showNotification("User added successfully!", NotificationVariant.LUMO_SUCCESS);
        });
        dialog.open();
    }

    /**
     * Opens a dialog to edit an existing user.
     *
     * @param id           the ID of the user to edit
     * @param userFormData the current form data to populate the dialog
     */
    private void editUserDialog(Long id, UserFormData userFormData) {
        UserFormDialog dialog = new UserFormDialog(userFormData, formData -> {
            User user = new User();
            user.setId(id);
            mapFormDataToUser(formData, user);
            userService.save(user);
            refreshGrid();
            showNotification("User updated successfully!", NotificationVariant.LUMO_SUCCESS);
        });
        dialog.open();
    }

    /**
     * Creates the action buttons (edit and delete) for a given user.
     *
     * @param userDTO the user data
     * @return a HorizontalLayout containing the buttons
     */
    private HorizontalLayout createActionButtons(UserDTO userDTO) {
        Button edit = new Button(FontAwesome.Solid.USER_EDIT.create());
        edit.addClickListener(e -> {
            UserFormData formData = new UserFormData();
            formData.setName(userDTO.getName());
            formData.setEmail(userDTO.getEmail());
            formData.setRole(userDTO.getRole());
            editUserDialog(userDTO.getId(), formData);
        });

        Button delete = new Button(FontAwesome.Solid.X.create());
        delete.addThemeVariants(ButtonVariant.LUMO_ERROR);
        delete.addClickListener(e -> new ConfirmationDialog(
                "Confirm Deletion",
                "Are you sure you want to permanently delete the user: " + userDTO.getName() + "?",
                () -> {
                    userService.deleteById(userDTO.getId());
                    refreshGrid();
                    showNotification("User deleted successfully!", NotificationVariant.LUMO_SUCCESS);
                }
        ).open());

        HorizontalLayout layout = new HorizontalLayout(edit, delete);
        layout.setSpacing(true);
        return layout;
    }

    /**
     * Maps UserFormData fields to a User entity.
     *
     * @param formData the form data
     * @param user     the user entity to populate
     */
    private void mapFormDataToUser(UserFormData formData, User user) {
        user.setName(formData.getName());
        user.setEmail(formData.getEmail());
        user.setPassword(formData.getPassword());
        user.setRole(formData.getRole());
    }

    /**
     * Shows a notification with given message and theme.
     *
     * @param message the message text
     * @param variant the theme variant
     */
    private void showNotification(String message, NotificationVariant variant) {
        Notification notification = Notification.show(message, 2000, Notification.Position.TOP_END);
        notification.addThemeVariants(variant);
    }
}