package org.itproger.urlshortener;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.sql.SQLException;
import java.util.List;

public class HelloController {

    @FXML
    private TextField fullUrlField;

    @FXML
    private TextField shortNameField;

    @FXML
    private Label statusLabel;

    @FXML
    private VBox linksContainer;

    private final DB db = new DB();

    @FXML
    public void initialize() {
        loadLinks();
    }

    @FXML
    protected void onAddLinkClick() {
        String fullUrl = fullUrlField.getText().trim();
        String shortName = shortNameField.getText().trim();

        if (fullUrl.isEmpty() || shortName.isEmpty()) {
            showError("Please fill in both fields!");
            return;
        }

        try {
            if (db.isShortNameExists(shortName)) {
                showError("Please choose another short name");
                return;
            }

            db.addLink(fullUrl, shortName);
            showSuccess("Added!");
            fullUrlField.clear();
            shortNameField.clear();
            loadLinks();

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            showError("Database connection error");
        }
    }

    private void loadLinks() {
        linksContainer.getChildren().clear();
        try {
            List<Link> links = db.getAllLinks();
            if (links.isEmpty()) {
                Label emptyLabel = new Label("No links added yet");
                emptyLabel.getStyleClass().add("link-full");
                linksContainer.getChildren().add(emptyLabel);
                return;
            }

            for (Link link : links) {
                VBox card = new VBox(4);
                card.getStyleClass().add("link-item-card");

                Label shortLabel = new Label("Short link: " + link.getShortName());
                shortLabel.getStyleClass().add("link-short");

                Label fullLabel = new Label(link.getFullUrl());
                fullLabel.getStyleClass().add("link-full");

                card.getChildren().addAll(shortLabel, fullLabel);
                linksContainer.getChildren().add(card);
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            showError("Failed to load links from database");
        }
    }

    private void showError(String message) {
        statusLabel.getStyleClass().removeAll("status-success");
        if (!statusLabel.getStyleClass().contains("status-error")) {
            statusLabel.getStyleClass().add("status-error");
        }
        statusLabel.setText(message);
    }

    private void showSuccess(String message) {
        statusLabel.getStyleClass().removeAll("status-error");
        if (!statusLabel.getStyleClass().contains("status-success")) {
            statusLabel.getStyleClass().add("status-success");
        }
        statusLabel.setText(message);
    }
}