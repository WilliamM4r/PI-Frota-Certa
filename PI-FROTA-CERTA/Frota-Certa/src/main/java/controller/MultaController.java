package controller;

import model.Multa;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.time.LocalDate;


public class MultaController {

    private static List<Multa> multas;

    public MultaController() {
        if (multas == null) {
            multas = new ArrayList<>();
            // Dados mock de multas
            multas.add(new Multa(1, "ABC-1234", 195.23, LocalDate.of(2024, 10, 5), true));
            multas.add(new Multa(2, "ABC-1234", 130.16, LocalDate.of(2024, 11, 1), false));
            multas.add(new Multa(3, "DEF-5678", 293.47, LocalDate.of(2024, 10, 20), true));
        }
    }

    public List<Multa> listarMultasPorVeiculoEAno(String placa, int ano) {
        return multas.stream()
                .filter(m -> m.getPlacaVeiculo().equalsIgnoreCase(placa) && m.getDataInfracao().getYear() == ano)
                .collect(Collectors.toList());
    }
}