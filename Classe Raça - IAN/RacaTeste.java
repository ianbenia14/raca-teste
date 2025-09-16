public class RacaTeste {
    public static void main(String[] args) {

        Raca r1 = new Raca(1, "Pastor Alemão", "Cachorro", "Alemanha");

        System.out.println("Raça: " + r1.getNome() + " | Espécie: " + r1.getEspecie() +
                           " | País: " + r1.getPaisDeOrigem());

        System.out.println("Teste 1: " + r1.analisarExtincao(true, false, true, true));



        Raca r2 = new Raca(2, "Boston Terrier", "Cachorro", "Estados Unidos");

        System.out.println("Raça: " + r2.getNome() + " | Espécie: " + r2.getEspecie() +
                           " | País: " + r2.getPaisDeOrigem());

        System.out.println("Teste 2: " + r2.analisarExtincao(true, true, true, true));



        Raca r3 = new Raca(3,"Border Collie", "Cachorro", "Escócia");

        System.out.println("Raça: " + r3.getNome() + " | Espécie: " + r3.getEspecie() +
                           " | País: " + r3.getPaisDeOrigem());

        System.out.println("Teste 3: " + r3.analisarExtincao(true, false, false, true));


        Raca r4 = new Raca(4, "Shih Tzu", "Cachorro", "Tibet");

        System.out.println("Raça: " + r4.getNome() + " | Espécie: " + r4.getEspecie() +
                           " | País: " + r4.getPaisDeOrigem());

        System.out.println("Teste 4: " + r4.analisarExtincao(false, true, true, false));

    }
}