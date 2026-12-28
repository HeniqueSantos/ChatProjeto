package dev.rick.chat.controller;


import dev.rick.chat.entity.Chamado;
import dev.rick.chat.service.ChamadoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/chamados")
public class ChamadoController {

    final private ChamadoService chamadoService;

    @GetMapping()
    public ResponseEntity<List<Chamado>> findAll(){
        List<Chamado> chamadas = chamadoService.findAll();

        return ResponseEntity.ok(chamadas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Chamado> findById(@PathVariable Long id){
        Chamado procurarChamado = chamadoService.findById(id);

        return ResponseEntity.ok(procurarChamado);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Chamado>>  findByStatus(@PathVariable Chamado.StatusChamado status){
        List<Chamado> buscarPorStatus = chamadoService.findByStatus(status);

        return ResponseEntity.ok(buscarPorStatus);
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Chamado>> findByClientId(@PathVariable Long clienteId){
        List<Chamado> acharClienteId = chamadoService.findByClienteId(clienteId);

        return ResponseEntity.ok(acharClienteId);
    }

    @PostMapping()
    public ResponseEntity<Chamado> abrirChamado(@RequestParam Long clienteId, @RequestParam String titulo){
        Chamado iniciandoChamado = chamadoService.abrirChamado(clienteId, titulo);

        return ResponseEntity.status(HttpStatus.CREATED).body(iniciandoChamado);
    }

    @PatchMapping("/{id}/encerrar")
    public ResponseEntity<Chamado> encerrarChamado(@PathVariable Long id){
        Chamado encerrar = chamadoService.encerrarChamado(id);

        return ResponseEntity.ok(encerrar);
    }

    @PatchMapping("/{id}/assumir")
    public ResponseEntity<Chamado> assumirChamado(@PathVariable Long id, @RequestParam Long atendenteId){
        Chamado assumir = chamadoService.assumirChamado(id, atendenteId);

        return ResponseEntity.ok(assumir);
    }


}
