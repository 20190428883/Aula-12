import java.util.Scanner;
import java.util.Random;

class Pedido {
    int id_pedido;
    String nome_cliente;
    String item;
    int quantidade;
    double valor;
    String tipo;
    Pedido proximo;

    public Pedido(int id_pedido, String nome_cliente, String item, int quantidade, double valor, String tipo) {
        this.id_pedido = id_pedido;
        this.nome_cliente = nome_cliente;
        this.item = item;
        this.quantidade = quantidade;
        this.valor = valor;
        this.tipo = tipo;
        this.proximo = null;
    }

    @Override
    public String toString() {
        return "[ID:" + id_pedido + " | Cliente:" + nome_cliente + 
               " | Item:" + item + " | Qtde:" + quantidade + 
               " | Valor:R$" + String.format("%.2f", valor) +
               " | Tipo:" + tipo + "]";
    }
}

class ListaPedidos {
    private Pedido cabeca;
    private Pedido cauda;
    private int tamanho;
    private final int LIMITE_MAXIMO = 20; 

    public boolean estaVazia() {
        return cabeca == null;
    }

    public int tamanho() {
        return tamanho;
    }

    public Pedido encontrarCabeca() {
        return cabeca;
    }

    public Pedido encontrarCauda() {
        return cauda;
    }

    public Pedido pesquisarPorId(int id) {
        Pedido atual = cabeca;
        while (atual != null) {
            if (atual.id_pedido == id) return atual;
            atual = atual.proximo;
        }
        return null;
    }
    
    public boolean existeId(int id) {
        Pedido atual = cabeca;
        while (atual != null) {
            if (atual.id_pedido == id) 
            return true;
            atual = atual.proximo;
        }
        return false;
    }

    public void adicionarUrgente(Pedido novo, int qtd) {
        novo.valor = (novo.valor * 1.2) *  qtd; 
        novo.tipo = "Urgente";
        if (tamanho >= LIMITE_MAXIMO) {
            System.out.println(" Pico de demanda! Lista cheia, pedido não aceito!");
            return;
        }
        if (pesquisarPorId(novo.id_pedido) != null) {
            System.out.println(" Pedido duplicado! ID já existe: " + novo.id_pedido);
            return;
        }
        novo.proximo = cabeca;
        cabeca = novo;
        if (cauda == null) cauda = novo;
        tamanho++;
    }

    public void adicionarPrioritario(Pedido novo, int qtd) {
        novo.valor = (novo.valor * 1.1) * qtd;
        novo.tipo = "Prioritário";

        if (pesquisarPorId(novo.id_pedido) != null) {
            System.out.println(" Pedido duplicado! ID já existe: " + novo.id_pedido);
            return;
        }

        if (tamanho >= LIMITE_MAXIMO) {
            System.out.println(" Pico de demanda! Lista cheia, pedido não aceito!");
            return;
        }
        if (estaVazia()) {
            cabeca = cauda = novo;
        } else {
            int meio = tamanho / 2;
            Pedido atual = cabeca;
            for (int i = 0; i < meio - 1 && atual.proximo != null; i++) {
                atual = atual.proximo;
            }
            novo.proximo = atual.proximo;
            atual.proximo = novo;
            if (novo.proximo == null) cauda = novo;
        }
        tamanho++;
    }

    public void adicionarNormal(Pedido novo, int qtd) {
        novo.valor *= qtd;
        novo.tipo = "Normal";
        if (tamanho >= LIMITE_MAXIMO) {
            System.out.println(" Pico de demanda! Lista cheia, pedido não aceito!");
            return;
        }
        if (pesquisarPorId(novo.id_pedido) != null) {
            System.out.println(" Pedido duplicado! ID já existe: " + novo.id_pedido);
            return;
        }
        if (estaVazia()) {
            cabeca = cauda = novo;
        } else {
            cauda.proximo = novo;
            cauda = novo;
        }
        tamanho++;
    }

    public void removerInicio() {
        if (estaVazia()) {
        System.out.println("  Lista vazia! Nenhum pedido para atender.");
        return;
        }

         if (tamanho() == 4){
            while(cauda != null){
            System.out.println("Pedido atendido e removido: " + cabeca);

            cabeca = cabeca.proximo;  
            tamanho--;

            }
        }

        if (cabeca == null) { 
        cauda = null;
        }

    }

    public void removerFim() {
        if (estaVazia()) {
            System.out.println("Lista vazia!");
            return;
        }

        if (cabeca == cauda) {
            System.out.println("Pedido cancelado: " + cabeca);
            cabeca = cauda = null;
        } 
        else {
            Pedido atual = cabeca;
            while (atual.proximo != cauda) {
                atual = atual.proximo;
            }
            System.out.println("Pedido cancelado: " + cauda);
            cauda = atual;
            cauda.proximo = null;
        }
        tamanho--;
    }

    public void removerPosicao(int k) {
        if (k < 0 || k >= tamanho) {
            System.out.println("Posição inválida!");
            return;
        }
        if (k == 0) {
            removerInicio();
            return;
        }
        Pedido atual = cabeca;
        for (int i = 0; i < k - 1; i++) {
            atual = atual.proximo;
        }
        System.out.println(" Pedido cancelado: " + atual.proximo);
        atual.proximo = atual.proximo.proximo;
        if (atual.proximo == null) 
        cauda = atual;

        Pedido removido = atual.proximo;
        atual.proximo = removido.proximo;
        if (removido == cauda) cauda = atual;
        System.out.println(" Pedido removido da posição " + k + ": " + removido);

        tamanho--;
    }

    public Pedido mostrarProximos(int pos) {
        if (pos < 0 || pos >= tamanho) return null;
        Pedido atual = cabeca;
        for (int i = 0; i < pos; i++) {
            atual = atual.proximo;
        }
        return atual;
    }


    public void imprimirLista() {
        if (estaVazia()) {
            System.out.println("Nenhum pedido na lista!");
            return;
        }
        System.out.println("\n Lista completa de pedidos:");
        Pedido atual = cabeca;
        int i = 0;
        while (atual != null) {
            System.out.println((i++) + " -> " + atual);
            atual = atual.proximo;
        }
    }

    public void cancelarAleatorio() {
        if (estaVazia()) return;
        Random r = new Random();
        int pos = r.nextInt(tamanho);
        removerPosicao(pos);
    }
}


