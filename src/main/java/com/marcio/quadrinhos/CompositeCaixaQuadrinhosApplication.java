package com.marcio.quadrinhos;

import com.marcio.quadrinhos.modelo.CaixaAssinatura;
import com.marcio.quadrinhos.modelo.NivelCliente;
import com.marcio.quadrinhos.service.MontadorCaixaAssinatura;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CompositeCaixaQuadrinhosApplication {

    public static void main(String[] args) {
        MontadorCaixaAssinatura montador = new MontadorCaixaAssinatura();

        // Demonstra uma caixa para cada nivel de cliente solicitado no enunciado.
        for (NivelCliente nivel : NivelCliente.values()) {
            CaixaAssinatura caixa = montador.montarCaixa(nivel);
            caixa.exibirResumo();
        }
    }
}
