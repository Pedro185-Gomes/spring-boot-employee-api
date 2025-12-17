package com.exemplo1.projeto1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exemplo1.projeto1.model.Funcionario;


public interface FuncionarioRepository extends JpaRepository<Funcionario, String> {

	List<Funcionario> findByNome(String nome);
		
	
}
