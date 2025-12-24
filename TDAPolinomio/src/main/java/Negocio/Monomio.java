/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Negocio;

/**
 *
 * @author PC
 */
/*
Ej:-2x^3
Una vez comprendido el funcionamiento de los TDAs, desarrollamos
nuestra clase Monomio.
Dato extra: La 'x' es un atriuto que se mantiene constante,
por lo que se le agrega en el ToString.
Dato extra: Al igual que en TDAFraccion el signo es un atributo
pero va ligado(casado) al coeficiente.
*/
public class Monomio {
//Atributos    
    int coef;
    int exp;    
//Constructor
    //Constructor sin parámetros de entrada
    public Monomio(){
       coef=0;
       exp=0;
    }
    //Constructor con parámetros de entrada
    public Monomio(char signo,int coef,char sigExp,int exp){
        if (sigExp=='+'){
            this.exp=Math.abs(exp);
        }else{
            if (sigExp=='-'){
                this.exp=-Math.abs(exp);
            }else{
                System.out.println("Error de signo");
            }
        }
    
        if (signo=='+'){
            this.coef=Math.abs(coef);
        }else{
            if (signo=='-'){
                this.coef=-Math.abs(coef);
            }else{
                System.out.println("Error de signo");
            }
        }       
    }
    
//Set
    
    public void setCoeficiente(int coef){
        if (coef!=0){
            if (this.coef>=0){
                this.coef=Math.abs(coef);
            }else{
                this.coef=-Math.abs(coef);
            }
        }else{
            System.out.println("El coeficiente no debe ser cero");
            System.exit(1);
        }
    }
    
    public void setExponente(int exp){
        if (this.exp>=0){
            this.exp=Math.abs(exp);
        }else{
            this.exp=-Math.abs(exp);
        }
    }
    
    public void setSigno(char signo){
        if (signo=='+'){
            coef=Math.abs(coef);
        }else{
            coef=-Math.abs(coef);
        }
    }
    
    public void setSigExp(char sigExp){
        if (sigExp=='+'){
            exp=Math.abs(exp);
        }else{
            exp=-Math.abs(exp);
        }
    }

//Get
    public int getCoeficiente(){
        return Math.abs(coef);
    }
    
    public int getExponente(){
        return Math.abs(exp);
    }
    
    public char getSigno(){
        char x;
        if (coef>0){
            x='+';
        }else{
            x='-';
        }
        return x;
    }
    
    public char getSigExp(){
        char x;
        if (exp>0){
              x='+';
        }else{
            x='-';
        }
        return x;
    }
    
//Métodos adicionales
    public int Evaluar(int x){
        int valor;
        if (x!=0){
            valor=(int)(coef*Math.pow(x, exp));
        }else{
            valor=0;
        }
        return valor;
    }
    
    public void Sumar(Monomio A, Monomio B){
        if (A.getExponente()==B.getExponente()){
            coef=A.getCoeficiente()+B.getCoeficiente();
            exp=A.getExponente();
        }
    }
    
    public void Restar(Monomio A, Monomio B){
        if (A.getExponente()==B.getExponente()){
            coef=A.getCoeficiente()-B.getCoeficiente();
            exp=A.getExponente()+B.getExponente();
        }
    }
    
    public void Multiplicar(Monomio A, Monomio B){
        coef=A.getCoeficiente()*B.getCoeficiente();
        exp=A.getExponente()+B.getExponente();
    }
    
    public void Dividir(Monomio A, Monomio B){
        if (A.exp>=B.exp){
            coef=A.coef/B.coef;
            exp=A.exp-B.exp;
        }else{
            System.out.println("No se puede ejecutar la división");
        }
    }
    
    public void Derivar(){
        if (exp==0){
            coef=0;
            exp=1;
        }else{
            coef=coef*exp;
            exp=exp-1;
        }
    }
    
    public void Integrar(){
        if (exp==0){
            coef=0;
            exp=1;
        }else{
            exp=exp+1;
            coef=coef/exp;
        }        
    }
    
//ToString  
       
    
    @Override
    public String toString() {
           String S="";
        if (coef==0){
            S="";
        }else if (exp==0){
            S=S+getSigno()+Math.abs(coef);
        }else if (exp==1){
            S=S+getSigno()+Math.abs(coef)+"x";
        }else if (exp>2){
            S=S+getSigno()+Math.abs(coef)+"x^"+Math.abs(exp);
        }else if (exp<0){
            S=S+getSigno()+Math.abs(coef)+"x^"+getSigExp()+Math.abs(exp);
        }
        return S;             
    }

    public static void main(String[] args) {
        Monomio M= new Monomio();
      
        M.setCoeficiente(10);
        M.setSigno('+');
        M.setExponente(5);
        M.setSigExp('-');
        
        
        Monomio N= new Monomio('-',4,'-',3);
        Monomio O= new Monomio('+',0,'-',9);
        System.out.println(M.toString());
        System.out.println(N.toString());
        System.out.println(O.toString());
    }
}
