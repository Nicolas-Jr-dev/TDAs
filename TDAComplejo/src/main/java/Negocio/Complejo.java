/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Negocio;

/**
 *
 * @author PC
 */
/*
Ej:3.0-2i
Dato: 'i' es un atributo que se mantiene CONSTANTE,
por lo tanto, no se lo toma en cuenta y se lo concatena
en el toString.
*/
public class Complejo {
    //Atributo
        float Preal;
        int Pimag;
    //Constructor
        //Sin parámetros de entrada
        public Complejo(){
            Preal=0;
            Pimag=0;
        }
        //Con parámetros de entrada
        public Complejo(float Preal,int Pimag){
            this.Preal=Preal;
            this.Pimag=Pimag;
        }
    //Set
        public void setPreal(float Preal){
            this.Preal=Preal;
        }
        public void setPimag(int Pimag){
            this.Pimag=Pimag;
        }
    //Get
        public float getPreal(){
            return Preal;
        }
        public int getPimag(){
            return Pimag;
        }
    //Métodos adicionales
        public void Suma(Complejo A, Complejo B){
            this.Preal=A.Preal+B.Preal;
            this.Pimag=A.getPimag()+B.getPimag();
        }
        public void Resta(Complejo A, Complejo B){
            this.Preal=A.Preal-B.Preal;
            this.Pimag=A.getPimag()-B.getPimag();
        }
        
    //ToString        
        public String toString(){
            String S="";
            if (Preal>0)
                S=S+'+';
            S=S+Preal;
            if (Pimag>0)
                S=S+'+';
            S=S+Pimag+'i';
            return S;
        }
        
    public static void main(String[] args) {
        Complejo A=new Complejo();
        A.setPreal(2);
        A.setPimag(5);
        Complejo B=new Complejo(4,-2);
        System.out.println(A);
        System.out.println(B);
        Complejo C=new Complejo();
        C.Suma(A, B);
        System.out.println(C);
        Complejo D=new Complejo();
        D.Resta(A, B);
        System.out.println(D);
    }
}
