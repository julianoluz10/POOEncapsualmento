//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ContaBancaria cliente1 = new ContaBancaria("Juliano",1000);
//        cliente1.depositar(500);
//        cliente1.sacar(200);
        //cliente1.exibirDados();
       System.out.println(cliente1.getSaldo());
//        System.out.println(cliente1.saldo);
        System.out.println(cliente1.setSaldo(300));


    }
}