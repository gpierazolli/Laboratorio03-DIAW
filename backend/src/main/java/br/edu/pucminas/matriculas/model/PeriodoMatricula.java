package br.edu.pucminas.matriculas.model;
import org.springframework.data.annotation.Id; import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDate;
@Document(collection="periodos")
public class PeriodoMatricula {
 @Id private String id; private String semestre; private LocalDate inicio,fim; private boolean aberto;
 public PeriodoMatricula(){}
 public String getId(){return id;} public void setId(String id){this.id=id;}
 public String getSemestre(){return semestre;} public void setSemestre(String semestre){this.semestre=semestre;}
 public LocalDate getInicio(){return inicio;} public void setInicio(LocalDate inicio){this.inicio=inicio;}
 public LocalDate getFim(){return fim;} public void setFim(LocalDate fim){this.fim=fim;}
 public boolean isAberto(){return aberto;} public void setAberto(boolean aberto){this.aberto=aberto;}
}
