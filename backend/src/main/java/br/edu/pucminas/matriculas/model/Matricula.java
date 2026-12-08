package br.edu.pucminas.matriculas.model;
import org.springframework.data.annotation.Id; import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
@Document(collection="matriculas")
public class Matricula {
 @Id private String id; private String alunoId,disciplinaId,semestre; private int opcao; private String status="ATIVA"; private LocalDateTime criadaEm=LocalDateTime.now();
 public Matricula(){}
 public String getId(){return id;} public void setId(String id){this.id=id;}
 public String getAlunoId(){return alunoId;} public void setAlunoId(String alunoId){this.alunoId=alunoId;}
 public String getDisciplinaId(){return disciplinaId;} public void setDisciplinaId(String disciplinaId){this.disciplinaId=disciplinaId;}
 public String getSemestre(){return semestre;} public void setSemestre(String semestre){this.semestre=semestre;}
 public int getOpcao(){return opcao;} public void setOpcao(int opcao){this.opcao=opcao;}
 public String getStatus(){return status;} public void setStatus(String status){this.status=status;}
 public LocalDateTime getCriadaEm(){return criadaEm;} public void setCriadaEm(LocalDateTime criadaEm){this.criadaEm=criadaEm;}
}
