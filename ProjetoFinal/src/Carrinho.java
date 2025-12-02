import java.util.ArrayList;
import java.util.List;

public class Carrinho {
    // Lista estática para armazenar todos os lanches
    public static List<Pedido> listaDePedidos = new ArrayList<>();
    
    // Referência estática para o pedido que está sendo editado na Tela03
    public static Pedido pedidoEmEdicao = null;

    public static void adicionarPedido(Pedido pedido) {
        listaDePedidos.add(pedido);
    }

    public static void limparCarrinho() {
        listaDePedidos.clear();
        pedidoEmEdicao = null;
    }
}