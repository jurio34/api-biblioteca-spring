![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring](https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=Hibernate&logoColor=white)

Essa é uma API Rest desenvolvida para gerenciar e automatizar os processos de uma biblioteca, contendo o gerenciamento de acervo, usuários e o controle dos empréstimos e devoluções.

-- Tecnologias e Ferramentas:
-Java 17
-SpringBoot 3+
-PostgreSQL
-Filtros personalizados de autenticação(apenas para aprendizado) , e criptografia de senhas com o BCrypt
-SpringDataJPA/Hibernate

Abaixo segue a modelagem de dados que dispus para o Banco de Dados:

-- Modelo Conceitual:
![Modelo Conceitual](./assets/ModeloConceitual.png)

-- Modelo Relacional:
![Modelo Relacional](./assets/ModeloRelacional.png)

-- Funcionalidades

Gerenciamento de Livros:
- CRUD completo para a organização interna do acervo.
- Verificação automática da disponibilidade.

Usuários:
- Cadastro de usuários com autenticação segura
- Proteção de Rotas via Filtro de Segurança

Controle de Empréstimos (Regras de Negócio)
- **Trava de Disponibilidade**: Um livro não pode ser emprestado se já houver um empréstimo ativo para ele.
- **Cálculo de Atraso**: Lógica implementada para verificar se a devolução ocorreu no prazo estipulado, se não gera um aviso de devolução atrasada.

Como Executar o Projeto

1. **Clone o repositório:**
   ```bash
   git clone [https://github.com/jurio34/api-biblioteca-spring.git](https://github.com/jurio34/api-biblioteca-spring.git)
2. **Configure o PostgreSQL**
- No arquivo `src/main/resources/application.properties`, ajuste as linhas:
     ```properties
     spring.datasource.url=jdbc:postgresql://localhost:5432/biblioteca
     spring.datasource.username=seu_usuario
     spring.datasource.password=sua_senha
     ```
E pronto, tudo deverá rodar tranquilamente.

Desenvolvido por Guilherme Tavares Gomes, conecte-se comigo pelo [LinkedIn]: (https://www.linkedin.com/in/guilherme-tavares-1b49702a4/)