import java.util.Scanner;

public class ContaBancaria {
    //1.Atributo
    //public titular saldo
    public String titular;
    public double saldo;



    //Metodos
    public void depositar (double valor){
        saldo +=valor;
    }
    public void sacar (double valor){
        saldo -= valor;
    }

    public double getSaldo() {
        return saldo;
    }
    public double setSaldo(double valor){
        saldo += valor;
        return saldo;
    }

    // Metodo Construtor
     public ContaBancaria(String titular,double saldo){
        this.titular = titular;
        this.saldo = saldo;
     }

    public void exibirDados(){
        System.out.println(" Titular: " + titular );
        System.out.println(" Saldo: " + saldo );
    }

}
