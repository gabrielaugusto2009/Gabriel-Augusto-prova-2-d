/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main {
    public static void main(String[] args) {
        Celular[] celulares = new Celular[5];
        celulares[0] = new Celular("Samsung", 2550.00);
        celulares[1] = new Celular("Motorola", 2240.00);
        celulares[2] = new Celular("LG", 1400.00);
        celulares[3] = new Celular("Positivo", 1250.00);
        celulares[4] = new Celular("Xiaomi", 2340.00);
       
double soma = 0.0;
        System.out.println("Celulares acima de R$2000:");
        for (int i = 0; i < 5; i++) {
            if (celulares[i].preco > 2000) {
                System.out.println("Marca: " + celulares[i].marca + " - R$" + celulares[i].preco);
            }
            soma = soma + celulares[i].preco;
        }
        double media = soma / 5;
        System.out.println("Média dos preços: R$" + media);
    }
}

class Celular {
    String marca;
    double preco;

    Celular(String marca, double preco) {
        this.marca = marca;
        this.preco = preco;
    }
}
