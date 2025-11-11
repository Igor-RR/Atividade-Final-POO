package application;
import java.time.LocalDateTime;

import lombok.Getter;

@Getter
public abstract class Pagamento {

    private String idTransacao;
    private double valor;
    private LocalDateTime dataHora;
    private String descricao;
    private String status;

    protected void setStatus(String status){
        this.status = status;
    }

    public Pagamento(double valor,String descricao){
        this.valor = valor;
        this.descricao = descricao;
    }

    // Este Método será editado posteriormente, verificar descrição do Teams//
    
    /*Comportamento: Imprime no console 
    todos os detalhes básicos do pagamento de forma formatada. */
    
    public void exibirDetalhesPagamento(){
        System.out.println("Teams!");
    };

    public abstract boolean autenticar();

    public abstract boolean validarDados();

}
