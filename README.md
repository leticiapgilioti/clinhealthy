# 💧 ClinHealthy — Sistema Web para Clínica

Sistema web para gestão de uma clínica de **natação, hidroginástica, pilates, fisioterapia e hidroterapia**, desenvolvido em **Java (Servlets + JSP)** com banco **PostgreSQL** no curso de ADS da **Fatec Jales**.

## ✨ Funcionalidades
- 👥 **Clientes:** cadastro, edição, exclusão e validação de CPF
- 📋 **Planos:** planos por modalidade (1x, 2x, 3x na semana ou por sessão)
- 🏊 **Turmas:** turmas por modalidade
- ✅ **Presenças:** controle de presença dos clientes nas turmas
- 💳 **Pagamentos:** registro dos pagamentos dos planos
- 📦 **Estoque:** controle de materiais da clínica

## 🛠️ Tecnologias
![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![JSP](https://img.shields.io/badge/JSP_/_Servlets-007396?style=flat-square&logo=openjdk&logoColor=white)
![Tomcat](https://img.shields.io/badge/Tomcat-F8DC75?style=flat-square&logo=apachetomcat&logoColor=black)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=flat-square&logo=postgresql&logoColor=white)
![HTML5](https://img.shields.io/badge/HTML5-E34F26?style=flat-square&logo=html5&logoColor=white)
![CSS3](https://img.shields.io/badge/CSS3-1572B6?style=flat-square&logo=css&logoColor=white)
![jQuery](https://img.shields.io/badge/jQuery-0769AD?style=flat-square&logo=jquery&logoColor=white)

## 🗂️ Organização (padrão MVC + DAO)
```
src/java/br/com/clinhealthy2/
├── model/       → classes de dados (Cliente, Plano, Turma, Pagamento...)
├── dao/         → acesso ao banco (ClienteDAO, PlanoDAO...)
├── controller/  → Servlets de cada cadastro (listar, cadastrar, carregar, excluir)
├── filter/      → filtro de requisições
└── utils/       → conexão com o banco, validação de CPF e script banco.sql
web/             → páginas JSP, CSS e JavaScript
```

## 🗄️ Banco de dados
O script `src/java/br/com/clinhealthy2/utils/banco.sql` cria as tabelas com os relacionamentos comentados:
- **1:N** modalidade → plano, modalidade → turma
- **N:N** cliente ↔ plano
- presença ligada a cliente e turma

## ▶️ Como rodar
1. Instale o **JDK 17+**, o **PostgreSQL**, o **Apache Tomcat** e o **NetBeans**
2. Crie um banco chamado `sistemaclinhealthy` e rode o `banco.sql`
3. Configure as variáveis de ambiente com o usuário e a senha do seu PostgreSQL:
   - `DB_USUARIO` (padrão: `postgres`)
   - `DB_SENHA`
4. Abra o projeto no NetBeans, adicione o driver do PostgreSQL e o JSTL nas bibliotecas e rode no Tomcat

## 👩‍💻 Autora
Feito por **Letícia** — [GitHub](https://github.com/leticiapgilioti)
