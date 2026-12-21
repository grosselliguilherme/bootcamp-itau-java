/*Escreva um código onde controlamos as funções de um carro, ele deve ter as seguintes funções:
- Ligar o carro;
- Desligar o carro;
- Acelerar;
- diminuir velocidade;
- virar para esquerda/direita
- verificar velocidade;
- trocar a marcha
Siga as seguintes regras na implementação:
- Quando o carro for criado ele deve começar desligado, em ponto morto e com sua velocidade em 0
- O carro desligado não pode realizar nenhuma função;
- Quando o carro for acelerado ele deve incrementar 1km em sua velocidade (pode chegar no máximo a 120km);
- Quando diminuir a velocidade do carro ele deve decrementar 1 km de sua velocidade (pode chegar no minimo a 0km);
- o carro deve possuir 6 marchas, não deve ser permitido pular uma marcha no carro;
- A velocidade do carro deve respeitar os seguintes limites para cada velocidade
    se o carro estiver na marcha 0 (ponto morto) ele não pode acelerar
    se estiver na 1ª marcha sua velocidade pode estar entre 0km e 20km
    se estiver na 2ª marcha sua velocidade pode estar entre 21km e 40km
    se estiver na 3ª marcha sua velocidade pode estar entre 41km e 60km
    se estiver na 4ª marcha sua velocidade pode estar entre 61km e 80km
    se estiver na 5ª marcha sua velocidade pode estar entre 81km e 100km
    se estiver na 6ª marcha sua velocidade pode estar entre 101km e 120km
- O carro podera ser desligado se estiver em ponto morto (marcha 0) e sua velocidade em 0 km
- O carro só pode virar para esquerda/direita se sua velocidade for de no mínimi 1km e no máximo 40km; */

import java.util.Scanner;

public class Exercicio302 {

    public static void main(String[] args){
        var scanner = new Scanner(System.in);
        int option = -1;
        Carro carro = new Carro();
        System.out.println("Entrando no carro...");
        do{
            System.out.println("Escolha um comando: ");
            System.out.println("1 - Ligar carro");
            System.out.println("2 - Desligar carro");
            System.out.println("3 - Acelerar");
            System.out.println("4 - Diminuir velocidade");
            System.out.println("5 - Virar para esquerda");
            System.out.println("6 - Virar para direita");
            System.out.println("7 - Verificar velocidade");
            System.out.println("8 - Aumentar marcha");
            System.out.println("9 - Reduzir marcha");
            System.out.println("0 - Sair do carro");
            option = scanner.nextInt();
            
            switch (option) {
                case 1:
                    carro.ligar();
                    break;
                case 2:
                    carro.desligar();
                    break;
                case 3:
                    carro.acelerar();
                    break;
                case 4:
                    carro.redVel();
                    break;
                case 5:
                    carro.virar("esquerda");
                    break;
                case 6:
                    carro.virar("direita");
                    break;
                case 7:
                    carro.checkVelocidade();
                    break;
                case 8:
                    carro.aumentaMarcha();
                    break;
                case 9:
                    carro.reduzMarcha();
                    break;
                case 0:
                    System.out.println("Saindo do carro...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Comando invalido, tente novamente!");
                    break;
            }
        } while (true);
    }
}