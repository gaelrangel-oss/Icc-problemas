1 Two sum. 

En este problema basicamente uso un doble for para ir recorriendo el arreglo, el primero se queda en un numero mientras el otro recorre todo el arreglo, para asi poder probar todas las combinaciones, y con el if solo el resultado cuando ambos numeros dan de resultado target


class Solution {

    public int[] twoSum(int[] nums, int target) {
      int[] listaF=new int [2];
for (int i=0;i<nums.length;i++){
   int resultado=0;
   for (int k=i+1;k<nums.length;k++){
   resultado=nums[i]+nums[k];
if (resultado==target){
   listaF[0]=i;
listaF[1]=k;
return listaF;
}
   }
}

return listaF;
    }
}
9. Palindrome Number

Aqui primeramente vuelvo el numero una cadena de caracteres, y con un for reviso ambos lados de la cadena, asi si es palindromo se comparara con su espejo hasta completar el largo total, en caso de no serlo simplemente llega a el return false
class Solution {
    public boolean isPalindrome(int x) {
        boolean palindromo = true;
        char letra;
        char letrarev;
        String ingreso;

        ingreso = String.valueOf(x);

        int largo = String.valueOf(ingreso).length();
        for (int i = 0; i < String.valueOf(ingreso).length(); i++) {
            letra = String.valueOf(ingreso).charAt(i);
            letrarev = String.valueOf(ingreso).charAt(largo - 1);
            if (letra == letrarev) {
                largo = largo - 1;
                continue;
            }
            palindromo = false;
            break;
        }

        return palindromo;
    }
}
13. Roman to Integer

Aqui uso un for que recorre todo el areglo, y guarda las cada caracter de dos en dos, un (if que evita que el indice supere la longitud del arreglo), dos swich para leer cada caracter y convertirlo a su valor numerico, e ifs que imitan las reglas de los romanos, si el numero anterior es menor o mayor al siguiente se suma o resta
class Solution {
    public int romanToInt(String s) {

        int fin=0;

        for (int i = 0; i < s.length(); i++){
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

if (uno==dos){
fin=fin+Nuno;}
if (uno != dos){


    if(Nuno>Ndos){ 
fin=fin+Nuno;
    } 
    if(Nuno<Ndos){
fin=fin-Nuno;
    }
    }


        }
        return  fin;
    }
}
14 Longest Common Prefix

Aqui uso un doble for para recorrer todo el arreglo,el primero recorre toda la primera palabra, y el segundo todo el arreglo letra por letra(calro, saltandose la primera palabra),y su unica funcion es descartar cualquier diferencia con la primera palabra, si no hay forma comun con todas las letras de la primera palabra (eso en el primer for) 
class Solution {
    public String longestCommonPrefix(String[] strs) {
        String comun="";
        for (int i = 0; i < strs[0].length(); i++){
            char letra=strs[0].charAt(i);
for (int g = 1; g < strs.length; g++){
  
        if (i >= strs[g].length() || strs[g].charAt(i) != letra){
return comun;
        }
        }
        comun=comun+letra;
    }
    return comun;
    }
}
20. Valid Parentheses

Aqui uso una pila y un for que recorre todo el areglo, guardo cada parentesis que abre en la pila, y avanzo, hasta llegar al caso en el que se cierran, como pila saca el ultimo que entro primero deberia de sacar los parentesis en orden (si es valido), y los ifs se aseguran de eso, en caso de que salga otro parentesis que abra o en todo caso uno que sea diferente regresa falso
class Solution {
    public boolean isValid(String s) {
        Stack<Character> pila = new Stack<>();
        for (int i=0; i<s.length();i++){

char letra=s.charAt(i);
if (letra == '(' || letra == '[' || letra == '{') {

    pila.push(letra);


        }
        else{
if (pila.isEmpty()){
    return false;
}
        
        char ultimo = pila.pop();
        if (letra == ')' && ultimo != '(') {
            return false;
    }
    if (letra == ']' && ultimo != '[') {
            return false;
    }
    if (letra == '}' && ultimo != '{') {
            return false;
    }
}
    }
return pila.isEmpty();
    }
    
}

21. Merge Two Sorted Lists

Aqui creo un nodo inicial, y un puntero que siempre apunta a lo ultimo que se inserto, checo que nada sea null, y en caso de que no comparo los valores de lisata 1 y 2 (con val1 y val2), creo listonode para meterle el valor mas pequeño (usando los ifs), y en caso de ser iguales meto ambos y ya los dos fors solo vacian la lista que haya quedado mas larga
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode nuevaLista = new ListNode(0);
        ListNode fin = nuevaLista;
        for (; list1 != null && list2 != null; ) {
            int val1 = list1.val; 
            int val2 = list2.val; 

            if (val1 < val2) {
                fin.next = new ListNode(val1); 
                fin = fin.next;             
                list1 = list1.next;         
            } else if (val2 < val1) {
                fin.next = new ListNode(val2);
                fin = fin.next;
                list2 = list2.next;        
            } else {
        
                fin.next = new ListNode(val1);
                fin = fin.next;
                fin.next = new ListNode(val2);
                fin = fin.next;
                list1 = list1.next;
                list2 = list2.next;
            }
        }

        for (; list1 != null; list1 = list1.next) {
            fin.next = new ListNode(list1.val);
            fin = fin.next;
        }

        for (; list2 != null; list2 = list2.next) {
            fin.next = new ListNode(list2.val);
            fin = fin.next;
        }

        return nuevaLista.next;
    }
}
27 Remove Element

