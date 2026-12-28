package dev.rick.chat.service;

import dev.rick.chat.entity.Chamado;
import dev.rick.chat.entity.Usuario;
import dev.rick.chat.repository.ChamadoRepository;
import dev.rick.chat.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ChamadoService {

    final private ChamadoRepository chamadoRepository;
    final private UsuarioRepository usuarioRepository;

    public Chamado findById(Long id){
        Optional<Chamado> idAchado = chamadoRepository.findById(id);

        if (idAchado.isEmpty()){
            throw new RuntimeException("ID não encontrado");
        }

        return idAchado.get();
    }

    public List<Chamado> findAll(){
        return chamadoRepository.findAll();
    }

    public List<Chamado> findByStatus(Chamado.StatusChamado status){
        return chamadoRepository.findByStatus(status);
    }

    public List<Chamado> findByClienteId(Long clienteId){
        return chamadoRepository.findByClienteId(clienteId);
    }

    public Chamado abrirChamado(Long clienteId, String titulo){
        Optional<Usuario> findClient = usuarioRepository.findById(clienteId);

        if(findClient.isEmpty()){
            throw new RuntimeException("Cliente não encontrado");
        }

        Chamado novoChamado = new Chamado();

        novoChamado.setTitulo(titulo);
        novoChamado.setCliente(findClient.get());
        return chamadoRepository.save(novoChamado);
    }

    public Chamado assumirChamado(Long chamadoId, Long atendenteId){
        Chamado chamado = findById(chamadoId);


        if(chamado.getStatus() != Chamado.StatusChamado.ABERTO){
            throw new RuntimeException("Chamado não está disponivel para atendimento");
        }

        Optional<Usuario> atendente = usuarioRepository.findById(atendenteId);
        if (atendente.isEmpty()){
            throw new RuntimeException("Atendente não encontrado");
        }

        if (atendente.get().getPerfil() != Usuario.PerfilUsuario.ATENDENTE){
            throw new RuntimeException("Apenas atendentes podem assumir chamados");
        }

        chamado.setAtendente(atendente.get());
        chamado.setStatus(Chamado.StatusChamado.EM_ATENDIMENTO);
        return chamadoRepository.save(chamado);

    }

    public Chamado encerrarChamado(Long chamadoId){
        Chamado chamado = findById(chamadoId);


        if (chamado.getStatus() == Chamado.StatusChamado.ENCERRADO){
            throw new RuntimeException("Chamado já está encerrado.");
        }

        chamado.setStatus(Chamado.StatusChamado.ENCERRADO);
        return chamadoRepository.save(chamado);

    }
}
