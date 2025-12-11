import entities.EmpresaJuridica;
import entities.Funcionario;
import entities.FuncionarioFisico;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        List<Funcionario> funcionarios = new ArrayList<>();

        System.out.println("Numero de consultas?  ");
        int quantidade = sc.nextInt();
        sc.nextLine();


        for (int i = 1; i <= quantidade ;i++){
            System.out.println("Empresa ou funcionario? (e/f)" + "#" +i);
            char opcao = sc.next().charAt(0);
            sc.nextLine();

            System.out.println("Nome: ");
            String nome = sc.nextLine();

            System.out.println("Faturamento anual: ");
            Double rendaanual = sc.nextDouble();

            if (opcao == 'f'){
                System.out.println("Gasto com saude: ");
                Double gastosaude = sc.nextDouble();
                sc.nextLine();
                funcionarios.add(new FuncionarioFisico(nome,rendaanual,gastosaude));
            }
            else {
                System.out.println("Numero de Funcionarios");
                int numerofuncionarios = sc.nextInt();
                funcionarios.add( new EmpresaJuridica(nome,rendaanual,numerofuncionarios));
                sc.nextLine();
            }
        }

        System.out.println("Taxas: ");

        Double totaltaxa = 0.0;

        for (Funcionario f : funcionarios){
            System.out.printf("%s: $ %.2f%n", f.getNome(), f.taxa());            totaltaxa += f.taxa();
        }

        System.out.printf("\nTOTAL DE TAXAS: $ %.2f%n", totaltaxa);

        sc.close();


    }
}