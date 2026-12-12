package com.projeto.emprestimo;

import com.projeto.emprestimo.model.Equipamento;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EquipamentoTest {

    @Test
    void emprestarEquipamentoDisponivel() {

        Equipamento equipamento = new Equipamento();
        equipamento.setDisponivel(true);

        equipamento.emprestar();

        assertFalse(equipamento.isDisponivel());
    }

    @Test
    void emprestarEquipamentoIndisponivel() {

        Equipamento equipamento = new Equipamento();
        equipamento.setDisponivel(false);

        assertThrows(
                IllegalStateException.class,
                () -> equipamento.emprestar()
        );
    }

    @Test
    void devolverEquipamento() {

        Equipamento equipamento = new Equipamento();
        equipamento.setDisponivel(false);

        equipamento.devolver();

        assertTrue(equipamento.isDisponivel());
    }
}