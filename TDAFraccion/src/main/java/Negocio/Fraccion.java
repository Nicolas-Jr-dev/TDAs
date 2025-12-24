/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Negocio;

/**
 *
 * @author PC
 */
/*
Ej:-2/3
Habiendo aplicado los conocimientos del TDANumero,
comprenderemos de mejor manera nuestro TDAFraccion.
Dato extra: El signo es un atributo, pero no se lo declara
porque va ligado al atributo valor ej:-2, el signo es '-'.
*/

public class Fraccion {
//Atributos
    int nume;
    int deno;
//Constructor
    public Fraccion(){
        deno=4;
        nume=-2;
    }
    public Fraccion(int num, int den, char signo){
        deno=Math.abs(den);
        if (signo=='+'){
            nume=Math.abs(num);
        }else{
            nume=-Math.abs(num);
        }
    }   
//Setters
    public void setNume(int num){
        if (nume>=0){
            nume=num;
        }else{
            nume=-num;
        }
    }
    public void setDeno(int den){
        deno=den;
    }
    public void setSigno(char signo){
        if (signo=='+'){
            nume=Math.abs(nume);
        }else{
            nume=-Math.abs(nume);
        }
    }
//Getters
    public int getNume(){
        return Math.abs(nume);
    }
    public int getDeno(){
        return deno;
    }
    public char getSigno(){
        if (nume>=0){
            return '+';
        }else{
            return '-';
        }
    }
 
//Metodos extras
    //Suma
    public void Sumar(Fraccion A, Fraccion B){
        deno=A.getDeno()*B.getDeno();
        nume=(A.nume*B.getDeno())+(A.getDeno()*B.nume);
        Simplificar();
    }
    
    //Resta
    public void Restar(Fraccion A, Fraccion B){
        deno=A.getDeno()*B.getDeno();
        nume=(A.nume*B.getDeno())-(A.getDeno()*B.nume);
        Simplificar();
    }
    
    //Multiplicacion
    public void Multiplicar(Fraccion A, Fraccion B){
        deno=A.getDeno()*B.getDeno();
        nume=A.nume*B.nume;
        Simplificar();
    }
    
    //Division
    public void Division(Fraccion A, Fraccion B){       
        nume=A.nume*B.deno;
        deno=A.deno*B.nume;
        if (deno<0){
            nume=nume*-1;
            deno=Math.abs(deno);
        }
        Simplificar();
    }
    
    //Simplificar
    public void Simplificar(){
        int x=MCD();
        nume=nume/x;
        deno=deno/x;
    } 
    
    //Máximo común divisor
    public int MCD(){
        int u=Math.abs(nume);
        int v=Math.abs(deno);
        if (v==0){
            return u;
        }else{
            int z;
            while(v!=0){
                z=u%v;
                u=v;
                v=z;
            }
            return u;
        }   
    }

//ToString  
    @Override
    public String toString() {
        return  getSigno() + Integer.toString(getNume()) + '/' + Integer.toString(getDeno());
    }
    
    public static void main(String[] args) {
        Fraccion A= new Fraccion();
        System.out.println(A.toString());
        Fraccion B= new Fraccion(5,6,'+');
        System.out.println(B.toString());
        Fraccion C= new Fraccion();
        C.Sumar(A, B);
        System.out.println(C.toString());
    }    
}
