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

import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.application.Application;

public class SalesAppDriver extends Application{

	public static void main(String[] args) {
		
		System.out.println("Insert Input File: ");
		launch(args);
	}
@Override
	
	public void start(Stage stage) throws Exception {
		SalesAppFX root = new SalesAppFX();
		stage.setScene(new Scene(root));
		stage.setTitle("Store Sales Data Processor");
		stage.show();
	}
}
