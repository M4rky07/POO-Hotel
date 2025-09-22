import java.util.Scanner;

public class Principal_Hotel {
    public static void main(String[] args) {
        Scanner usuario = new Scanner(System.in);

        System.out.print("Digite o número de quartos: ");
        int quartos = usuario.nextInt();

        System.out.print("Digite o tamanho do hotel (em metros): ");
        float tamanho = usuario.nextFloat();

        usuario.nextLine(); // limpar o buffer do scanner

        System.out.print("Digite o andar: ");
        String andar = usuario.nextLine();

        System.out.print("Digite os serviços oferecidos: ");
        String servicos = usuario.nextLine();

        // Criando objeto da classe Hotel
        Hotel hotel = new Hotel(quartos, tamanho, andar, servicos);

        System.out.println("\n===== DADOS DO HOTEL =====");
        System.out.println("Quartos: " + hotel.getQuartos());
        System.out.println("Tamanho: " + hotel.getTamanho());
        System.out.println("Andar: " + hotel.getAndar());
        System.out.println("Serviços: " + hotel.getServicos());


        usuario.close();
    }
}
