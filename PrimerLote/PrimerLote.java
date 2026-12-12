import java.util.Scanner;
class Solution {

public boolean isPalindrome(boolean x) {
       System.out.println("El numero es palindromo: " + x);
       return x; 
    }
public static void main(String[] args) { 


Scanner teclado = new  Scanner(System.in);
boolean palindromo=true;
char letra;
char letrarev;
String  ingreso;

System.out.println("Ingrese numero a evaluar");
ingreso=teclado.nextLine();

int largo=String.valueOf(ingreso).length();
for (int i=0; i<String.valueOf(ingreso).length();i++){
letra=String.valueOf(ingreso).charAt(i);
letrarev=String.valueOf(ingreso).charAt(largo-1);
if(letra==letrarev){
    largo=largo-1;
    continue;
}
palindromo=false;
break;
}

Solution prueba = new Solution();
 
prueba.isPalindrome(palindromo);


}


   

}
