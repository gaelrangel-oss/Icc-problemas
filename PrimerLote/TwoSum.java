package Lotes.PrimerLote;
import java.util.Scanner;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        int[] listaF = new int[2];

for (int i = 0; i < nums.length; i++) {
    int resultado = 0;
 for (int k = i + 1; k < nums.length; k++) {

resultado = nums[i] + nums[k];
if (resultado == target) {
        listaF[0] = i;
        listaF[1] = k;
        return listaF;


}

      }



 }

return listaF;


    }

  public static void main(String[] args) {
  Scanner teclado = new Scanner(System.in);
  System.out.println("Ingrese el tamaño del arreglo:");
   int tamaño = teclado.nextInt();

  int[] nums = new int[tamaño];


  System.out.println("Ingrese los elementos del arreglo:");
  for (int i = 0; i < tamaño; i++) {
            nums[i] = teclado.nextInt();
        }

  System.out.println("Ingrese el numero objetivo (target):");
  int target = teclado.nextInt();
 TwoSum prueba = new TwoSum();
  int[] indices = prueba.twoSum(nums, target);

    System.out.println("Las posiciones son: [" + indices[0] + ", " + indices[1] + "]");
    }
}