import java.util.Scanner;

public class GerenciamentoPedido {
    public static void main(String[] args) throws InterruptedException{
        Scanner sc = new Scanner(System.in);
        ListaPedidos lista = new ListaPedidos();
        int opcao;

        Thread processador = new Thread(() -> {
        try {
            while (true) {
                Thread.sleep(60000); 
                if (!lista.estaVazia()) {
                    lista.removerInicio();
                    lista.removerInicio();
                    lista.imprimirLista();
                }
        }
        } catch (InterruptedException e) {
            System.out.println("Processamento automático encerrado.");
        }
        });
        processador.start();

        do {
            System.out.println("\n ---+++++--SISTEMA DE GERENCIAMENTO DE PEDIDOS -++---\n");
            System.out.println("1️ - Inserir pedido URGENTE (+20%)");
            System.out.println("2️ - Inserir pedido PRIORITÁRIO (+10%)");
            System.out.println("3️ - Inserir pedido NORMAL");
            System.out.println("4️ - Remover pedido ATENDIDO (início)");
            System.out.println("5️ - Cancelar ÚLTIMO pedido");
            System.out.println("6️ - Cancelar pedido em POSIÇÃO específica");
            System.out.println("7️ - Buscar pedido por ID");
            System.out.println("8️ - Mostrar PRÓXIMOS N pedidos");
            System.out.println("9️ - Imprimir LISTA COMPLETA");
            System.out.println("0️ - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1, 2, 3:
                    System.out.print("ID do Pedido: ");
                    int id = sc.nextInt();
                    if (lista.existeId(id) == lista.existeId(id)) {
                        System.out.println("Pedido com este ID já existe!" + "\nAdicione outro ID: ");
                        int idSec = sc.nextInt();
                        sc.nextLine();
                    }
                    System.out.print("Nome do cliente: ");
                    String nome_cliente = sc.nextLine();
                    sc.nextLine();
                    System.out.print("Item: ");
                    String item = sc.nextLine();
                    System.out.print("Quantidade: ");
                    int qtd = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Valor unitário: R$ ");
                    double valor = sc.nextDouble();
                    sc.nextLine();

                    Pedido novo = new Pedido(id, nome_cliente, item, qtd, valor, "Normal");

                    if (opcao == 1) {
                        lista.adicionarUrgente(novo, qtd);
                        break;
                    }
                    else if (opcao == 2) {
                        lista.adicionarPrioritario(novo, qtd);
                        break;
                    }
                    else {
                        lista.adicionarNormal(novo, qtd);
                        break;
                    }
                case 4 : 
                    lista.removerInicio();
                    break;
                case 5 : 
                    lista.removerFim();
                    break;
                case 6 : 
                    System.out.print("Digite a posição do pedido a cancelar: ");
                    int pos = sc.nextInt();
                    lista.removerPosicao(pos);
                    break;
                case 7 : 
                    System.out.print("Digite o ID do pedido: ");
                    int idp = sc.nextInt();
                    Pedido p = lista.pesquisarPorId(idp);
                    if (p != null) System.out.println(" Pedido encontrado: " + p);
                    else System.out.println(" Pedido não encontrado!");
                    break;
                case 8 : 
                    System.out.print("Quantos próximos pedidos deseja ver? ");
                    int n = sc.nextInt();
                    lista.mostrarProximos(n);
                    break;
                case 9 : 
                    lista.imprimirLista();
                break;
                case 0 : 
                    System.out.println(" Encerrando sistema...");
                default : 
                    System.out.println(" Opção inválida!");
            }

        } while (opcao != 0);
        sc.close();
    }
    
}
