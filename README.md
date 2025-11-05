# Restaurantech

### Postech ADJ - Fase 1

### Equipe:
João Antonio de Lima Passone

* [Documentação Swagger do Projeto](http://localhost:8080/swagger-ui/index.html)
* [Repositório GitHub](https://github.com/joaopassone/restaurantech)

### Como rodar o projeto
- Para execução local do projeto, clone o repositório em sua máquina local e entre no diretório do projeto.
- Instale as dependências do projeto, utilizando o comando “mvn clean install”.
- Para que a aplicação rode corretamente, deve haver um serviço docker configurado no computador, para que o container do banco de dados possa ser iniciado.
- Utilize o comando “mvn spring-boot:run” para que a aplicação possa iniciar. Ela vai automaticamente subir o container docker, juntamente com a aplicação e o endpoint da documentação do Swagger.
- Para acessar o Swagger, utilize o endpoint http://localhost:8080/swagger-ui/index.html 


