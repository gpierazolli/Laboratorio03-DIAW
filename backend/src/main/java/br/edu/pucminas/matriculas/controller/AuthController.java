package br.edu.pucminas.matriculas.controller;
import br.edu.pucminas.matriculas.model.Usuario; import br.edu.pucminas.matriculas.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final UsuarioRepository repo; private final PasswordEncoder encoder;
 public AuthController(UsuarioRepository repo,PasswordEncoder encoder){this.repo=repo;this.encoder=encoder;}
 @PostMapping("/cadastro") public Usuario cadastro(@RequestBody Usuario u){
  u.setSenha(encoder.encode(u.getSenha())); return repo.save(u);
 }
 @PostMapping("/login") public Map<String,Object> login(@RequestBody Map<String,String> dados){
  Usuario u=repo.findByEmail(dados.get("email")).orElseThrow(()->new RuntimeException("Usuário não encontrado"));
  if(!encoder.matches(dados.get("senha"),u.getSenha())) throw new RuntimeException("Senha inválida");
  return Map.of("id",u.getId(),"nome",u.getNome(),"email",u.getEmail(),"tipo",u.getTipo(),"mensagem","Login realizado");
 }
}
