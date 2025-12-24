/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Negocio;

/**
 *
 * @author PC
 */
/*
Ej:-2
Toda esta clase nos ayuda a entender mas sobre el manejo de 
estructuras de datos antes de lanzarnos con TDAFraccion, se
recomienda entender detalladamente el funcionamiento de dicho
código.
Dato extra: El signo es un atributo, pero no se lo declara
porque va ligado al atributo valor ej:-2, el signo es '-'.
*/
public class Numero {
//Atributos
    int valor;
//Constructor
    //Con parámetros de entrada
    public Numero(){
        valor=0;
    }
    //Sin parámetros de entrada
    public Numero(int v, char signo){
        if (signo=='+'){
            valor=Math.abs(v);
        }else{
            valor=-Math.abs(v);
        }
    }    public void setValor(int v){
        if (valor>=0){
            valor=v;
        }else{
            valor=-v;
        }  
//Setters
  
    }
    public void setSigno(char signo){
        if (signo=='+'){
            valor=Math.abs(valor);
        }else{
            valor=-Math.abs(valor);
        }
    }
//Getters
    public int getValor(){
        return Math.abs(valor);
    }
    public char getSigno(){
        if (valor>=0){
            return '+';
        }else{
            return '-';
        }
    }
//Métodos extras
    public void suma(Numero A, Numero B){
        valor=A.valor+B.valor;
    }
    public void resta(Numero A, Numero B){
        valor=A.valor-B.valor;
    }
    public void multiplicacion(Numero A, Numero B){
        valor=A.valor*B.valor;
    }
    public void division(Numero A, Numero B){
        valor=A.valor/B.valor;
    }   
//ToString
    @Override
    public String toString() {
        return getSigno() + Integer.toString(getValor());
    }
    
    public static void main(String[] args) {
        Numero A=new Numero();
        System.out.println(A.toString());
        Numero B=new Numero(-7,'+');
        System.out.println(B.toString());
        Numero C=new Numero();
        C.suma(A, B);
        System.out.println(C.toString());
        C.resta(A, B);
        System.out.println(C.toString());
        C.multiplicacion(A, B);
        System.out.println(C.toString());
        C.division(A, B);
        System.out.println(C.toString());
    }
}
