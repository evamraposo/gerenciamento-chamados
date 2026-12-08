# API REST - Gerenciamento de Chamados

## Sobre o projeto

API REST desenvolvida em Java e Spring Boot
para gerenciamento de chamados de suporte técnico.

A aplicação permite cadastrar, consultar, atualizar, deletar e filtrar
chamados, além de identificar situações prioritárias
e apresentar um resumo dos atendimentos.

## Tecnologias utilizadas

- Java
- Spring Boot
- Maven
- Spring Data JPA
- Hibernate
- PostgreSQL
- JSON
- API REST

## Funcionalidades

- Listar todos os chamados.
- Consultar chamado por ID.
- Filtrar chamados por setor.
- Filtrar chamados por prioridade.
- Buscar chamados pelo título.
- Listar chamados críticos.
- Consultar resumo por status.
- Cadastrar novos chamados.
- Atualizar chamados existentes.
- Deletar chamados.

## Estrutura da aplicação

- Model: contém a entidade Chamado, que representa os dados armazenados no banco de dados.

- Controller: recebe e processa as requisições HTTP, disponibilizando os endpoints da API.

- Repository: responsável pelo acesso e manipulação dos dados no PostgreSQL, utilizando Spring Data JPA.

- DTO: define os objetos utilizados para receber e retornar dados nas requisições da API.

- Enums: definem os valores permitidos para prioridade e status dos chamados.

- Config: contém a configuração de inicialização dos dados, incluindo o cadastro dos chamados fictícios.
  
## Análise técnica

### Alterações realizadas em relação ao Trabalho 01

No Trabalho 01, os chamados eram armazenados em uma lista em memória (ArrayList), ou seja, os dados existiam apenas enquanto a aplicação estava em execução. Quando a aplicação era encerrada, os dados armazenados eram perdidos.

No Trabalho 02, essa estrutura foi substituída por um banco de dados PostgreSQL, permitindo que os chamados sejam armazenados de forma persistente. Para isso, foram utilizados o Spring Data JPA e o Hibernate, responsáveis por facilitar a comunicação entre a aplicação Java e o banco de dados.

Também foram adicionadas as operações de atualização (PUT) e exclusão (DELETE), além da implementação de DTOs para organizar a entrada e a saída de dados da API.

### Utilização do Spring Data JPA e Repository

O Spring Data JPA foi utilizado para facilitar o acesso e a manipulação dos dados no banco de dados, evitando a necessidade de escrever manualmente comandos SQL para as operações mais comuns.

Foi criada a interface ChamadoRepository, que estende JpaRepository<Chamado, Long>. A partir dessa extensão, a aplicação passou a ter acesso a métodos prontos, como save(), findAll(), findById(), delete() e count().

Além desses métodos, foram definidos métodos de consulta personalizados, como a busca de chamados por setor, prioridade e título. O Spring Data JPA interpreta os nomes desses métodos e gera automaticamente as consultas necessárias.

Dessa forma, o Repository substituiu a manipulação direta da lista em memória, passando a realizar as operações diretamente no banco de dados.

### Persistência dos chamados no PostgreSQL

O PostgreSQL foi utilizado como sistema gerenciador de banco de dados para armazenar os chamados de forma permanente.

A conexão entre a aplicação e o banco de dados é configurada no arquivo application.properties, onde são informados o endereço do banco, o nome do banco de dados, o usuário e a senha.

A classe Chamado foi transformada em uma entidade JPA por meio da anotação @Entity. Seus atributos são mapeados para as colunas da tabela chamados, e o atributo id é definido como chave primária utilizando as anotações @Id e @GeneratedValue.

Quando um chamado é cadastrado ou atualizado, o Repository utiliza o Hibernate para executar as operações necessárias no PostgreSQL. Assim, os dados permanecem armazenados mesmo depois que a aplicação é encerrada ou reiniciada.

