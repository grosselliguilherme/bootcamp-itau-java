public class Carro {
    private boolean ligado = false;
    private int marcha = 0;
    private int velocidade = 0;

    public void ligar() {
        if (ligado = false) {
            ligado = true;
        } else {
            System.out.println("Carro está ligado!");
        }
    }

    public void desligar() {
        if (marcha == 0 && velocidade == 0) {
            ligado = false;
            System.out.println("Carro desligado!");
        } else {
            System.out.println("Reduza velocidade e marchas para desligar!");
        }
    }

    public void acelerar() {
        if (marcha == 0) {
            System.out.println("Aumente marcha para acelerar");
        } else if ((velocidade >= 0 && velocidade <= 20) && marcha == 1) {
            velocidade++;
        } else if ((velocidade >= 21 && velocidade <= 40) && marcha == 2) {
            velocidade++;
        } else if ((velocidade >= 41 && velocidade <= 60) && marcha == 3) {
            velocidade++;
        } else if ((velocidade >= 61 && velocidade <= 80) && marcha == 4) {
            velocidade++;
        } else if ((velocidade >= 81 && velocidade <= 100) && marcha == 5) {
            velocidade++;
        } else if ((velocidade >= 101 && velocidade <= 119) && marcha == 6) {
            velocidade++;
        } else if (velocidade == 120) {
            System.out.println("Velocidade maxima atingida!");
        } else {
            System.out.println("Aumente a marcha para acelerar");
        }
    }

    public void redVel() {
        if (velocidade == 0) {
            System.out.println("Velocidade minima atingida!");
        } else if (marcha == 0) {
            velocidade--;
        } else if (marcha == 1 && velocidade > 0) {
            velocidade--;
        } else if (marcha == 2 && velocidade > 21) {
            velocidade--;
        } else if (marcha == 3 && velocidade > 41) {
            velocidade--;
        } else if (marcha == 4 && velocidade > 61) {
            velocidade--;
        } else if (marcha == 5 && velocidade > 81) {
            velocidade--;
        } else if (marcha == 6 && velocidade > 101) {
            velocidade--;
        } else {
            System.out.println("Reduza a marcha para reduzir velocidade");
        }
    }

    public void aumentaMarcha() {
        marcha++;
    }

    public void reduzMarcha() {
        marcha--;
    }

    public void checkVelocidade() {
        System.out.println(velocidade);
    }

    public void virar(String direcao) {
        if (velocidade > 0 && velocidade <= 40) {
            System.out.println("Virando para a " + direcao);
        } else {
            System.out.println("Reduza a velocidade para virar!");
        }
    }

}
