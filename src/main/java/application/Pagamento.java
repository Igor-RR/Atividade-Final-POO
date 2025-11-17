package application;
import java.time.LocalDateTime;
import java.util.UUID;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

@Getter
public abstract class Pagamento {

    private String idTransacao;
    private double valor;
    private LocalDateTime dataHora;
    private String descricao;
            
    @Setter(AccessLevel.PROTECTED)
    private String status;   // setter protegido aqui

    public Pagamento(double valor, String descricao){
        this.idTransacao = gerarIdunico();
        this.valor = valor;
        this.descricao = descricao;
        this.dataHora = LocalDateTime.now();

        this.status = "Pendente";
    }


    public void exibirDetalhesPagamento(){
        System.out.println("--- Detalahes do pagamento ---");
        System.out.println("ID: " + this.idTransacao);
        System.out.println("Valor: R$" +  this.valor);
        System.out.println("Data/Hora:" + this.dataHora);
        System.out.println("Descrição: " + this.descricao);
        System.out.println("Status: " + this.status);
    }
    private String gerarIdunico(){
        return "TRANS -" + UUID.randomUUID().toString().toUpperCase();
    }

    public abstract boolean autenticar();

    public abstract boolean validarDados();



}
