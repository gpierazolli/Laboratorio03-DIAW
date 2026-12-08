package br.edu.pucminas.matriculas.controller;
import br.edu.pucminas.matriculas.model.*; import br.edu.pucminas.matriculas.repository.*;
import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/matriculas")
public class MatriculaController {
 private final MatriculaRepository matriculas; private final DisciplinaRepository disciplinas; private final PeriodoMatriculaRepository periodos;
 public MatriculaController(MatriculaRepository m,DisciplinaRepository d,PeriodoMatriculaRepository p){matriculas=m;disciplinas=d;periodos=p;}
 @GetMapping public List<Matricula> listar(){return matriculas.findAll();}
 @PostMapping public Matricula matricular(@RequestBody Matricula m){
  if(m.getOpcao()<1||m.getOpcao()>6)throw new RuntimeException("Opção deve estar entre 1 e 6");
  if(periodos.findAll().stream().noneMatch(p->p.isAberto()&&p.getSemestre().equals(m.getSemestre())))throw new RuntimeException("Período de matrícula fechado");
  List<Matricula> doAluno=matriculas.findAll().stream().filter(x->x.getAlunoId().equals(m.getAlunoId())&&x.getSemestre().equals(m.getSemestre())&&"ATIVA".equals(x.getStatus())).toList();
  if(doAluno.size()>=6)throw new RuntimeException("Limite de 6 disciplinas atingido");
  if(doAluno.stream().anyMatch(x->x.getDisciplinaId().equals(m.getDisciplinaId())))throw new RuntimeException("Aluno já matriculado nesta disciplina");
  Disciplina d=disciplinas.findById(m.getDisciplinaId()).orElseThrow(()->new RuntimeException("Disciplina inexistente"));
  long vagasOcupadas=matriculas.findAll().stream().filter(x->x.getDisciplinaId().equals(d.getId())&&x.getSemestre().equals(m.getSemestre())&&"ATIVA".equals(x.getStatus())).count();
  if(vagasOcupadas>=60)throw new RuntimeException("Disciplina sem vagas");
  return matriculas.save(m);
 }
 @DeleteMapping("/{id}") public void cancelar(@PathVariable String id){
  Matricula m=matriculas.findById(id).orElseThrow(()->new RuntimeException("Matrícula inexistente"));
  if(periodos.findAll().stream().noneMatch(p->p.isAberto()&&p.getSemestre().equals(m.getSemestre())))throw new RuntimeException("Período de matrícula fechado");
  m.setStatus("CANCELADA");matriculas.save(m);
 }
 @PostMapping("/fechar/{semestre}") public Map<String,String> fechar(@PathVariable String semestre){
  for(Disciplina d:disciplinas.findAll()){
   long total=matriculas.findAll().stream().filter(m->m.getDisciplinaId().equals(d.getId())&&m.getSemestre().equals(semestre)&&"ATIVA".equals(m.getStatus())).count();
   d.setAtiva(total>=3); disciplinas.save(d);
  }
  periodos.findAll().stream().filter(p->p.getSemestre().equals(semestre)).forEach(p->{p.setAberto(false);periodos.save(p);});
  return Map.of("resultado","Disciplinas com menos de 3 matrículas foram canceladas; demais ativadas.");
 }
}
