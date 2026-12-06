
package csc213.finalexam_3_2521769;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.beans.property.ReadOnlyObjectWrapper;

import java.io.*;

public class DataProcessingViewController2521769 {

    @FXML
    private TableView<TollPlazaVehicleTag> TabileViewID;

    @FXML
    private TableColumn<TollPlazaVehicleTag, String> VehicleTypeCo;

    @FXML
    private TableColumn<TollPlazaVehicleTag, Boolean> IsgovVehicleCO;

    @FXML
    private ComboBox<String> selectVehicleComboBox;

    @FXML
    private Label filternodemsgid;

    @FXML
    private TableColumn<TollPlazaVehicleTag, Integer> tagidCo;

    @FXML
    private TableColumn<TollPlazaVehicleTag, Boolean> isUtilityVechileCo;

    @FXML
    private TableColumn<TollPlazaVehicleTag, Float> BalanceidCo;

    @FXML
    private TableColumn<TollPlazaVehicleTag, Float> TagMaintenanceFeeCo;

    @FXML
    private TableColumn<TollPlazaVehicleTag, Integer> vehicleRegNoCo;


    @FXML
    public void initialize() {

        selectVehicleComboBox.getItems().addAll(
                "Car", "SUV", "MPV", "BUS", "Truck"
        );

        // Set Cell Value Factory

        tagidCo.setCellValueFactory(
                new PropertyValueFactory<>("tagID")
        );

        BalanceidCo.setCellValueFactory(
                new PropertyValueFactory<>("balance")
        );

        vehicleRegNoCo.setCellValueFactory(
                new PropertyValueFactory<>("vechicleRegNo")
        );

        VehicleTypeCo.setCellValueFactory(
                new PropertyValueFactory<>("vehicleType")
        );

        isUtilityVechileCo.setCellValueFactory(
                new PropertyValueFactory<>("utilityVehicle")
        );

        IsgovVehicleCO.setCellValueFactory(
                new PropertyValueFactory<>("govtVehicle")
        );

        TagMaintenanceFeeCo.setCellValueFactory(
                cellData -> new ReadOnlyObjectWrapper<>(
                        cellData.getValue().getTagMaintananceFee()
                )
        );

    }


    @FXML
    public void LoadTableButton(ActionEvent actionEvent) {

        ObservableList<TollPlazaVehicleTag> list =
                FXCollections.observableArrayList();

        File f = new File("TollPlazaVehicleTag.bin");

        if (!f.exists()) {

            filternodemsgid.setText("No data found");
            TabileViewID.setItems(list);
            return;

        }

        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(f))) {

            while (true) {

                TollPlazaVehicleTag t =
                        (TollPlazaVehicleTag) ois.readObject();

                String selectedVehicle =
                        selectVehicleComboBox.getValue();

                if (selectedVehicle == null ||
                        selectedVehicle.equals(t.getVehicleType())) {

                    list.add(t);

                }

            }

        }

        catch (EOFException e) {

            // End of file reached

        }

        catch (IOException | ClassNotFoundException e) {

            e.printStackTrace();
            filternodemsgid.setText("Error loading data");

        }

        TabileViewID.setItems(list);

        if (list.isEmpty()) {

            filternodemsgid.setText("No matching vehicle found");

        } else {

            filternodemsgid.setText(
                    list.size() + " vehicle records found"
            );

        }

    }

}
