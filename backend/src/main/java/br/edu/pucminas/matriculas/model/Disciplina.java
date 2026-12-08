package br.edu.pucminas.matriculas.model;
import org.springframework.data.annotation.Id; import org.springframework.data.mongodb.core.mapping.Document;
@Document(collection="disciplinas")
public class Disciplina {
 @Id private String id; private String nome,codigo,cursoId,professorId,semestre; private int creditos,vagas=60; private boolean ativa=true;
 public Disciplina(){}
 public String getId(){return id;} public void setId(String id){this.id=id;}
 public String getNome(){return nome;} public void setNome(String nome){this.nome=nome;}
 public String getCodigo(){return codigo;} public void setCodigo(String codigo){this.codigo=codigo;}
 public String getCursoId(){return cursoId;} public void setCursoId(String cursoId){this.cursoId=cursoId;}
 public String getProfessorId(){return professorId;} public void setProfessorId(String professorId){this.professorId=professorId;}
 public String getSemestre(){return semestre;} public void setSemestre(String semestre){this.semestre=semestre;}
 public int getCreditos(){return creditos;} public void setCreditos(int creditos){this.creditos=creditos;}
 public int getVagas(){return vagas;} public void setVagas(int vagas){this.vagas=vagas;}
 public boolean isAtiva(){return ativa;} public void setAtiva(boolean ativa){this.ativa=ativa;}
}
