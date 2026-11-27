package sales;
/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: Sales Data Processor
 * Due: 11/18/26
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Mia Wicksteed
*/

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;


public class SalesAppFX extends VBox{
	private TextField inFile;
	private TextField outFile;
	private TextArea output;
	private Label inFileLabel;
	private Label outFileLabel;
	private Button processButton, saveButton;
	private HBox hBox1, hBox2, hBox3, hBox4;
	
	public SalesAppFX() {
		processButton = new Button("Load & Process");
		saveButton = new Button("Save Summary");
		inFile = new TextField();
		outFile = new TextField();
		output= new TextArea();
		inFileLabel = new Label("Input File: ");
		outFileLabel = new Label("Output File: ");
		hBox1= new HBox();
		hBox2= new HBox();
		hBox3= new HBox();
		hBox4= new HBox();

		
		Insets margins = new Insets(10);

		HBox.setMargin(processButton, margins);
		HBox.setMargin(saveButton, margins);
		HBox.setMargin(inFile, margins);
		HBox.setMargin(inFileLabel, margins);
		HBox.setMargin(outFile, margins);
		HBox.setMargin(outFileLabel, margins);
		

		VBox.setMargin(hBox1, margins);
		VBox.setMargin(hBox2, margins);
		VBox.setMargin(hBox3, margins);
		VBox.setMargin(hBox4, margins);

		hBox3.setAlignment(Pos.CENTER);
		hBox4.setAlignment(Pos.CENTER);
		
		hBox1.getChildren().addAll( inFileLabel, inFile);
		hBox2.getChildren().addAll( outFileLabel, outFile);
		hBox3.getChildren().addAll( processButton, saveButton);
		hBox4.getChildren().addAll( output);
		this.getChildren().addAll(hBox1, hBox2, hBox3, hBox4);
		
		addButtonActions handler = new addButtonActions();
		processButton.setOnAction(handler);
		saveButton.setOnAction(handler);

	}
	
	private class addButtonActions implements EventHandler<ActionEvent> {
		@Override
		public void handle(ActionEvent event) {
			Object source = event.getSource();
			if (source== processButton) {
				String inputName= inFile.getText();
				SalesFileIO inOut= new SalesFileIO();
				SalesDataUtility data=new SalesDataUtility();
				output.setText("Data loaded from "+inputName+"\n"+data.toString(inOut.readSalesData(inputName)));
			} else if (source==saveButton) {
				String outputName=outFile.getText();
				String inputName= inFile.getText();
				SalesFileIO inOut= new SalesFileIO();
				inOut.writeSummary(outputName, inOut.readSalesData(inputName));
			} 
		}
	}
}