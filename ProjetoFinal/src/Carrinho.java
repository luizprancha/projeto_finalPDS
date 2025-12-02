import java.util.ArrayList;
import java.util.List;

public class Carrinho {
    // Lista para armazenar todos os lanches
    public static List<Pedido> listaDePedidos = new ArrayList<>();
    
    // Referência para o pedido que está sendo editado na Tela03
    public static Pedido pedidoEmEdicao = null;

    public static void adicionarPedido(Pedido pedido) {
        listaDePedidos.add(pedido); //Adiciona um novo objeto Pedido à lista
    }

    public static void limparCarrinho() {
        listaDePedidos.clear();
        pedidoEmEdicao = null; //Remove todos os itens do carrinho e zera a variável de controle de edição
    }
}