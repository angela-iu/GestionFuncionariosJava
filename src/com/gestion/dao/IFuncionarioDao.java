package com.gestion.dao;

import com.gestion.model.Funcionario;

// Aquí le digo que el CRUD será específicamente para la clase Funcionario
public interface IFuncionarioDao extends ICrud<Funcionario> {
}