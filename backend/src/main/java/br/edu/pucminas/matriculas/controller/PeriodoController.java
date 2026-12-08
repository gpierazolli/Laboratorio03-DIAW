package br.edu.pucminas.matriculas.controller;
import br.edu.pucminas.matriculas.model.PeriodoMatricula; import br.edu.pucminas.matriculas.repository.PeriodoMatriculaRepository;
import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/periodos")
public class PeriodoController {
 private final PeriodoMatriculaRepository repo; public PeriodoController(PeriodoMatriculaRepository repo){this.repo=repo;}
 @GetMapping public List<PeriodoMatricula> listar(){return repo.findAll();}
 @PostMapping public PeriodoMatricula criar(@RequestBody PeriodoMatricula p){return repo.save(p);}
 @PutMapping("/{id}") public PeriodoMatricula atualizar(@PathVariable String id,@RequestBody PeriodoMatricula p){p.setId(id);return repo.save(p);}
}
