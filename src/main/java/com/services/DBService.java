package com.services;

import com.domains.*;
import com.domains.enums.StatusOS;
import com.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;


@Service
public class DBService {

    @Autowired
    private ClienteRepository clienteRepository;
    @Autowired
    private VeiculoRepository veiculoRepository;
    @Autowired
    private MecanicoRepository mecanicoRepository;
    @Autowired
    private ServicoRepository servicoRepository;
    @Autowired
    private OrdemServicoRepository osRepository;

    public void instanciarDB() {

        Cliente cli1 = new Cliente(null, "Breno", "111.222.333-44", "99999-8888");

        Veiculo v1 = new Veiculo(null, "ABC-1234", "Honda Civic", 2020, cli1);

        Mecanico m1 = new Mecanico(null, "Professor Xavier", "Suspensão");

        Servico s1 = new Servico(null, "Troca de Amortecedor", 450.0);
        Servico s2 = new Servico(null, "Alinhamento", 100.0);


        clienteRepository.save(cli1);
        mecanicoRepository.save(m1);
        servicoRepository.save(s1);
        servicoRepository.save(s2);


        veiculoRepository.save(v1);

        OrdemServico os1 = new OrdemServico();
        os1.setDataEntrada(LocalDate.now());
        os1.setStatus(StatusOS.ABERTA);
        os1.setVeiculo(v1);
        os1.setMecanico(m1);


        os1.getServicos().add(s1);
        os1.getServicos().add(s2);


        double total = os1.getServicos().stream().mapToDouble(s -> s.getValor()).sum();
        os1.setValorTotal(total);

        osRepository.save(os1);
    }
}