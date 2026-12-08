package br.edu.pucminas.matriculas.controller;
import br.edu.pucminas.matriculas.model.Curso; import br.edu.pucminas.matriculas.repository.CursoRepository;
import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/cursos")
public class CursoController {
 private final CursoRepository repo; public CursoController(CursoRepository repo){this.repo=repo;}
 @GetMapping public List<Curso> listar(){return repo.findAll();}
 @PostMapping public Curso criar(@RequestBody Curso c){return repo.save(c);}
 @PutMapping("/{id}") public Curso atualizar(@PathVariable String id,@RequestBody Curso c){c.setId(id);return repo.save(c);}
 @DeleteMapping("/{id}") public void excluir(@PathVariable String id){repo.deleteById(id);}
}
