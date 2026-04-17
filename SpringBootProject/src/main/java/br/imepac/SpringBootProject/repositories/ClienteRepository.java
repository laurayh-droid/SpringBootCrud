package br.imepac.SpringBootProject.repositories;

import br.imepac.SpringBootProject.entities.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository <Cliente, Long> {

}
