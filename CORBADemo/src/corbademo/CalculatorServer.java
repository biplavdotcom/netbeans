/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package corbademo;
// CalculatorServer.java
import CalcModule.CalculatorPOA;
import CalcModule.CalculatorHelper;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;
import org.omg.PortableServer.POAHelper;
import org.omg.CosNaming.*;

public class CalculatorServer extends CalculatorPOA {

    private ORB orb;

    public void setORB(ORB orb_val) {
        orb = orb_val;
    }

    // Implementation of IDL methods
    @Override
    public int add(int a, int b) {
        System.out.println("Server: add(" + a + "," + b + ")");
        return a + b;
    }

    @Override
    public int subtract(int a, int b) {
        System.out.println("Server: subtract(" + a + "," + b + ")");
        return a - b;
    }

    // main for server
    public static void main(String[] args) {
        try {
            // Initialize the ORB
            ORB orb = ORB.init(args, null);

            // Get reference to root POA & activate manager
            POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootpoa.the_POAManager().activate();

            // Create servant and register it with the ORB
            CalculatorServer calcImpl = new CalculatorServer();
            calcImpl.setORB(orb);

            // Obtain object reference from servant
            org.omg.CORBA.Object ref = rootpoa.servant_to_reference(calcImpl);
            CalcModule.Calculator href = CalcModule.CalculatorHelper.narrow(ref);

            // Get the naming context
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            // Bind the object reference in naming service
            String name = "Calculator";
            NameComponent path[] = ncRef.to_name(name);
            ncRef.rebind(path, href);

            System.out.println("CalculatorServer ready and waiting...");
            orb.run(); // wait for invocations
        } catch (Exception e) {
            System.err.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
