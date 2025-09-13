public class questao1 {
    static class Pessoa {
        private String nome;
        private int idade;
        private String cpf;
        private String email;
        private String telefone;

        public Pessoa(String nome, int idade, String cpf, String email, String telefone) {
            this.nome = nome;
            this.idade = idade;
            this.cpf = cpf;
            this.email = email;
            this.telefone = telefone;
        }

        public void apresentacao() {
            System.out.println("Meu nome é " + nome + ", tenho " + idade + " anos.");
            System.out.println("CPF: " + cpf + " | E-mail: " + email + " | Telefone: " + telefone);
        }

        public boolean deMaior() {
            return idade >= 18;
        }
    }

    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa("joão", 25, "111222233344455",
                "joao.facul@gmail.com", "11 2325453564585");
        pessoa1.apresentacao();
        System.out.println("É maior de idade: " + pessoa1.deMaior());
        System.out.println();

        Pessoa pessoa2 = new Pessoa("maria", 22, "424234234254556",
                "maria.facul@gmail.com", "12 4234232423");
        pessoa2.apresentacao();
        System.out.println("É maior de idade: " + pessoa2.deMaior());
        System.out.println();

        Pessoa pessoa3 = new Pessoa("josé", 17, "424234656778889",
                "jose.facul@gmail.com", "10 4234235654545");
        pessoa3.apresentacao();
        System.out.println("É maior de idade: " + pessoa3.deMaior());
        System.out.println();

        Pessoa pessoa4 = new Pessoa("raimundo", 18, "56364563456345",
                "raimundo.facul@gmail.com", "81 245242342342342");
        pessoa4.apresentacao();
        System.out.println("É maior de idade: " + pessoa4.deMaior());




    }
}