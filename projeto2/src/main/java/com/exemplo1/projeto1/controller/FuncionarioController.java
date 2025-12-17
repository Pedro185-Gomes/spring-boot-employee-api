package com.exemplo1.projeto1.controller;

import java.rmi.server.UID;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exemplo1.projeto1.model.Funcionario;
import com.exemplo1.projeto1.repository.FuncionarioRepository;
import com.exemplo1.projeto1.command.Command;
import com.exemplo1.projeto1.command.CadastroCommand;

@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {
	
	private FuncionarioRepository fr;

	public FuncionarioController(FuncionarioRepository fr) {
		super();
		this.fr = fr;
	}
	
	@PostMapping
	public ResponseEntity<Funcionario> cadastrar(@RequestBody Funcionario f){
		
		Command cmd = new CadastroCommand(f, fr);
		Funcionario funcionarioCriado = cmd.executar();
		return ResponseEntity.status(201).body(funcionarioCriado);

		}}