package com.exemplo1.projeto1.command;

import java.util.UUID;

import com.exemplo1.projeto1.model.Funcionario;
import com.exemplo1.projeto1.repository.FuncionarioRepository;

public class CadastroCommand implements Command {
	
		
		private Funcionario f;
		private FuncionarioRepository fr;
		
		public CadastroCommand(Funcionario f, FuncionarioRepository fr) {
			super();
			this.f = f;
			this.fr = fr;
		}

		@Override
		public Funcionario executar() {
			System.out.println("Funcionario Cadastrado: " + f);
			var id = UUID.randomUUID().toString();
			f.setId(id);
			fr.save(f);
			return f;
		}}