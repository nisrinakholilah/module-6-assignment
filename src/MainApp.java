import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MainApp extends Application {

    private ObservableList<Building> buildingData = FXCollections.observableArrayList();
    private Label totalLabel = new Label("Total Buildings: 0");

    @Override
    public void start(Stage stage) {

        Label title = new Label("🏙 Smart City Building Manager");
        Label subtitle = new Label("Manage Hospitals, Cinemas, and Apartments");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        TextField searchField = new TextField();
        searchField.setPromptText("Search Building...");

        TableView<Building> table = new TableView<>();
        table.setItems(buildingData);
        searchField.textProperty().addListener((obs, oldVal, newVal) -> {
            table.setItems(buildingData.filtered(building -> building.getName().toLowerCase().contains(newVal.toLowerCase())));
        });

        TableColumn<Building, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Building, String> addressCol = new TableColumn<>("Address");
        addressCol.setCellValueFactory(new PropertyValueFactory<>("address"));

        TableColumn<Building, Integer> floorCol = new TableColumn<>("Floors");
        floorCol.setCellValueFactory(new PropertyValueFactory<>("numberOfFloors"));

        TableColumn<Building, BuildingStatus> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        TableColumn<Building, String> typeCol = new TableColumn<>("Type");
        TableColumn<Building, String> detailCol = new TableColumn<>("Detail");
        detailCol.setCellValueFactory(cellData -> {
            Building b = cellData.getValue();
            if (b instanceof Hospital) {
                Hospital h = (Hospital) b;
                return new SimpleStringProperty("Beds: " + h.getNumberOfBeds());
            } else if (b instanceof Cinema) {
                Cinema c = (Cinema) b;
                return new SimpleStringProperty("Revenue: " + c.getMonthlyRevenue());
            } else if (b instanceof Apartment) {
                Apartment a = (Apartment) b;
                return new SimpleStringProperty("Revenue: " + a.getMonthlyRevenue());
            }
            return new SimpleStringProperty("-");
        });

        typeCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getClass().getSimpleName()));

        table.getColumns().addAll(
                nameCol,
                addressCol,
                floorCol,
                statusCol,
                typeCol,
                detailCol
        );

        ComboBox<String> typeBox = new ComboBox<>();
        typeBox.getItems().addAll("Hospital", "Cinema", "Apartment");

        ComboBox<BuildingStatus> statusBox = new ComboBox<>();
        statusBox.getItems().addAll(BuildingStatus.values());

        TextField nameField = new TextField();
        TextField addressField = new TextField();
        TextField floorField = new TextField();
        Label extraLabel = new Label("Number of Beds");
        TextField extraField = new TextField();

        typeBox.setOnAction(e -> {
            if ("Hospital".equals(typeBox.getValue())) {
                extraLabel.setText("Number of Beds");
            } else {
                extraLabel.setText("Monthly Revenue");
            }

        });

        Button addButton = new Button("➕ Save Building");
        Button updateButton = new Button("✏ Update Building");
        Button clearButton = new Button("🔄 Clear Form");
        addButton.setOnAction(e -> {
            try {
                String type = typeBox.getValue();
                String name = nameField.getText();
                String address = addressField.getText();
                int floors = Integer.parseInt(floorField.getText());
                BuildingStatus status = statusBox.getValue();

                for (Building b : buildingData) {
                    if (b.getName().equalsIgnoreCase(name)) {
                        throw new InvalidDataException("Building name already exists!");
                    }
                }

                Building building;

                if ("Hospital".equals(type)) {
                    int beds = Integer.parseInt(extraField.getText());
                    building = new Hospital(name, address, floors, status, beds);
                } else if ("Cinema".equals(type)) {
                    double revenue = Double.parseDouble(extraField.getText());
                    building = new Cinema(name, address, floors, status, revenue);
                } else {
                    double revenue = Double.parseDouble(extraField.getText());
                    building = new Apartment(name, address, floors, status, revenue);
                }

                buildingData.add(building);
                totalLabel.setText("Total Buildings: " + buildingData.size());
                nameField.clear();
                addressField.clear();
                floorField.clear();
                extraField.clear();

            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setHeaderText("Error");
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }

        });

        updateButton.setOnAction(e -> {
            Building selected = table.getSelectionModel().getSelectedItem();
            if(selected != null){
                selected.setName(nameField.getText());
                selected.setAddress(addressField.getText());
                selected.setNumberOfFloors(Integer.parseInt(floorField.getText()));
                selected.setStatus(statusBox.getValue());
                table.refresh();
            }

        });

        clearButton.setOnAction(e -> {
            nameField.clear();
            addressField.clear();
            floorField.clear();
            extraField.clear();
        });

        Button deleteButton = new Button("Delete");

        deleteButton.setOnAction(e -> {
            Building selected = table.getSelectionModel().getSelectedItem();
            if(selected != null){
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Delete Confirmation");
                alert.setHeaderText("Delete Building");
                alert.setContentText("Are you sure?");
                alert.showAndWait().ifPresent(response -> {
                    if(response == ButtonType.OK){
                        buildingData.remove(selected);
                        totalLabel.setText("Total Buildings: " + buildingData.size());
                    }
                });

            }

        });

        table.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, selected) -> {
            if(selected != null){
                nameField.setText(selected.getName());
                addressField.setText(selected.getAddress());
                floorField.setText(String.valueOf(selected.getNumberOfFloors()));
                statusBox.setValue(selected.getStatus());
            }
        });

        VBox form = new VBox(
                10,
                new Label("Type"),
                typeBox,
                new Label("Name"),
                nameField,
                new Label("Address"),
                addressField,
                new Label("Floors"),
                floorField,
                new Label("Status"),
                statusBox,

                extraLabel,
                extraField,

                addButton,
                updateButton,
                deleteButton,
                clearButton,
                totalLabel
        );

        form.setPadding(new Insets(10));

        BorderPane root = new BorderPane();
        VBox header = new VBox(
                5,
                title,
                subtitle,
                searchField
        );

        root.setTop(header);
        root.setCenter(table);
        root.setRight(form);

        BorderPane.setMargin(title, new Insets(10));

        Scene scene = new Scene(root, 1000, 600);
        stage.setTitle("Smart City Management System");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}