Basicamente para eliminar los repetidos uso un doble for y un contador, el contador se inicia con la longotud de nums, y cada que se encuentra un numero a eliminar se le resta en uno, mientras que para eliminar mas apariciones de val uso el segundo for y el if, basicamente si el actual y el siguiene se repiten se mete en un for que hace que si dos son iguales el siguiente pasa a ser el actual, solo que si el siguiente tambien se es de los que se quiere eliminar se usa d--, que solo repite lo mismo para que no saltarse ninguno
class Solution {
    public int removeElement(int[] nums, int val) {
        
int k=nums.length;

for (int d=0;d<k;d++){

    if (val==nums[d]){
        
        for (int i=d; i<nums.length-1;i++){
nums[i]=nums[i+1];
        }
        k--;
        d--;
    }


}
return k;
    }
}

66 Plus One

Este es sencillo, basicamente con el for recorro el areglo numero por numero, si ninguno es nueve solo le sumo uno y uso un return, si hay un nueve lo vuelvo 0, y le sumo uno al anterior, si tambien es 9 hago lo mismo, pero si resulta que todos eran 9 la primera parte no hace practicamente nada, mientras que la segunda (100% enfocada a eso) crea un areglo de una longitud +1 y le pone un uno al inicio y todo lo demas 0s
class Solution {
    public int[] plusOne(int[] digits) {
      for(int i=digits.length-1;i>=0;i--){
            if(digits[i]!=9){
                digits[i]=digits[i]+1;
                return digits;
            }
            else{
                digits[i]=0;
            }
        }

    int[] extencion=new int[digits.length+1];
    extencion[0]=1;
    for (int y=1;y<extencion.length;y++){
        extencion[y]=0;
    }
        return extencion;


    }
}
67. Add Binary

Aqui simulo lo que seria la suma binaria, con el while pregunto si no que nada pendiente ya sea acarreo o algun numero por recorrer (representado con el tamaño de los arreglos en j y i), los ifs solo guardan datos mientras no se haya acabado el numero, y la verdadera magia ocurre despues, que solo es sumar lo que leimos en los ids para asi usar %2 para volverlo binario y agregarlo al resultado, y tambien /2 respectivamente para el acarreo, y ya solo al resultado le aplico reverse para que salga derecho, ppor que los datos los meto al revez
class Solution {
    public String addBinary(String a, String b) {
StringBuilder resultado = new StringBuilder();
int i = a.length() - 1;
int j = b.length() - 1;
int acarreo = 0;

while (i>=0 || j>=0 || acarreo>0){
int numA=0;
int numB=0;


if (i >= 0) {
char letraA=a.charAt(i);
numA = Character.getNumericValue(letraA);
i--;
}
if (j >= 0) {
char letraB=b.charAt(j);
numB = Character.getNumericValue(letraB);
j--;
}

int sum= numA+numB+acarreo;
int digfin=sum % 2;
acarreo=sum/2;

resultado.append(digfin);
}
resultado.reverse();
return resultado.toString();
}
}
69. Sqrt(x)

Aui primero que nada elimino los casos 1 y 0 con ifs, y luego paso a adivinar la raiz empezando por el while que me asegura que se va recorrer de inicio a fin (while por que inicio y fin van a ir cambiando), luego la mitad se crea sumando inicio y fin por que mitad va a ir cambiando junto con ambos valores, luego pregunto si mitad*mitad es mayor o menor a x, si le falta, entonces podemos descartar todo el inicio hasta mitad, caso contrario descartamos de fin hasta mitad, y asi hasta que ambos coincidan para sacar al ganador, o en el milagroso caso de ser raiz exacta que el primer for saque el resultado 
class Solution {
    public int mySqrt(int x) {
        long fin=x;
      long inicio=0;
double resultado=0;
if (x==1||x==0){
    resultado=x;
    return (int) resultado;
}
else{
while (inicio<=fin){
long mitad=(inicio+fin)/2;

if ((mitad*mitad)==x){
    return (int) mitad;
}
if ((mitad*mitad)<x){
    resultado=mitad;
    inicio=mitad+1;
}
else{
    fin=mitad-1;
}
}
}
return (int) resultado;
}

    
}


70. Climbing Stairs 

Resulta que esto solo es fibonacci definido recursivamente, los casos base son si la es calera tiene 1 o 2 escalones, y basicamente si empieza a tener 3 solo seria la suma de las combinaciones que daban los anteriores, y asi consecutivamente con el numero de escalones, de  ahi la razon de que el for empiece en 3, y basicamente acumule el reultado hasta llegar a la cantidad de escalones totales
class Solution {
    public int climbStairs(int n) {
        if (n==1||n==2){
            return n;
        }
        int[] escalon=new int [n+1];
        escalon[1]=1;
        escalon[2]=2;
        
        for (int i=3;i<=n;i++){
escalon[i]=escalon[i-1]+escalon[i-2];



        }
        return escalon[n];
    }
}
83. Remove Duplicates from Sorted List

Basicamente don el while voy avanzando mientras el nodo actual y el siguiente no sean vacios, de ahi solo igualo el nodo actual con el siguiente del siguiente si este y el que le sigue son iguales, si no solo lo igualo al siguiente ya ya, nada del otro mundo
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode deleteDuplicates(ListNode head) {
    ListNode actual = head;

    while (actual != null && actual.next != null) {
    if (actual.val == actual.next.val) {
     actual.next = actual.next.next;
            } 
    else {
            
                actual = actual.next;
            }
        }

        return head;
    }
}
88 Merge Sorted Array

