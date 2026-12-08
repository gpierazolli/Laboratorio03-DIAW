package br.edu.pucminas.matriculas.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
@Document(collection="usuarios")\npublic class Usuario {
 @Id private String id;
 private String nome, email, senha, tipo;
 public Usuario() {}
 public Usuario(String nome,String email,String senha,String tipo){this.nome=nome;this.email=email;this.senha=senha;this.tipo=tipo;}
 public String getId(){return id;} public void setId(String id){this.id=id;}
 public String getNome(){return nome;} public void setNome(String nome){this.nome=nome;}
 public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
 public String getSenha(){return senha;} public void setSenha(String senha){this.senha=senha;}
 public String getTipo(){return tipo;} public void setTipo(String tipo){this.tipo=tipo;}
}
