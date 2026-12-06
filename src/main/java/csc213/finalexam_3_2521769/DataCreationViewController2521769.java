
package csc213.finalexam_3_2521769;

import csc213.finalexam_1234567_3.AppendableObjectOutputStream;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.event.ActionEvent;

import java.io.*;

public class DataCreationViewController2521769 {

    @FXML
    private AnchorPane dataCreationID;

    @FXML
    private TextField tagid;

    @FXML
    private TextField vehicleRegid;

    @FXML
    private CheckBox isUtilityid;

    @FXML
    private Label tagMainatnceNotImputid;

    @FXML
    private ComboBox<String> vechiletypeComboBox;

    @FXML
    private CheckBox isGovVechileid;

    @FXML
    private TextField balanceid;

    @FXML
    private Label tagMaintenceFeeid;

    @FXML
    private TextField tagMaintenancefeeid;


    @FXML
    public void initialize() {
        vechiletypeComboBox.getItems().addAll(
                "Car", "SUV", "MPV", "BUS", "Truck"
        );
    }


    @FXML
    public void gotoDataViewPageButton(ActionEvent actionEvent) {

    }


    @FXML
    public void ValidandAddNewTollButoon(ActionEvent actionEvent) {

        try {

            // Taking values from input fields

            int tagID = Integer.parseInt(tagid.getText());

            float balance = Float.parseFloat(balanceid.getText());

            int vehicleRegNo =
                    Integer.parseInt(vehicleRegid.getText());

            String vehicleType = vechiletypeComboBox.getValue();

            float tagMaintenanceFee =
                    Float.parseFloat(tagMaintenancefeeid.getText());

            boolean utilityVehicle = isUtilityid.isSelected();

            boolean govtVehicle = isGovVechileid.isSelected();


            // Validation

            if (vehicleType == null) {
                showAlert("Please select vehicle type");
                return;
            }

            if (utilityVehicle && balance > 0) {
                showAlert("Utility vehicle balance must be zero");
                return;
            }

            if (!utilityVehicle && balance < tagMaintenanceFee) {
                showAlert("Insufficient balance");
                return;
            }


            // Creating object

            TollPlazaVehicleTag t = new TollPlazaVehicleTag(
                    tagID,
                    (int) balance,
                    vehicleRegNo,
                    vehicleType,
                    tagMaintenanceFee,
                    utilityVehicle,
                    govtVehicle
            );


            // Saving object

            File f = new File("TollPlazaVehicleTag.bin");

            FileOutputStream fos;

            ObjectOutputStream oos;

            if (f.exists() && f.length() > 0) {

                fos = new FileOutputStream(f, true);

                oos = new AppendableObjectOutputStream(fos);

            } else {

                fos = new FileOutputStream(f);

                oos = new ObjectOutputStream(fos);

            }

            oos.writeObject(t);

            oos.close();

            showAlert("Toll vehicle tag added successfully!");

        }

        catch (NumberFormatException e) {

            showAlert("Please enter valid numeric values");

        }

        catch (IOException e) {

            e.printStackTrace();

            showAlert("Error saving data");

        }

    }


    private void showAlert(String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setContentText(message);

        alert.showAndWait();

    }

}