Aqui solo creo tres punteros, cada uno apuntando al final de cada cadena y al final verdadero de la nums1 (donde van a ir las respuestas valla), un while que hace que se termina cuando alguna de las cadenas termina,los ifs comaparan que es mayor y que es menor, y lo ponen al final de nums1, y el ultimo while vasicamente existe por si todavia faltaron cosaas por leer en nums2, y solo los vacia al inicio de la cadena uno, como ya estan ordenados no hay problema  
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int r=m-1;
        int g=n-1;
        int b=n+m-1;
        while (r>=0&&g>=0){

if(nums1[r]>nums2[g]){
    nums1[b]=nums1[r];
   
    r--;
    b--;
}
else{
    nums1[b]=nums2[g];
    g--;
    
    b--;
}
        }
while (g>=0){
            nums1[b]=nums2[g];
            g--;
            b--;
        }
    }
}
100. Same Tree

Basicamente pregunto dos casos especificos, si tanto q como p llegaron a ser null, y el caso contrario que uno haya llegado antes que otro, o si tien valores distintos
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
if (p == null && q == null) {
return true;
    }

 if (p == null || q == null || p.val != q.val) {
            return false;


}
return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
 }
    }

112. Path Sum

Primeramente pregunto si root es esta vacoi, osea si no encontro hoja valida, despues pregunto si el nodo no tiene hijos, y verifico si lo que falta por sumar es igual a lo que esta en ese nodo y al final solo saco la resta acumulada hasta abajo 
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean hasPathSum(TreeNode root, int targetSum) {
    if (root == null) {
        return false;
          }
        if (root.left == null && root.right == null) {


        return targetSum == root.val;
         }



    int restante = targetSum - root.val;
     return hasPathSum(root.left, restante) || hasPathSum(root.right, restante);
    }
}
118 Triangulo de Pascal

Basicamente uso un doble for que va simukando el crecimiento del triangulo para irlo construyendolo, en los extremos pongo uno, y para los interiores uso el indice j para sumar los de "arriba"
class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangulo = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {
            List<Integer> filaActual = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                  
                    filaActual.add(1);
                } else {
                    List<Integer> filaAnterior = triangulo.get(i - 1);
                    int suma = filaAnterior.get(j - 1) + filaAnterior.get(j);
                    filaActual.add(suma);
                }
            }
            triangulo.add(filaActual);
        }

        return triangulo;
    }
}
119. Pascal's Triangle II

Aqui hago lo mismo que en el anterior, con la diferencia de que ahora solo guardo el valor anterior al actual en vez de guardar todos y al final solo contruyo el resultado final en base a las filas anteriores (cuales se van remplazando por el actual para asi ir avanzando) 
class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> filaAnterior = new ArrayList<>();
        for (int i = 0; i <= rowIndex; i++) {
            List<Integer> filaActual = new ArrayList<>();

            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    filaActual.add(1);
                } else {
                    int suma = filaAnterior.get(j - 1) + filaAnterior.get(j);
                    filaActual.add(suma);
                }
            }

            filaAnterior = filaActual;
        }

        return filaAnterior;
    }
}
125. Valid Palindrome

Primero que nada purifico la cadena, elimino todo lo que no sean los caracteres de la a a la z y del 1 al 9, y ademas quito las mayusculas, ya ya solo divido la cadena en dos mitades, con un doble indice hago que cada caracter se compare con su opuesto del otro lado, y en caso de ser diferentes sale falso
class Solution {
    public boolean isPalindrome(String s) {
s=s.toLowerCase();
s=s.replaceAll("[^a-z0-9]", "");

for (int i=0;i<(s.length())/2;i++){
    char l1=s.charAt(i);
char l2=s.charAt(s.length()-1-i);
if (l1!=l2){
    return false;
}


}
return true;
    }
}
141. Linked List Cycle

Aqui uso dos punteros, uno que va a ir avanzando de 1 en uno y 2 en dos, logicamente si el que va de 2 en dso llega a acabarse la lista primero entonces no habia ciclo, por otro lado, si si lo hay lo retrocedera hasta que ambos queden igualados y por tanto devuelvo true 
/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode uno = head;
        ListNode  dos = head;

    while (dos != null && dos.next != null) {
            uno = uno.next;          
            dos = dos.next.next;   

    if (uno == dos) {  
    return true;
            }
        }

        return false;
    }
}
168. Excel Sheet Column Title

Primero que nada le resto 1 para que los valores empiecen desde 0, luego uso el modulo de 26 para convertirlos en valores de 1-25 que corrspondan con las letras del abecedario, luego solo le sumo el valor de A en ASCII, para que coninsida con la letra en el mismo sistema, y lo meto en el reultado, al final divido entre 26 el residuo, y si quedo algo entonces habia una segunda letra que exedia el valor de 1-25 del primer modulo, y se repite el proceso del while
class Solution {
    public String convertToTitle(int columnNumber) {
String resultado = "";
while (columnNumber > 0) {
            columnNumber--;

int residuo = columnNumber % 26;
char letra = (char) ('A' + residuo);
            resultado = letra + resultado;

            columnNumber = columnNumber / 26;
        }

        return resultado;
}
}

169. Majority Element

Aqui es mas logico el problema, ya que si yo ordeno de menor a mayor ocn el array y me aseguran que el elemento mayoritario siempre sera mas de la mitad, entonces significa que el numero en medio si o si debe de ser el mayoritario, por eso solo ordeno, y luego divido a la mitad (-1 para que coinsida con el arreglo) y regreso ese numero
class Solution {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums);
        int mitad=(nums.length-1)/2;
        return nums[mitad];
    }
}
171. Excel Sheet Column Number

