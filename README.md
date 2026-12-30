# BarberHub

Plataforma para gerenciamento de barbearias, desenvolvida com Java e Spring Boot.

O BarberHub é um sistema de gerenciamento para barbearias, projetado para permitir que uma conta administre múltiplas barbearias, gerencie barbeiros, serviços e agendamentos.

O projeto também tem como objetivo oferecer agendamento online para clientes, sem a necessidade de criação de conta, facilitando a gestão da rotina das barbearias.

## Funcionalidades implementadas

- CRUD de contas.
- CRUD de barbearias.
- CRUD de barbeiros.
- Relacionamento entre contas e barbearias.
- Relacionamento entre barbeiros e barbearias.
- Definição de comissão por barbeiro em cada barbearia.
- Consulta dos vínculos entre barbeiros e barbearias.
- Cadastro e gerenciamento de serviços.
- Associação de serviços às barbearias.
- Criação de agendamentos.
- Validação de barbeiros, barbearias e serviços durante o agendamento.
- Verificação de conflitos de horários.
- Registro do preço e da duração do serviço no momento do agendamento.
- Gerenciamento de status dos agendamentos.

## Tecnologias

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Flyway
- Maven

## Estrutura do projeto

O projeto utiliza uma arquitetura modular, com separação de responsabilidades entre controllers, services, repositories, entities e DTOs.

Módulos atuais:

- `account`
- `barbershop`
- `barber`
- `barberbarbershop`
- `service`
- `appointment`

## Próximas implementações

- Definição dos horários de atendimento dos barbeiros.
- Cadastro de bloqueios de horários e exceções na agenda.
- Gerenciamento de clientes.
- Validação de disponibilidade antes da confirmação dos agendamentos.
- Autenticação e autorização.
- Páginas públicas para as barbearias.
- Agendamento online para clientes.
- Notificações e integração com WhatsApp.
- Relatórios gerenciais.
- Personalização das páginas das barbearias.
- Gerenciamento de planos SaaS.

## Desenvolvedor

Juliano Ferreira — [@MrBlue2041](https://github.com/MrBlue2041)
