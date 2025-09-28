package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

public class App extends Application {

    private RegexProcessor regexProcessor = new RegexProcessor();
    private DataManager dataManager = new DataManager();

    @Override
    public void start(Stage stage) {
        // Input fields
        TextArea textInput = new TextArea();
        textInput.setPromptText("Enter your text here...");
        textInput.setWrapText(true);

        TextField regexInput = new TextField();
        regexInput.setPromptText("Enter regex pattern (e.g., \\d+)");

        TextField replacementInput = new TextField();
        replacementInput.setPromptText("Enter replacement text (optional)");

        // Buttons
        Button searchButton = new Button("Search Matches");
        Button replaceButton = new Button("Replace Matches");
        Button saveButton = new Button("Save Result");

        // Output area
        TextArea resultArea = new TextArea();
        resultArea.setEditable(false);
        resultArea.setPromptText("The Result...");

        // Actions
        searchButton.setOnAction(e -> {
            String text = textInput.getText();
            String regex = regexInput.getText();

            if (text.isEmpty() || regex.isEmpty()) {
                resultArea.setText(" Please enter both text and regex.");
                return;
            }

            try {
                List<String> matches = regexProcessor.findMatches(text, regex);

                if (matches.isEmpty()) {
                    resultArea.setText("No matches found for pattern: " + regex);
                } else {
                    resultArea.setText(" Matches found:\n" + matches);
                }
            } catch (Exception ex) {
                resultArea.setText("Invalid regex pattern: " + regex);
            }
        });

        replaceButton.setOnAction(e -> {
            String text = textInput.getText();
            String regex = regexInput.getText();
            String replacement = replacementInput.getText();

            if (text.isEmpty() || regex.isEmpty()) {
                resultArea.setText("Please enter text and regex (replacement optional).");
                return;
            }

            String replaced = regexProcessor.replaceMatches(text, regex, replacement);
            resultArea.setText("Replaced text:\n" + replaced);
        });

        saveButton.setOnAction(e -> {
            String regex = regexInput.getText();
            String result = resultArea.getText();

            if (regex.isEmpty() || result.isEmpty()) {
                resultArea.setText("Nothing to save.");
                return;
            }

            dataManager.addResult(regex, result);
            resultArea.setText("Saved!\n\nHistory:\n" + dataManager.getHistory());
        });

        // Layout
        VBox layout = new VBox(10, textInput, regexInput, replacementInput,
                searchButton, replaceButton, saveButton, resultArea);
        layout.setPadding(new Insets(15));

        Scene scene = new Scene(layout, 600, 500);
        stage.setTitle("Text Processing Tool");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