Este es mas cencillo que el anterior, solo leo cada caracter en el for, y con ayuda de el valor de A en ACII solo convierto la letra en numero, (como A en ACII vale 65 al restarle A a cualquier letra de entre A-Z dara la convercion del 0-25, para eso tambien el mas 1, para que quede a 26), y ya el acumulador lo suma y pues acumula hasta que se acaba el for
class Solution {
    public int titleToNumber(String columnTitle) {
        int acumulador =0;
        for (int i=0; i<columnTitle.length();i++){
char letra=columnTitle.charAt(i);
int conversor=letra -'A'+1;
acumulador=acumulador*26+conversor;

        }
        return acumulador;
    }
}
190. Reverse Bits

Primero uso un for que dura los 32 bit que se van a recorrer, pregunta si el ultimo numero es uno, si lo es entonces se le agrega al resultado (despues de recorrelo claro), asi me aseguro de repetar lo 0s que haya, y ya solo lo recorro las 32 veces para pasarlo al lado izquierdo
class Solution {
    public int reverseBits(int n) {
int res = 0;
for (int i = 0; i < 32; i++) {
int bit = 0;
if (n % 2 != 0)
 {
bit = 1;
}
res = (res << 1) + bit;
 n = n >>> 1;
}
        return res;
    }
}
191. Number of 1 Bits

La idea de este ciclo es ir haciendo el proceso para convertir un numero a binario, con la diferencia de que solo voy a gaurdar con un if y res cada vez que sea uno, si no lo es no pasa nada y n se sigue dividiendo entre dos hasta que ya no se pueda 
class Solution {
    public int hammingWeight(int n) {
        int res=0;
        while (n>0){
if (n % 2 != 0){
    res++;
}
n=n/2;
        }
        return res;
    }
}
203. Remove Linked List Elements

Aqui primero que nada creo un nodo nuevo antes del primero, por si el primero es el que quiero borrar y por si se borra la cabeza o todos los nodos siempre poder leer lo que haya, luego hago el proceso que haria con una cadena, veo si el siguiente es el que quiero borrar, si lo es a ese lo igualo al siguiente 
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode removeElements(ListNode head, int val) {
        ListNode fantasma = new ListNode(0);
        fantasma.next = head;

        ListNode actual = fantasma;

    while (actual.next != null) {


    if (actual.next.val == val) {
    actual.next = actual.next.next;
    } else {
    actual = actual.next;
}
        }
        return fantasma.next;
    }
}
205. Isomorphic Strings

Primero que nada saco la "regla"/patron de cada cadena, para ello uso un for que recorre toda la cadena, primero veo que letra es, y luego veo si mi arreglo identificador en la posicion letra esta vacio o no (me apoyo de el valor de la letra en ASCII, por ello identificaro mide 256, todos los caracterres existentes), si esta vacio entonces se le asigna el valor de nombrador, que en el primer caso es uno, y no va a volver a repetir ese numero, aun si se encuentra con la misma letra, una vez nombre la letra con un numero meto ese identificador en el areglo que guarda el resultado, asi cada letra tiene un identificador, aun si se repite la misma letra va a tener el mismo identificador, y ya solo la la segunda parte es un copia y pega de la primera para obtener la regla de la segunda cadena, una vez tengo ambas solo uso un for para saber si son diferentes aun en una sola parte, si lo son regresa falso, si no verdadero
class Solution {
    public boolean isIsomorphic(String s, String t) {
      int[] regla=new int [s.length()];
      int[] identificador=new int[256];
      int nombrador=1;

      for (int i=0;i<s.length();i++){
        char letra=s.charAt(i);
        if (identificador[letra]==0){
identificador[letra]=nombrador;
nombrador++;
        }
        regla[i]=identificador[letra];
      }


int[] regla2=new int [t.length()];
      int[] identificador2=new int[256];
      int nombrador2=1;

      for (int j=0;j<t.length();j++){
        char letra2=t.charAt(j);
        if (identificador2[letra2]==0){
identificador2[letra2]=nombrador2;
nombrador2++;
        }
        regla2[j]=identificador2[letra2];
      }
for (int k=0;k<t.length();k++){
    if (regla[k]!=regla2[k]){return false;}
}
return true;
    }
}
206. Reverse Linked List

Aqui solo uso tres punteros,uno que empieza en null para cerrar el nuevo final, uno que apunta al actual y otro al siguiente, y basicamente los voy recorriendo para ir volteando la direccion de cada nodo, hasta llegar al final, en el que act sera null, por que lo habremos recorrido hasta llevarloa la cabeza 
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode ant = null;
        ListNode act = head;
        while (act != null) {
            ListNode sig = act.next;
            act.next = ant;
            ant = act;
            act = sig;
        }
        return ant;
    }
}
217. Contains Duplicate

Aqui primero que nada ordeno el arreglo de menor a mayor, para que si hay repetidos queden uno al lado de el otro, y uso un for que parte el arreglo a la mitad (no era necesario, pero lo vuelve mas rapido, no?) y en ambos lados buca y su vecino de la izquierda es igual, si lo es inmediatamente sale true, si no entonces sale del for y regresa false 
class Solution {
    public boolean containsDuplicate(int[] nums) {
     
        Arrays.sort(nums);
        
        int j=(nums.length/2)+1;

        for (int i=nums.length/2; i>0;i--){

if ((nums[i]==nums[i-1])||(j < nums.length &&nums[j]==nums[j-1])){
    return true;
}
j++;
        }
        return false;
    }
    
}
219. Contains Duplicate II

