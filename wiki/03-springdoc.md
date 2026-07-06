# SpringDoc OpenAPI

O SpringDoc é a forma mais simples de documentar APIs REST no Spring Boot.

Ele gera automaticamente a documentação com base nos controllers, métodos e modelos da aplicação.

---

## Conceito rápido

- **Swagger**: nome popular usado para falar de documentação de API
- **OpenAPI**: especificação oficial da documentação
- **SpringDoc**: biblioteca que integra OpenAPI ao Spring Boot

---

## Dependência

```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.3.0</version>
</dependency>
```

---

## Acessando a documentação

Depois de subir a aplicação, você pode acessar:

- `http://localhost:8080/swagger-ui.html`
- `http://localhost:8080/v3/api-docs`

---

## Exemplo simples sem anotações extras

```java
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TaskController {

    @GetMapping("/tasks")
    public List<String> listar() {
        return List.of("Task 1", "Task 2");
    }
}
```

Mesmo sem anotações adicionais, o SpringDoc já consegue interpretar o endpoint.

---

## Usando `@Tag` e `@Operation`

```java
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "Tasks", description = "Operações relacionadas às tarefas")
@RestController
public class TaskController {

    @Operation(summary = "Lista todas as tasks")
    @GetMapping("/tasks")
    public List<String> listar() {
        return List.of("Task 1", "Task 2");
    }
}
```

---

## Documentando um DTO com `@Schema`

```java
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Representa uma tarefa no sistema")
public class Task {

    @Schema(description = "Identificador da task", example = "1")
    private Long id;

    @Schema(description = "Título da task", example = "Estudar Spring Boot")
    private String title;

    @Schema(description = "Descrição da task", example = "Aula prática com SpringDoc")
    private String description;

    @Schema(description = "Status da task", example = "PENDING")
    private String status;
}
```

---

## Exemplo completo com controller documentado

```java
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@Tag(name = "Tasks", description = "Gerenciamento de tarefas")
@RestController
public class TaskController {

    @Operation(summary = "Lista todas as tasks")
    @GetMapping("/tasks")
    public List<String> listar() {
        log.info("Listando tasks");
        return List.of("Task 1", "Task 2");
    }
}
```

---

## O que o SpringDoc faz

- Lê os controllers da aplicação
- Identifica endpoints
- Gera a interface visual da documentação
- Exibe os parâmetros, respostas e modelos da API

---

## Anotações mais usadas

| Anotação | Função |
|---|---|
| `@Tag` | Agrupa endpoints por categoria |
| `@Operation` | Descreve a finalidade de um endpoint |
| `@Schema` | Documenta campos de um model |
| `@ApiResponse` | Descreve respostas possíveis |
| `@ApiResponses` | Agrupa várias respostas |

---

## Boas práticas

- Use `@Tag` para organizar os grupos de endpoints
- Use `@Operation` para deixar o comportamento claro
- Use `@Schema` para melhorar a leitura dos modelos
- Evite depender apenas do Swagger sem explicar a lógica da API