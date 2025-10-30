package h3;

public class H3_main {
    public static void main(String[] args) {
       
        int i = 234;  
        int j = 193;
        int k = -10;  

 
        if (i>j && !(i>200) && !(j>100)) {
            k = 1;
        } else if (i>j && i>200 && !(j>100)) {
            k = 2;
        } else if (i>j && i>200 && j>100) {
            k = 3;
        } else if (!(i>j) && !(i>200) && !(j>100)) {
            k = 4;
        } else {
            k = -10;
        }

        System.out.println("Nach Abschluss des Programms hat k den Wert:" + k);
    }
}
