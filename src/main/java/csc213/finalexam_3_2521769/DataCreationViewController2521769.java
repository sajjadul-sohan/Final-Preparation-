
package csc213.finalexam_3_2521769;

import csc213.finalexam_1234567_3.AppendableObjectOutputStream;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.event.ActionEvent;
import javafx.stage.Stage;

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

        try {

            FXMLLoader myFxmlLoader = new FXMLLoader(
                    TollPlazaVehicleTag.class.getResource(
                            "DataProcessingView2521769.fxml"
                    )
            );

            Scene nextScene = new Scene(myFxmlLoader.load());

            Stage nextStage = new Stage();

            nextStage.setTitle("Data Processing View");

            nextStage.setScene(nextScene);

            nextStage.show();

        }

        catch (Exception e) {

            e.printStackTrace();

        }

    }


    @FXML
    public void ValidandAddNewTollButoon(ActionEvent actionEvent) {

        try {

            // Taking values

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

            if (tagID <= 0 || vehicleRegNo <= 0 ||
                    balance < 0 || tagMaintenanceFee < 0) {

                showAlert("Please enter valid positive values");
                return;

            }


            // Calculate actual maintenance fee

            float actualFee;

            if (utilityVehicle) {

                actualFee = 0;

            }

            else if (govtVehicle) {

                actualFee = tagMaintenanceFee * 0.5f;

            }

            else {

                actualFee = tagMaintenanceFee;

            }


            // Check balance

            if (balance < actualFee) {

                showAlert("Insufficient balance");
                return;

            }


            // Create object

            TollPlazaVehicleTag t = new TollPlazaVehicleTag(

                    tagID,
                    vehicleRegNo,
                    balance,
                    vehicleType,
                    tagMaintenanceFee,
                    utilityVehicle,
                    govtVehicle

            );


            // Save object

            File f = new File("TollPlazaVehicleTag.bin");

            FileOutputStream fos;

            ObjectOutputStream oos;

            if (f.exists() && f.length() > 0) {

                fos = new FileOutputStream(f, true);

                oos = new AppendableObjectOutputStream(fos);

            }

            else {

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
