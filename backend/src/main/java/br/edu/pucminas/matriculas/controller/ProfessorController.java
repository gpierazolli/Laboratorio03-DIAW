package br.edu.pucminas.matriculas.controller;
import br.edu.pucminas.matriculas.model.*; import br.edu.pucminas.matriculas.repository.*;
import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/professores")
public class ProfessorController {
 private final DisciplinaRepository disciplinas; private final MatriculaRepository matriculas; private final UsuarioRepository usuarios;
 public ProfessorController(DisciplinaRepository d,MatriculaRepository m,UsuarioRepository u){disciplinas=d;matriculas=m;usuarios=u;}
 @GetMapping("/{professorId}/disciplinas") public List<Map<String,Object>> turmas(@PathVariable String professorId){
  return disciplinas.findAll().stream().filter(d->professorId.equals(d.getProfessorId())).map(d->Map.<String,Object>of("disciplina",d,"alunos",matriculas.findAll().stream().filter(m->d.getId().equals(m.getDisciplinaId())&&"ATIVA".equals(m.getStatus())).map(m->usuarios.findById(m.getAlunoId()).orElse(null)).filter(Objects::nonNull).toList())).toList();
 }
}
