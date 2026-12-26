

import Domain.Empregado;
import Domain.Gerente;
import Domain.Vendedor;

public class App {
    public static void main(String[] args) {
        printEmpregado(new Gerente());
        printEmpregado(new Vendedor());

    }

    public static void printEmpregado(Empregado empregado) {
        switch (empregado) {
            case Gerente gerente:
                empregado.setCode("123");
                empregado.setName("Joao");
                gerente.setSalary(5000);
                gerente.setLogin("joao");
                gerente.setPassword("123456");
                gerente.setComission(1200);

                System.out.printf("======%s=======\n", empregado.getClass().getCanonicalName());
                System.out.println(empregado.getCode());
                System.out.println(empregado.getName());
                System.out.println(gerente.getSalary());
                System.out.println(gerente.getLogin());
                System.out.println(gerente.getPassword());
                System.out.println(gerente.getComission());
                System.out.println(gerente.getFullSalary(500));
                break;
            case Vendedor vendedor:
                empregado.setCode("456");
                empregado.setName("Lucas");
                vendedor.setSalary(2800.00);
                vendedor.setPorcentagem(10);
                vendedor.setQtdVenda(3000);

                System.out.printf("======%s=======\n", empregado.getClass().getCanonicalName());
                System.out.println(empregado.getCode());
                System.out.println(empregado.getName());
                System.out.println(vendedor.getSalary());
                System.out.println(vendedor.getPorcentagem());
                break;
            default:
                break;
        }
        System.out.println(empregado.getFullSalary());
        System.out.printf("=============");
    }
}
