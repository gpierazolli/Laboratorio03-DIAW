package br.edu.pucminas.matriculas.controller;
import br.edu.pucminas.matriculas.model.Disciplina; import br.edu.pucminas.matriculas.repository.DisciplinaRepository;
import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/disciplinas")
public class DisciplinaController {
 private final DisciplinaRepository repo; public DisciplinaController(DisciplinaRepository repo){this.repo=repo;}
 @GetMapping public List<Disciplina> listar(){return repo.findAll();}
 @PostMapping public Disciplina criar(@RequestBody Disciplina d){d.setVagas(60);return repo.save(d);}
 @PutMapping("/{id}") public Disciplina atualizar(@PathVariable String id,@RequestBody Disciplina d){d.setId(id);return repo.save(d);}
 @DeleteMapping("/{id}") public void excluir(@PathVariable String id){repo.deleteById(id);}
}
