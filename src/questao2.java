public class questao2 {
    static class Veiculo {
        private String cor;
        private String marca;
        private double valor;
        private int ano;

        public Veiculo(String cor, String marca, double valor, int ano) {
            this.cor = cor;
            this.marca = marca;
            this.valor = valor;
            this.ano = ano;
        }

        public void informacoesVeiculo() {
            System.out.println("cor: " + cor);
            System.out.println("marca: " + marca);
            System.out.println("valor: " + valor);
            System.out.println("ano: " + ano);
        }

        public int veiculoNovo() {
            int anoAtual = 2025 - ano;
            if (anoAtual <= 2) {
                System.out.println("ta novo");
            } else if (anoAtual <= 5) {
                System.out.println("ta ficando velho");
            } else {
                System.out.println("ta na hora de trocar já");
            }
            return anoAtual;
        }

    }

    public static void main(String[] args) {
        Veiculo veiculo1 = new Veiculo("branca", "fiat", 25000.00, 2010);
        veiculo1.informacoesVeiculo();
        System.out.println("seu veiculo já tem " + veiculo1.veiculoNovo() + " ano(s) de idade");
        System.out.println();

        Veiculo veiculo2 = new Veiculo("Preta", "Volkswagen", 45000.00, 2023);
        veiculo2.informacoesVeiculo();
        System.out.println("seu veiculo já tem " + veiculo2.veiculoNovo() + " ano(s) de idade");
        System.out.println();

        Veiculo veiculo3 = new Veiculo("Vermelha", "Ford", 68000.00, 2024);
        veiculo3.informacoesVeiculo();
        System.out.println("seu veiculo já tem " + veiculo3.veiculoNovo() + " ano(s) de idade");
        System.out.println();

        Veiculo veiculo4 = new Veiculo("Azul", "Chevrolet", 32000.00, 2018);
        veiculo4.informacoesVeiculo();
        System.out.println("seu veiculo já tem " + veiculo3.veiculoNovo() + " ano(s) de idade");
        System.out.println();

        Veiculo veiculo5 = new Veiculo("Prata", "Toyota", 89000.00, 2020);
        veiculo5.informacoesVeiculo();
        System.out.println("seu veiculo já tem " + veiculo3.veiculoNovo() + " ano(s) de idade");

    }
}

