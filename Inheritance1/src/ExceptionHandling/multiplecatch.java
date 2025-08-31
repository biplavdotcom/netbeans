/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExceptionHandling;

/**
 *
 * @author sundippahimlimbu
 */
public class multiplecatch {
     public void test() throws ArithmeticException, ArrayIndexOutOfBoundsException{
            try{
              int a[] = new int[5];
              a[5] = 30/0;
            }
            catch(ArithmeticException e){
                System.out.println("Arithmetic Exception error");
            }
            catch(ArrayIndexOutOfBoundsException e){
                System.out.println("Arrray Exception error");

            }
            catch(Exception e){
                System.out.println("parent exception occurs");
            }
            finally{
                System.out.println("finally block is always executed");
            }
         
    }
    
    public static void main(String[] args){
       multiplecatch m = new multiplecatch();
       m.test();
       
    }
}
    