primero que nada uso una variable bidimencional para darle un identificador a cada variable que los empareje con su indice, luego ordeno unicamente los renglones, para que asi las columnas mantengan el orden y el indice original, luego solo uso un for y ifs para comparar si son iguales y si ademas su resta es menor o igual a k (al igual que en el anterior esto viendo desde la mitad, y comparando con el vecino de la izquierda)
class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
       int[][] pares = new int[nums.length][2];
        for (int x = 0; x < nums.length; x++) {
            pares[x][0] = nums[x];
            pares[x][1] = x;
        }
        Arrays.sort(pares, (a, b) -> Integer.compare(a[0], b[0]));

        int j = (pares.length / 2) + 1;
        for (int i = pares.length / 2; i > 0; i--) {
            if (pares[i][0] == pares[i - 1][0] && pares[i][1] - pares[i - 1][1] <= k) {
                return true;
            }
            if (j < pares.length && pares[j][0] == pares[j - 1][0] && pares[j][1] - pares[j - 1][1] <= k) {
                return true;
            }
            j++;
        }
        return false;
    }
}
228. Summary Ranges

Aqui simplemente recorro todo el arreglo con un for, y con el while sumo uno a i si el siguiente numero no se sale de el areglo, y si el numero siguiente es mayor al numero actual en uno, para asi cuando sea mayor en diferente proporcion se agrege la flecha y el numero del areglo en esa posicion al resultado, y claro para el caso en el que entre algun numero no consecutivo esta la primera parte del if, si el numero no era consecutivo entonces no entro al while, y por tanto solo saco el mismo numero
class Solution {
    public List<String> summaryRanges(int[] nums) {
       List<String> res = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            int ini = nums[i];
            while (i + 1 < nums.length && nums[i] + 1 == nums[i + 1]) {
                i++;
            }
            if (ini == nums[i]) {
                res.add("" + ini);
            } else {
                res.add(ini + "->" + nums[i]);
            }
        }
        return res;
    }
}
231. Power of Two

Aqui la solucion es sencilla, simplemente inicio preguntando si se ingreso 1(regresa verdadero 2⁰=1) o 0, o menores(regresa falso ninguna potencia de dos es negativa), luego simplemente uso un while que se detiene hasta que el numero dividido entre dos ya no da algo exacto en 0, osea cunado entra un numero que no es potencia va a terminar en algo diferente a uno, o de plano no entra al while, por eso el ultimo if solo pregunta si el numero es uno al final, si lo es entonces si era potencia de dos
class Solution {
    public boolean isPowerOfTwo(int n) {
        if(n==1){return true;}
        if (n<=0){return false;}
        while (n%2==0){
            n=n/2;
        }
        if (n==1){return true;}
        return false;
    }
}
234. Palindrome Linked List

