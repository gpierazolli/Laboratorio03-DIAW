# Sistema de Matrículas — LAB03 DIAW

Protótipo com Java 25, Spring Boot 4.0.0, Maven, MongoDB e React + Vite.

## Requisitos implementados
- Login por e-mail e senha com BCrypt.
- Cadastro e listagem de cursos e disciplinas.
- Matrícula/cancelamento dentro de período aberto.
- Limite de 6 disciplinas por aluno e semestre; seleção da opção de 1 a 6.
- Máximo de 60 matriculados por disciplina.
- Fechamento de semestre: disciplina com pelo menos 3 alunos fica ativa; abaixo disso é cancelada.
- Consulta do professor às disciplinas e alunos inscritos.

## Configurar MongoDB
Defina a variável `MONGODB_URI` com a URI do MongoDB Atlas. Exemplo:
`mongodb+srv://USUARIO:SENHA@cluster.mongodb.net/matriculas?retryWrites=true&w=majority`

## Executar back-end
```bash
cd backend
mvn spring-boot:run
```
API em `http://localhost:8080`.

## Executar front-end
Em outro terminal:
```bash
cd frontend
npm install
npm run dev
```
Vite inicia em `http://localhost:5173`.

## Criar usuário
POST `http://localhost:8080/api/auth/cadastro`
```json
{"nome":"Aluno Teste","email":"aluno@pucminas.br","senha":"123456","tipo":"ALUNO"}
```
Tipos sugeridos: `ALUNO`, `PROFESSOR`, `SECRETARIA`.

## Endpoints principais
- POST `/api/auth/login` e `/api/auth/cadastro`
- GET/POST/PUT/DELETE `/api/cursos`
- GET/POST/PUT/DELETE `/api/disciplinas`
- GET/POST `/api/matriculas`, DELETE `/api/matriculas/{id}`
- POST `/api/matriculas/fechar/{semestre}`
- GET/POST/PUT `/api/periodos`
- GET `/api/professores/{professorId}/disciplinas`

## Observações
Protótipo acadêmico para laboratório. Para produção, completar controle de autorização por perfil, token de sessão (JWT), validação de DTOs, tratamento de erros centralizado e notificações ao sistema de cobrança.
