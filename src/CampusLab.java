import java.util.Scanner;

public class CampusLab {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Sistema CampusLab");
        System.out.println("Verificacao de emprestimo");

        System.out.print("Digite o nome do solicitante: ");
        String nomeSolicitante = scanner.nextLine();

        System.out.println("Solicitante: " + nomeSolicitante);

        System.out.println("Situacao do usuario:");
        System.out.println("1 - Ativo");
        System.out.println("2 - Inativo");
        System.out.print("Escolha uma opcao: ");

        int opcaoUsuario = scanner.nextInt();

        boolean usuarioAtivo;

        if (opcaoUsuario == 1) {
            usuarioAtivo = true;
        } else if (opcaoUsuario == 2) {
            usuarioAtivo = false;
        } else {
            System.out.println("Opcao invalida. Escolha 1 ou 2.");
            scanner.close();
            return;
        }

        System.out.println("Situacao do equipamento:");
        System.out.println("1 - Disponivel");
        System.out.println("2 - Indisponivel");
        System.out.print("Escolha uma opcao: ");

        int opcaoEquipamento = scanner.nextInt();

        boolean equipamentoDisponivel;

        if (opcaoEquipamento == 1) {
            equipamentoDisponivel = true;
        } else if (opcaoEquipamento == 2) {
            equipamentoDisponivel = false;
        } else {
            System.out.println("Opcao invalida. Escolha 1 ou 2.");
            scanner.close();
            return;
        }

        System.out.println("O usuario possui emprestimo atrasado?");
        System.out.println("1 - Sim");
        System.out.println("2 - Nao");
        System.out.print("Escolha uma opcao: ");

        int opcaoAtraso = scanner.nextInt();

        boolean possuiAtraso;

        if (opcaoAtraso == 1) {
            possuiAtraso = true;
        } else if (opcaoAtraso == 2) {
            possuiAtraso = false;
        } else {
            System.out.println("Opcao invalida. Escolha 1 ou 2.");
            scanner.close();
            return;
        }

        System.out.print("Digite a quantidade de solicitacoes pendentes e emprestimos ativos: ");
        int quantidadeOperacoesEmAndamento = scanner.nextInt();

        if (quantidadeOperacoesEmAndamento < 0) {
            System.out.println("Quantidade invalida. Informe um numero igual ou maior que zero.");
        } else if (!usuarioAtivo) {
            System.out.println("Solicitacao bloqueada: usuario inativo.");
        } else if (possuiAtraso) {
            System.out.println("Solicitacao bloqueada: existe emprestimo atrasado.");
        } else if (quantidadeOperacoesEmAndamento >= 2) {
            System.out.println("Solicitacao bloqueada: limite de emprestimos atingido.");
        } else if (!equipamentoDisponivel) {
            System.out.println("Solicitacao bloqueada: equipamento indisponivel.");
        } else {
            System.out.println(nomeSolicitante + ", sua solicitacao de emprestimo foi permitida.");
        }

        scanner.close();
    }
}