Também foi implementada uma rotina de inicialização que cadastra dez chamados fictícios quando a tabela está vazia. A verificação evita que os mesmos registros sejam inseridos novamente a cada inicialização da aplicação.

### Diferença entre entidade JPA e DTO

A entidade JPA representa os dados que serão armazenados no banco de dados. No projeto, essa representação é feita pela classe Chamado, que possui os atributos correspondentes às colunas da tabela, além das anotações utilizadas pelo JPA para realizar o mapeamento.

Já os DTOs (Data Transfer Objects) são utilizados para transportar dados entre o cliente e a API, sem expor diretamente a entidade do banco de dados.

Foram criados três DTOs:

ChamadoRequestDTO: recebe os dados enviados pelo cliente nas operações de cadastro e atualização.

ChamadoResponseDTO: define os dados que serão retornados pela API nas respostas.

ChamadoResumoDTO: organiza os dados retornados pelo endpoint GET /chamados/resumo, apresentando a quantidade de chamados abertos, em andamento, resolvidos e o total de chamados cadastrados.

Essa separação permite controlar quais informações são recebidas e retornadas pela API, mantendo a entidade responsável pela representação dos dados persistidos.

### Operações de atualização e exclusão

Além das operações já existentes no Trabalho 01, foram implementados dois novos endpoints:

Atualização (PUT):

O endpoint PUT /chamados/{id} permite atualizar os dados de um chamado existente. Primeiro, a aplicação utiliza o método findById() do Repository para localizar o chamado pelo identificador informado.

Caso o chamado exista, seus atributos são atualizados com os dados recebidos pelo ChamadoRequestDTO. Em seguida, o método save() é utilizado para persistir as alterações no banco de dados.

Se o identificador não corresponder a nenhum chamado cadastrado, a API retorna o status HTTP 404 (Not Found).

Exclusão (DELETE):

O endpoint DELETE /chamados/{id} permite excluir um chamado pelo seu identificador. A aplicação primeiro verifica se o registro existe utilizando findById(). Caso exista, o método delete() do Repository realiza sua exclusão do banco de dados.

Se o chamado não for encontrado, a API retorna HTTP 404 (Not Found). Quando a exclusão é realizada com sucesso, retorna HTTP 204 (No Content), indicando que a operação foi concluída sem a necessidade de retornar um corpo na resposta.

## Evidências dos testes

Dentro do repositório há uma pasta evidencias_testes que contêm um arquivo PDF com as evidências dos testes realizados. 

## Como executar

Primeiramente, é necessário clonar o repositório do projeto para o ambiente local. Para isso, utilize o comando:

git clone URL_DO_REPOSITORIO

Em seguida, acesse a pasta do projeto:

cd chamados

Após essa etapa, é necessário ter o Java, o Maven e o PostgreSQL disponíveis no ambiente.

Primeiramente, deve-se criar um banco de dados PostgreSQL com o nome mata76 e configurar as informações de conexão no arquivo src/main/resources/application.properties:
spring.datasource.url=jdbc:postgresql://localhost:5432/mata76
spring.datasource.username=mata76
spring.datasource.password=mata76

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
O parâmetro spring.jpa.hibernate.ddl-auto=update permite que o Hibernate atualize a estrutura das tabelas de acordo com o mapeamento das entidades, sem apagar os dados existentes.

Com o banco de dados em execução e as configurações realizadas, a aplicação pode ser iniciada pelo terminal, na pasta raiz do projeto, utilizando o comando:
./mvnw spring-boot:run
Após a inicialização, a API estará disponível na porta 8080, podendo ser acessada por ferramentas como o Postman para testar os endpoints.

Para utilizar o projeto em outro ambiente, é necessário garantir que o PostgreSQL esteja em execução, que o banco de dados tenha sido criado e que as credenciais configuradas no arquivo application.properties correspondam às utilizadas nesse ambiente.

## Integrante

Eva Marina Gomes Raposo
