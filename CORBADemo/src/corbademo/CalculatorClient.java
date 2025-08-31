/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package corbademo;

// CalculatorClient.java
import CalcModule.Calculator;
import CalcModule.CalculatorHelper;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;

public class CalculatorClient {
    public static void main(String[] args) {
        try {
            // Initialize the ORB
            ORB orb = ORB.init(args, null);

            // Get the naming context
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            // Resolve the object reference in naming
            String name = "Calculator";
            Calculator calc = CalculatorHelper.narrow(ncRef.resolve_str(name));

            System.out.println("Obtained a handle on server object: " + calc);
            int a = 10, b = 6;
            System.out.println("add(" + a + "," + b + ") = " + calc.add(a, b));
            System.out.println("subtract(" + a + "," + b + ") = " + calc.subtract(a, b));
        } catch (Exception e) {
            System.out.println("Client exception: " + e.toString());
            e.printStackTrace();
        }
    }
}

