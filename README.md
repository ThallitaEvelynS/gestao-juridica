# Sistema de Gestão Jurídica e Triagem de Processos

Aplicação web full stack desenvolvida em **Java 17** e **Spring Boot** para escritórios de advocacia, permitindo o controle de processos jurídicos, captura automática de protocolo, consulta de endereço por CEP e gestão de documentos anexados, com controle de acesso por perfil de usuário.

---

## Demonstração em Vídeo
> **Observação:** Este vídeo curto demonstra um fluxo rápido utilizando o perfil **Master** (login no sistema, consulta com filtro por status e anexação de documentos). As demais funcionalidades — como o acesso com perfil **Comum**, cadastro completo com busca de CEP e bloqueio de regras de negócio — estão ilustradas nas telas abaixo.

https://github.com/user-attachments/assets/acec35f1-9ffa-4989-b299-697a87a8d523

---

## Tecnologias Utilizadas
* **Back-end:** Java 17, Spring Boot 3.4, Spring Web, Spring Data JPA, Spring Security, Bean Validation
* **Front-end:** Thymeleaf, HTML5, CSS3 (design neutro e responsivo)
* **Banco de Dados:** H2 Database (persistência local em arquivo)
* **Integração Externa:** API pública ViaCEP (preenchimento automático de endereço)

---

## Funcionalidades Principais
* **Autenticação e Controle de Acesso:** Login seguro com Spring Security diferenciando usuários **Comum** (operador) e **Master** (administrador/desenvolvedor).
* **Cadastro e Triagem de Processos:** Registro de novos casos com validação de campos obrigatórios (nome, CPF, título da ação e comarca).
* **Captura Automática:** Geração automática de protocolo único (`PROT-AAAA-XXXX`), data/hora exata do registro e identificação do usuário responsável.
* **Localização Integrada:** Consulta gratuita por CEP via API ViaCEP para preenchimento automático de rua, bairro, cidade e UF.
* **Consulta e Filtragem:** Listagem ordenada por data e filtro dinâmico por status (`Em Triagem`, `Aguardando Documento`, `Em Andamento`, `Concluído`).
* **Atualização de Andamento:** Alteração do status com regra de negócio (apenas o perfil `MASTER` pode concluir um processo).
* **Gestão de Documentos:** Upload de arquivos locais (PDF, JPG, PNG até 10 MB) categorizados por tipo (`RG/CPF`, `Comprovante de Residência`, `Procuração`, `Petição`) e download direto pelo navegador.
* **Painel de Testes (Modo Master):** Exclusão definitiva de registros e atalhos para gerar dados fictícios ou limpar a base de testes.
* **Tratamento Global de Exceções:** Interceptação de erros de negócio e limite de upload com alertas amigáveis na interface.

---

## Telas do Sistema

### 1. Tela de Login
![Tela de Login](docs/prints/01-login.jpeg)

### 2. Listagem de Processos e Painel Master
![Lista de Processos](docs/prints/02-lista-processos.jpeg)

### 3. Cadastro de Novo Processo (com Busca de CEP)
![Novo Processo](docs/prints/03-cadastro-processo.jpeg)

### 4. Detalhes do Processo e Anexação de Documentos
![Detalhes e Anexos](docs/prints/04-detalhes-anexos.jpeg)

### 5. Validação de Regra de Negócio e Exceções
![Validação de Erro](docs/prints/05-validacao-erro.jpeg)

---

## Como Executar o Projeto

1. Clone este repositório:
   ```bash
   git clone [https://github.com/ThallitaEvelynS/gestao-juridica.git](https://github.com/ThallitaEvelynS/gestao-juridica.git)

2. Abra a pasta do projeto no **IntelliJ IDEA** e aguarde o carregamento das dependências do Maven.
3. Execute a classe principal `GestaoJuridicaApplication.java`.
4. Acesse no navegador: `http://localhost:8080`

---

## Contas de Teste (Carga Inicial Automática)
| Perfil | E-mail | Senha |
| :--- | :--- | :--- |
| **Comum (Operador)** | `usuariocomum@gmail.com` | `1` |
| **Master (Admin/Dev)** | `master@gmail.com` | `1` |
  