Aqui elproceso es similar al de un arreglo cualquiera, primero hago un conteo de cuantos nodos hay con un while, luego hago un arreglo de ese tamaño, y con ayuda de un for y con el tamaño que ya saque vacio todo al arreglo, asi solo uso otro for que compara ambos extremos y si encuentra algo que no coincida regresa falso
/**

 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public boolean isPalindrome(ListNode head) {
        int tam = 0;
        ListNode actual = head;
        while (actual != null) {
            tam++;
            actual = actual.next;
        }


        int[] valores = new int[tam];
        actual = head;
        for (int i = 0; i < tam; i++) {
            valores[i] = actual.val;
            actual = actual.next;
        }

        int izq = 0;
        int der = tam - 1;
        while (izq < der) {
            if (valores[izq] != valores[der]) {
                return false;
            }
            izq++;
            der--;
        }

        return true;
    }
}
242. Valid Anagram

Aqui esta mas complicado de lo necesario, primeramente si las longitudes no coinciden de ambos arreglos regreso falso, por que entonces no podia ser anagrama, luego hago dos arreglos del tamaño de todos los caracteres en ASCII, y en cada uno leo la cadena correspondiente y voy metiendo un conteo de todos los caracteres que hay, y al final uso otro for para comparar ambos, si uno tiene un conteo que el otro no o una cantidad mayor de algun caracter, entonces no pueden ser anagramas (para este punto todavia no sabia que Arrays podia ordenar cadenas de caracteres, por eso improvice)
class Solution {
    public boolean isAnagram(String s, String t) {
     if (s.length() != t.length()) {
            return false;
        }
        int[] identificador = new int[256];
        int[] identificador2 = new int[256];
        for (int i = 0; i < s.length(); i++) {
            char letra = s.charAt(i);
            identificador[letra]++;
        }
        for (int a = 0; a < t.length(); a++) {
            char l = t.charAt(a);
            identificador2[l]++;
        }
        for (int o = 0; o < 256; o++) {
            if (identificador[o] != identificador2[o]) {
                return false;
            }
        }
        return true;
    }
}
258. Add Digits

Inicialmente hago un cuestionamiento orientado a conocer si el numero en cuestion es 0, ya de que de ser asi el resultado es totalmete trivial. Una vez echo eso continuo mi labor con un while, el cual reinvindica que aquel numero que le llegue sea estrictamente mayor o igual a 10, amparando que cuando el numero llegue a algo menor la serie termine. Dentro del mismo inicializamos un acumulador, que sera el responsable de llevar el producto final, por otro lado el while que le procede tiene la importante lavor de ir descomponiendo el numero en constituyentes mas pequeños, usando %10, para unicamente tomar el numero zaguero e ir particionando el numero hasta que el while culmine su labor. De esa manera resgresa al while anterior que repetira el proceso en caso de que el resultado aun no sea lo bastante infimo.
class Solution {
    public int addDigits(int num) {
       if (num==0){return num;}

       while (num>=10){
int suma=0;
while (num>0){
int digito=num%10;
suma= suma+digito;
num=num/10;
}
num=suma;
       }
return num;
       }
     
    }
 

263. Ugly Number

Sabed, vuesa merced, que para dar solución a este ingenio del Número Feo me valgo de una treta de aritmética ya probada. Primeramente, si el guarismo que se nos entrega fuese la nada o aún menor que ella, dáse por falso sin más dilación; y si fuese la unidad misma, tiénese por verdadero al punto.

De otro modo, dispongo tres ruedas de repetición para desmenuzar el número: pártolo primeramente por mitades tantas veces como sea menester sin que sobre resto; luego hágolo por tercias, y a la postre por quintas partes. Si tras todas estas particiones el guarismo queda reducido a la pura unidad, es señal cierta de que no lo componen otros factores primos sino el dos, el tres y el cinco. Mas si al cabo restare un número mayor que uno, sabed que encierra otros divisores ocultos y, por ende, no es de la estirpe que buscamos.

Traduccion:
Aqui reutilizo la logica de encontrar numero de factores de 2, basicamente uso 3 whiles que descomponen cada numero, primero dividiendolo por 2, luego por 3 y por ultimo por 5, si al final de todo eso el reultado es 1, es que en efecto es factor de esos numeros, en caso contrario habra quedado un residuo mayor, y porsupuesto hago un parr de preuntas iniciales en caso de que ingresen 0 o 1 o negativos
class Solution {
    public boolean isUgly(int n) {
if (n<=0){return false;}
if (n==1){return  true;}
while (n%2==0){
            n=n/2;
        }
        while (n%3==0){
   
        
         n=n/3;
}
while (n%5==0){
   

 n=n/5;
}
if (n==1){return true;}
return false;
    }
}
268. Missing Number

Aqui hago uso de la primer formula desarrolada por el principe de las matematicas ((n(n+1)/2)) para sumar todos los numeros tomando unicamente el inicial y el ultimo entonces su resultado deberia de ser la suma correcta, y luego con un for sumo uno por uno cada elemento de el arreglo para tener la suma con el numero faltante, al final solo los resro, y el resultado es la diferencia entre ambas, osea lo que me estan pidiendo
class Solution {
    public int missingNumber(int[] nums) {
     
        int tam=nums.length;
        int sumor=0;
        int sum=(tam*(tam+1))/2;
        for (int i=0;i<tam;i++){
          int  num=nums[i];
            sumor=num+sumor;
        }
        if (sum!=sumor){int res=(sum-sumor);
        
        return res;
        }
        return 0;
    }
}
278. First Bad Version 

Aqui reutilizo algo que ya habia echo, uso dos punteros que simula el inicio y el  fin de donde se va a buscar, van partiendo el arreglo hasta encontrar el correcto, si no encontro nada en la mitad, entonces descarta desde inicio hasta la mitad volviendo inicio = a la mitad +1, en el caso contrario fin se vuelve mitad, y asi consecutivamente 
/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
int mitad=0;
    int inicio=1;
    int fin=n;
    while(inicio<fin){
        mitad=inicio+(fin-mitad)/2;
        if (isBadVersion(mitad)==false){
            inicio=mitad+1;
        }
        else{
            fin=mitad;
        }
    }
    return inicio;
    }
}
283. Move Zeroes

Aqui hago algo que me gusto y volvere a usar, cuento los 0s con un for que lee los caracters, y en cada ronda hago que si el caracter leido no es un cero entonces se recorre hacia a tras la misma cantidad de ceros que se hayan contado, basicamente va remplazando los ceros recorriendo los caracteres, pero como esto no borra los duplicados, si no que solo remplaza 0s al final relleno todo con los 0s que conte al final, para eliminar los duplicados  
class Solution {
    public void moveZeroes(int[] nums) {
        int s=0;
        for (int i=0; i<nums.length;i++){

            int caracter=nums[i];
            if(caracter==0){
s++;

            }
            else{nums[i-s]=caracter;}
        }
        while(s!=0){
            nums[nums.length-s]=0;
            s--;
        }
    }
}
349 Intersección de 2 Arreglos

Como mencione aqui utilizo el mismo metodo para eliminar los repetidos, con la diferencia de que primero los ordeno, una vez que ya queda pura la cadena guardo su nuevo tamaño por que al eliminar repetidos quedan espacios vacios (copio y pego esto para el segundo arreglo) y ya al final solo veo si son iguales y hago que avancen si uno es mayor o menor que el otro, aprovechando que estan ordenados (a lo mejor esta demas decir que esto es por que pueden tener los mismos elementos en diferentes posiciones con valores mas altos)
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
    Arrays.sort(nums1);
        Arrays.sort(nums2);
        int[] sol = new int[1000];
        int repetidos = 0;
        for (int i = 0; i < nums1.length; i++) {
            int num = nums1[i];
            if (i + 1 < nums1.length && nums1[i] == nums1[i + 1]) {
                repetidos++;
            } else {
                nums1[i - repetidos] = num;
            }
        }
        int tam1 = nums1.length - repetidos;
        repetidos = 0;
        for (int j = 0; j < nums2.length; j++) {
            int num = nums2[j];
            if (j + 1 < nums2.length && nums2[j] == nums2[j + 1]) {
                repetidos++;
            } else {
                nums2[j - repetidos] = num;
            }
        }
        int tam2 = nums2.length - repetidos;
        int u = 0;
        int m = 0;
        int k = 0;
        while (u < tam1 && m < tam2) {
            if (nums1[u] == nums2[m]) {
                sol[k] = nums1[u];
                k++;
                u++;
                m++;
            } else if (nums1[u] < nums2[m]) {
                u++;
            } else {
                m++;
            }
        }
        int[] res = new int[k];
        for (int c = 0; c < k; c++) {
            res[c] = sol[c];
        }
        return res;
    }
}
387. First Unique Character in a String

Aqui uso un doble for para buscar caracter por caracter en toda la cadena si hay alguno que no se repita, primero hago que repetida comience en falso y solo si pasa que hay repetida se vuelve true, y esto se repite comparando caracter por caracter, si al final se queda verdadera ignora el ultimo if y sale -1, si no entonces regresa el indice en el que paso
class Solution {
    public int firstUniqChar(String s) {
        for (int i = 0; i <s.length(); i++) {
            char actual = s.charAt(i);
            boolean repetida = false;
            for (int j = 0; j < s.length(); j++) {
                if (i != j && actual == s.charAt(j)) {
                    repetida = true;
                    break;
                }
            }
            if (repetida == false) {
                return i;
            }
        }
        return -1;
    }
}
389. Find the Difference

Aqui es casi lo mismo que con lo que hice con la formula del principe de las matematicas, y es que simplemente me apoyo de los valores de los caracteres en ASCII para en un acumulador sumar todo lode una cadena y luego restar la diferencia para saber cual es el caracter faltante, y ya solo lo regreso
class Solution {
    public char findTheDifference(String s, String t) {
        char caracter=0;
        int sum1=0;
        int sum2=0;

        for (int i=0;i<s.length();i++){
caracter=s.charAt(i);
sum1=sum1+caracter;
        }
        caracter=0;
        for(int j=0;j<t.length();j++){
caracter=t.charAt(j);
sum2=sum2+caracter;
        }
        caracter=0;
        caracter=(char)(sum2-sum1);
    return caracter;
    }
}
392. Is Subsequence

Aqui uso un doble for para recorrer ambos arreglos y comparar sus caracteres, si son iguales entonces meto ese caracter en duplicado, ademas de que rompo el segundo ciclo para no encontrar repetidos, ademas de hacer que la siguiente vuelta empiece desde ahi, para asi al final poder comparar el duplicado con la cadena s
class Solution {
    public boolean isSubsequence(String s, String t) {
char[] duplicado = new char[s.length()];
        int y = 0;
        int inicio = 0;
        boolean res = true;
        for (int i = 0; i < s.length(); i++) {
            for (int j = inicio; j < t.length(); j++) {
                if (s.charAt(i) == t.charAt(j)) {
                    duplicado[y] = s.charAt(i);
                    y++;
                    inicio = j + 1;
                    break;
                }
            }
        }
        for (int k = 0; k < s.length(); k++) {
            if (duplicado[k] != s.charAt(k)) {
                res = false;
            }
        }
        return res;
}
}
401. Binary Watch

Para este problema uso 4 cilcos, los primeros dos basicamente recorren minuto por minuto y hora por hora, para conseguir armar todas las conbinaciones posibles, y los while de adentro hacen el mismo proceso para convertir un numero en binario (tanto con hora como con minutos[h,m]) pero en vez de construir el binario solo cuentan los unos, asi al final solo pregunto si el conteo de esos unos es el mismo que el de focos encendidos (por que cada foco prendido en binario es 1 ), y ya el segundo if hace que minutos de un digito tengan el 0, antes de ellos, y ya si pasa esto lo mete al resultado y repite
class Solution {
    public List<String> readBinaryWatch(int turnedOn) {
        List<String> resultado = new ArrayList<>();
        for (int h = 0; h < 12; h++) {
            for (int m = 0; m < 60; m++) {
                int unos = 0;
                int copiahora = h;
                while (copiahora > 0) {
                    if (copiahora % 2 != 0) {
                        unos++;
                    }
                    copiahora = copiahora / 2;
                }
                int copiaminuto = m;
                while (copiaminuto > 0) {
                    if (copiaminuto % 2 != 0) {
                        unos++;
                    }
                    copiaminuto = copiaminuto / 2;
                }
                if (unos == turnedOn) {
                    if (m < 10) {
                        resultado.add(h + ":0" + m);
                    } else {
                        resultado.add(h + ":" + m);
                    }
                }
            }
        }
        return resultado;
    }
}
405. Convert a Number to Hexadecimal

Primero que nada preunto si es 0, para regresarlo indmediatamente, o si es menor a 0, para lo cual podria convertirlo a positivo con complemento a 2, o tambien sumarle la maxima cantidad de conbinaciones que puede tener un int, para asi volverlo positivo para mas facil (y long y L para que no se valla a desbordar), y luego hago el proceso que haria con vinario (usando modulo 16 para residuos y /16 para la reduccion), con la diferencia que uso el residuo como identificador de una variable que guarda los caracteres de los numeros en exadecimal,y ya repito el proceso concatenando los resultados 
class Solution {
    public String toHex(int num) {
        if (num == 0) {
            return "0";
        }
        long valor = num;
        if (valor < 0) {
            valor = valor + 4294967296L;
        }
        String hex = "0123456789abcdef";
        String resultado = "";
        while (valor > 0) {
            int residuo = (int) (valor % 16);
            char letra = hex.charAt(residuo);
            resultado = letra + resultado;
            valor = valor / 16;
        }
        return resultado;
    }
}
409. Longest Palindrome

Aqui la logica e ssimilar a lo que hice en otro problema, que basicamente con un reviso todos los caracteres, y voy contando cuanta de cada letra sale, y al final veo se es multiplo exacto de dos o no, por que para hacer un palindromo se necesita una cantidad par de letras, asi voy determinando la longitus maxima del arreglo 
class Solution {
    public int longestPalindrome(String s) {
        int[] conteo = new int[128];
        for (int i = 0; i < s.length(); i++) {
            char letra = s.charAt(i);
            conteo[letra]++;
        }
        int longitud = 0;
        boolean hayimpar = false;
        for (int j = 0; j < 128; j++) {
            int cantidad = conteo[j];
            longitud = longitud + (cantidad / 2) * 2;
            if (cantidad % 2 != 0) {
                hayimpar = true;
            }
        }
        if (hayimpar) {
            longitud++;
        }
        return longitud;
    }
}
412. Fizz Buzz

Aqui la solucion es sencilla basicamente uso un for que siempre pregunta si es divicible por 3 y 5, o 3 o 5, para agregar Fizz o Buzz, y en caso de que ninguno solo se agrega el numero tal cual (convirtiendolo a string claro)
class Solution {
    public List<String> fizzBuzz(int n) {
        String [] res=new String[n];
        for (int i=1;i<=n;i++){
if (i % 3 == 0 && i % 5 == 0){
    res[i-1] ="FizzBuzz";}
    

else if (i%3==0){res[i-1]="Fizz";}
else if (i%5==0){res[i-1]="Buzz";}
else{res[i - 1] = String.valueOf(i);}
        }
    return Arrays.asList(res);
    }

    }

414 El tercer numero maximo

Este es de los mas sencillos, la logica esta en que ordeno el arrelgo de menor a mayor, luego con un metodo que ya habia usado antes elimino los repetidos (cada que hya un repetido lo cuento y cuando no encuentro un repetido lo regreso la cantidad de repetidos que encontre, para irlos recorriendo) luego solo le resto repetidos a el.length del arreglo, y al final solo pregunto si el tamaño es menor a tres regreo el numero mas grande por que solo tiene 2 elementos, en caso de que no resto 3 a la longitud, para obtener el tercer numero mas grande
class Solution {
    public int thirdMax(int[] nums) {
        Arrays.sort(nums);
        int repetidos = 0;
for (int i = 0; i < nums.length; i++) {
if (i + 1 < nums.length && nums[i] == nums[i + 1]) {
repetidos++;
} else {
nums[i - repetidos] = nums[i];
}
}
int tam = nums.length - repetidos;


if(tam<3){return nums[tam - 1];
}
return nums[tam-3];

    }
}
415. Add Strings

Aqui es igual a la suma binaria manual, uso un while mientras quede un numero por leer o un acarreo pendiente, leo el ultimo numero y lo convierto a su valor numerico (de ambos) los sumo y le plico modulo 10 para que menores a 10 se queden igual y igual o mayores que queden con un digito, mientras el acarreo si es suma/10 para guardar ese sobrante para llevarlo a laa siguiente suma, y ya cada resultando lo meto en el string builder, y al igual que pasa con los binarios queda al revez y le aplico un reverse al final para que quede bien 
class Solution {
    public String addStrings(String num1, String num2) {
  StringBuilder resultado = new StringBuilder();
        int i = num1.length() - 1;
        int j = num2.length() - 1;
        int acarreo = 0;
        while (i >= 0 || j >= 0 || acarreo > 0) {
            int digito1 = 0;
            int digito2 = 0;
            if (i >= 0) {
                char letra1 = num1.charAt(i);
                digito1 = Character.getNumericValue(letra1);
                i--;
            }
            if (j >= 0) {
                char letra2 = num2.charAt(j);
                digito2 = Character.getNumericValue(letra2);
                j--;
            }
            int suma = digito1 + digito2 + acarreo;
            int digfin = suma % 10;
            acarreo = suma / 10;
            resultado.append(digfin);
        }
        return resultado.reverse().toString();
    }
}
485 Max Consecutive Ones

Aqui es sencillo, basicamente leo toda la cadena, cuento cada uno, y en caso de encontrar un 0 guardo el conteo en mayor si esta vacio, y si no en menor, y reinicio el contador de los unos, luego si ambos ya tienen algo guardado los compara el mayor se queda en la etiqueta mayor, y el menor se reinicia, asi alcanzo a comparar todos los grupos de unos y ya el if final es para el ultimo caso, ya que ya no habria 0 que guarde en menor por tanto se compara con el ultimo conteo de unos (cabe aclarar que por eso esta afuera del if)
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
       int menor=0;
        int mayor=0;
        int unos=0;
        for (int i=0;i<nums.length;i++){
            if (nums[i]==1){
                unos++;
            }
            if (nums[i]==0&&mayor==0){
                mayor=unos;
                unos=0;
            } else if (nums[i]==0&&menor==0){
                menor=unos;
                unos=0;
            }
            if (mayor!=0&&menor!=0){
                if (menor>mayor){
                    mayor=menor;
                }
                menor=0;
            }
        }
        if (unos>mayor){
            mayor=unos;
        }
        return mayor;
       
    }
}
1480 Running Sum of 1d Array

Creo que este era el mas facil de todos, uso un for que recorre todo el areglo, y guardo cada caracter en un acumulador y lo voy sumando (acumulando) con el numero siguiene hasta que se acaba el arreglo, y regreso la suma final
class Solution {
    public int[] runningSum(int[] nums) {
        for (int i=1;i<nums.length;i++){
            nums[i]=nums[i]+nums[i-1];
        }
        return nums;
    }
}