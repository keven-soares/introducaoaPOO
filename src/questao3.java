public class questao3 {
    static class Animal {
        private String nome;
        private String especie;
        private int idade;
        private int qtdePatas;

        public Animal(String nome, String especie, int idade, int qtdePatas) {
            this.nome = nome;
            this.especie = especie;
            this.idade = idade;
            this.qtdePatas = qtdePatas;
        }

        public void informacaoAnimal() {
            System.out.println("nome: " + nome);
            System.out.println("espécie: " + especie);
            System.out.println("idade: " + idade);
            System.out.println("quantidade de patas: " + qtdePatas);
        }

        public String emitirSom() {
            switch (especie) {
                case "cachorro":
                    return nome + ": au, au";

                case "gato":
                    return nome + ": miauuuu";

                case "galinha":
                    return nome + ": cocoricó";

                case "vaca":
                    return nome + ": muuuuu";

                case "pássaro":
                    return nome + ": piupiuu";

                default:
                    return nome + "som da espécie";
            }
        }
    }

    public static void main(String[] args) {
        Animal animal1 = new Animal("spike", "cachorro", 5, 4);
        animal1.informacaoAnimal();
        System.out.println(animal1.emitirSom());
        System.out.println();

        Animal animal2 = new Animal("xaninho", "gato",3, 4);
        animal2.informacaoAnimal();
        System.out.println(animal2.emitirSom());
    }
}
