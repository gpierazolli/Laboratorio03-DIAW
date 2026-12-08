package br.edu.pucminas.matriculas.repository;
import br.edu.pucminas.matriculas.model.Matricula; import org.springframework.data.mongodb.repository.MongoRepository;
public interface MatriculaRepository extends MongoRepository<Matricula,String> {}
