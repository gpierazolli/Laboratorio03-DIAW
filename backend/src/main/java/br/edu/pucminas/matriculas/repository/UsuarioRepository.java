package br.edu.pucminas.matriculas.repository;
import br.edu.pucminas.matriculas.model.Usuario; import org.springframework.data.mongodb.repository.MongoRepository; import java.util.Optional;
public interface UsuarioRepository extends MongoRepository<Usuario,String>{Optional<Usuario> findByEmail(String email);}
