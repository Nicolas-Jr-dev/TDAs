/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Negocio;
import Negocio.Monomio;
/**
 *
 * @author PC
 */
/*
Ej:-2x^3+x^2-2x+3
Tal como se puede observar, un polinomio,
tiene ciertos comportamientos, como el de
estar ordenado de forma decendente por los
exponentes de los Monomios.

Un conjunto de Monomios, hace un polinomio,
utilizaremos una técnica llamada COMPOSICIÓN.
En programación orientada a objetos, cuando
una clase contiene objetos de otra clase,
decimos que está usando composición.

Dato extra: Repasar TDAConjunto y TDAFraccion
para comprender de mejor manera el funcionamiento.
*/

public class Polinomio {
    
//Atributos
    Monomio P[];
    int dim;
    
//Constructor
      
    //Constructor sin parámetros de entrada
    public Polinomio(){
        this.P= new Monomio[10];
        this.dim=-1;
    }
    //Constructor con parámetros de entrada
    public Polinomio(int cant){
        dim=-1;
        P=new Monomio[cant];
        for (int i=0; i<cant; i++){
            P[i]=new Monomio('+',0,'+',0);
        }
    }
    
//Setters
    public void Insertar(Monomio A) {
        if (vacia()){
            dim++;
            P[dim]=A;
        }else{
            int aux=0;
            
            while ((aux<=dim) && (A.exp<P[aux].exp)) {
                aux++;
            }
            if (aux<=dim) {
                if (P[aux].exp!=A.exp) {
                    Redimensionar();
                    for (int i=dim; i>=aux; i--) {
                        P[i+1]=P[i];
                    }
                    P[aux]=A;
                    dim++;
                }else{
                    int suma=(int) (A.coef+P[aux].coef);
                    if (suma!=0){
                        P[aux].coef=suma;
                    }else{
                        for (int j=aux; j<dim; j++) {
                            P[j]=P[j+1];
                        }
                        dim--;
                    }
                } 
            }else{
                Redimensionar();
                dim++;
                P[dim]=A;
            }
        }
    }
        
    private void Redimensionar() {
        if (P.length-1==dim){
            Monomio Copia[]=new Monomio[P.length];
            System.arraycopy(P, 0, Copia, 0, P.length);
            P = new Monomio[P.length+10];
            System.arraycopy(Copia, 0, P, 0, Copia.length);
        }
    }

    public void Eliminar(int grado){
        if (existeGrado(grado)){
            int p=posGrado(grado);
            if (p==dim){
                dim--;
            }else{
                for (int i=p; i<=dim; i--){
                    P[i]=P[i+1];
                }
                dim--;
            }
        }
    }
    
//Getters   
   
    public Monomio getMonomio(int Exp) {
        int i=0;
        while (P[i].exp!=Exp) {
            i++;
        }
        return P[i];
    }
    
    public double Evaluar(int x){
        double suma=0;
        for (int i=0; i<=dim; i++){
            suma=(suma+P[i].coef*Math.pow(x,P[i].exp));
        }
        return suma;
    }
      
    private boolean vacia() {
        return (dim==-1);
    }
    
    private int posGrado(int x){
        int i=0;
        while (P[i].exp!=x && i<dim){
          i++;
        }
        if (P[i].exp==x){
            return i;
        }else{
            return -1;
        }
    }
    
    public boolean existeGrado(int grado){
        return (posGrado(grado)!=-1);
    }

//Métodos extras   
    public void Sumar(Polinomio A, Polinomio B){
        for (int i=0; i<=A.dim; i++){
            this.Insertar(A.P[i]);
        }
        for (int i=0; i<=B.dim; i++){
            this.Insertar(B.P[i]);
        }
    }
    
    public void Restar(Polinomio A, Polinomio B){
        Polinomio aux = new Polinomio();
        for (int i = 0; i <= B.dim; i++){
            aux.Insertar(B.P[i]);
            aux.P[i].coef=-aux.P[i].coef;
        }
        this.Sumar(A, aux);
    }
        
    public void Multiplicar(Polinomio A, Polinomio B){                                                            
        Monomio M=new Monomio();
        for (int i=0; i<=A.dim; i++){ 
            for (int j=0; j<=B.dim; j++){
                M.coef= A.P[i].coef* B.P[j].coef;
                M.exp= A.P[i].exp+ B.P[j].exp;
                this.Insertar(M);
            }
        }
    }
    
    public void DerivarP(){
        for (int i=0; i<=dim; i++){
            P[i].Derivar();
        } 
    }
    
    public void IntegrarP(){
        for (int i=0; i<=dim; i++) {
            P[i].Integrar();           
        }
    } 
    
//ToString 
    @Override
    public String toString() {
        String S="";
        for (int i=0; i<=dim; i++) {
            S = S+P[i];
        }
        return S;
    }
    
    public static void main(String[] args) {
        Polinomio X = new Polinomio();
        
        Monomio A = new Monomio('-', 10,'-', 5);    
        X.Insertar(A);
        
        Monomio B = new Monomio();
        B.setSigno('-');
        B.setCoeficiente(4);
        B.setExponente(3);  
        B.setSigExp('+');
        X.Insertar(B);        
        System.out.println(X.toString());
        
        X.DerivarP();
        System.out.println(X);
        
        X.IntegrarP();
        System.out.println(X);
        
        Monomio C = new Monomio('-', 10,'-', 0);  
        X.Insertar(C);
        System.out.println(X);
    }
          
}
