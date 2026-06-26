## EventosTech API 🚀

API de backend robusta para gerenciamento de eventos, desenvolvida para entregar listagens dinâmicas, cadastro, busca e paginação de eventos para aplicações mobile ou web.

## 💡 Sobre o Projeto
O sistema foi projetado para atuar como o cérebro de um app de eventos, permitindo:

Listagem: Recuperar os próximos eventos com paginação otimizada.

Cadastro: Criação segura de novos eventos com upload de imagens.

Busca: Filtros eficientes para localização de eventos.

## 🏗️  Arquitetura em Nuvem
A aplicação utiliza uma arquitetura em camadas na AWS para garantir performance e segurança:

![Diagrama da Arquitetura](assets/ArquiteturaderedesAWS.png)

* **Computação (EC2):** Servidor rodando em ambiente Linux (Systemd) na sub-rede pública.
* **Banco de Dados (RDS):** PostgreSQL isolado em sub-rede privada, acessado apenas pela instância EC2.
* **Armazenamento (S3):** Bucket gerenciado externamente para armazenamento escalável de mídias.

## 🛠️ Tecnologias
Backend: Java 17, Spring Boot, Spring Data JPA.

Infraestrutura: AWS (EC2, RDS PostgreSQL, VPC, S3).

Deploy: Integração contínua (Git), Systemd para persistência de processos.

## 📊 Evidências da Infraestrutura
Para garantir a segurança e a escalabilidade, o projeto foi estruturado em uma VPC com isolamento de rede entre a camada de aplicação e o banco de dados. Abaixo, os prints das configurações realizadas:

1. Topologia da VPC
   Aqui podemos ver a configuração da VPC, incluindo a separação das sub-redes e as tabelas de rotas que garantem o fluxo correto do tráfego.
   ![Diagrama da Arquitetura](assets/vpc.png)


2. Instância EC2 (Camada de Aplicação)
   Instância configurada e rodando o serviço da API de forma persistente através do systemd.
   ![Diagrama da Arquitetura](assets/ec2.png)


3. Banco de Dados RDS (Camada Privada)
   Configuração do banco PostgreSQL, posicionado em sub-rede privada, sem exposição direta à internet.
   ![Diagrama da Arquitetura](assets/rds.png)


4.  Código usando as melhores praticas
   ![Diagrama da Arquitetura](assets/java.png)

5. Chamada GET real funcionado na AWS
   ![Diagrama da Arquitetura](assets/get.png)


6. Terminal SSH Com Tunel para EC2
![Diagrama da Arquitetura](assets/ssh.png)