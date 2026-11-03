# BarberHub

Plataforma para gerenciamento de barbearias, desenvolvida com Java e Spring Boot.

O projeto permite que uma conta gerencie múltiplas barbearias, cadastre barbeiros e defina os vínculos entre eles. A proposta é desenvolver também o gerenciamento de serviços, clientes e agendamentos.

## Funcionalidades implementadas

- CRUD de contas.
- CRUD de barbearias.
- CRUD de barbeiros.
- Relacionamento entre contas e barbearias.
- Relacionamento entre barbeiros e barbearias.
- Definição de comissão por barbeiro em cada barbearia.
- Consulta dos vínculos entre barbeiros e barbearias.

## Tecnologias

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Flyway
- Maven

## Estrutura

O projeto utiliza uma organização por módulos, com separação entre controllers, services, repositories, entities e DTOs.

Módulos atuais:

- `account`
- `barbershop`
- `barber`
- `barberbarbershop`

## Próximas implementações

- Cadastro de serviços.
- Cadastro de clientes.
- Agendamentos.
- Disponibilidade e horários dos barbeiros.
- Autenticação e autorização.
- Páginas públicas para as barbearias.
- Personalização das páginas.
- Gerenciamento de planos SaaS.

## Desenvolvedor

Juliano Ferreira — [@MrBlue2041](https://github.com/MrBlue2041)

