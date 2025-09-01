# email-api

API REST para simulação de envio de e-mails, com adaptação dinâmica de DTO conforme configuração (AWS/OCI), validação de dados e tratamento de erros.

## Tecnologias Utilizadas
- Java 17
- Spring Boot 3.2.5 (Web, Validation, Test)
- Maven
- Jackson Databind
- JUnit 5

## Estrutura do Projeto
- `controller/EmailController.java`: expõe o endpoint REST `/api/emails`
- `service/EmailService.java`: lógica de adaptação e simulação de envio
- `dto/EmailRequestDTO.java`, `EmailAwsDTO.java`, `EmailOciDTO.java`: objetos de transferência de dados
- `exception/GlobalExceptionHandler.java`: tratamento global de erros
- `test/`: testes unitários para controller e service

## Como Executar

1. Compile e rode:
    ```sh
    mvn clean install
    mvn spring-boot:run
    ```
2. Acesse o endpoint:
    - POST `/api/emails`
    - Body (JSON):
       ```json
       {
          "recipientEmail": "destino@email.com",
          "recipientName": "Destinatário",
          "senderEmail": "remetente@email.com",
          "subject": "Assunto",
          "content": "Mensagem"
       }
       ```

## Validações
- Todos os campos são obrigatórios.
- E-mails validados com formato.
- Tamanhos máximos definidos por campo.

## Tratamento de Erros
- Campos inválidos: HTTP 400 + mensagem amigável.
- Erros inesperados: HTTP 500 + mensagem padrão.

## Testes
- Execute `mvn test` para rodar todos os testes automatizados.

## Como alterar a integração (AWS/OCI)
No `application.properties`, defina:
```
mail.integracao=AWS
```
ou
```
mail.integracao=OCI
```

---

> Gerado automaticamente por GitHub Copilot.
# Email API

API REST para simulação de envio de e-mails, adaptando o objeto de entrada para AWS ou OCI conforme configuração.

## Como executar

1. Certifique-se de ter Java 17 e Maven instalados.
2. No terminal, execute:

   mvn spring-boot:run

3. Acesse o endpoint:

   POST http://localhost:8080/api/emails

   Exemplo de JSON:
   {
     "recipientEmail": "destinatario@email.com",
     "recipientName": "Destinatário Teste",
     "senderEmail": "remetente@email.com",
     "subject": "Assunto do Email",
     "content": "Conteúdo do email"
   }

4. Para alternar entre AWS e OCI, altere o valor de `mail.integracao` em `application.properties`.

## Retornos
- 204: Sucesso
- 400: Erro de validação ou requisição
- 500: Erro interno

## Observações
- O envio real de e-mail não é realizado, apenas simulado e impresso no console.
