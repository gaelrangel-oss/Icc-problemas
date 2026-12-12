import java.util.Scanner;

class Solution {
    public int romanToInt(String s) {
        int fin = 0;

        for (int i = 0; i < s.length(); i++) {
         char uno = s.charAt(i);
         char dos = ' ';

if (i + 1 < s.length()) {
                dos = s.charAt(i + 1);
            }

  int Nuno = 0;
  switch (uno) {
  case 'I': Nuno = 1; break;
case 'V': Nuno = 5; break;
case 'X': Nuno = 10; break;
case 'L': Nuno = 50; break;
case 'C': Nuno = 100; break;
case 'D': Nuno = 500; break;
case 'M': Nuno = 1000; break;
  }

int Ndos = 0;


 switch (dos) {
case 'I': Ndos = 1; break;
case 'V': Ndos = 5; break;
case 'X': Ndos = 10; break;
case 'L': Ndos = 50; break;
case 'C': Ndos = 100; break;
case 'D': Ndos = 500; break;
case 'M': Ndos = 1000; break;


}
if (uno == dos) {

    fin = fin + Nuno;
    }
if (uno != dos) {
    if (Nuno > Ndos) {

        fin = fin + Nuno;
    }

      if (Nuno < Ndos) {
        fin = fin - Nuno;
}
            }
        }

return fin;
    }

    public static void main(String[] args) {
  Scanner teclado = new Scanner(System.in);

System.out.println("Ingrese el numero:");
String romano = teclado.nextLine();

Solution prueba = new Solution();
int resultado = prueba.romanToInt(romano);

System.out.println("El numero final es: " + resultado);
    }
}