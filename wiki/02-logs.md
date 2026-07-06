# Logs em Java com `@Slf4j`

Logs são fundamentais para acompanhar o comportamento da aplicação, principalmente em ambiente de produção.

Eles ajudam a entender:
- o que aconteceu
- quando aconteceu
- em qual etapa aconteceu
- e qual foi o erro, se houver

---

## O que é SLF4J

SLF4J significa *Simple Logging Facade for Java*.

Ele funciona como uma fachada de logging, permitindo que a aplicação use uma interface padrão para logs, independentemente da implementação por baixo.

No Spring Boot, o uso de logs é muito comum com apoio do Lombok através da anotação `@Slf4j`.

---

## Níveis de log

| Nível | Quando usar |
|---|---|
| `trace` | Detalhes muito específicos e profundos |
| `debug` | Informações úteis para desenvolvimento e diagnóstico |
| `info` | Fluxos normais e eventos importantes da aplicação |
| `warn` | Situações inesperadas que não quebram a aplicação |
| `error` | Falhas e exceções reais |

---

## Sem `@Slf4j`

```java
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TaskController {

    private static final Logger log = LoggerFactory.getLogger(TaskController.class);
}
```

---

## Com `@Slf4j`

```java
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TaskController {
}
```

---

## Exemplo básico de uso

```java
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class TaskController {

    @GetMapping("/tasks")
    public String listar() {
        log.info("Iniciando listagem de tasks");
        return "Lista de tasks";
    }
}
```

---

## Exemplo com diferentes níveis

```java
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class TaskController {

    @GetMapping("/tasks")
    public String listar() {
        log.trace("Entrou no método listar()");
        log.debug("Executando consulta de tasks");
        log.info("Listando tasks");
        log.warn("Consulta sem filtros");
        return "Lista de tasks";
    }
}
```

---

## Uso correto de placeholders

### Recomendado

```java
log.info("Task encontrada com id: {}", id);
```

### Evite

```java
log.info("Task encontrada com id: " + id);
```

---

## Exemplo com erro

```java
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class TaskController {

    @GetMapping("/tasks/{id}")
    public String buscarPorId(@PathVariable Long id) {
        try {
            log.info("Buscando task com id: {}", id);
            return "Task encontrada";
        } catch (Exception e) {
            log.error("Erro ao buscar task com id: {}", id, e);
            throw e;
        }
    }
}
```

---

## Exemplo com Service

```java
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public void salvarTask() {
        log.info("Iniciando salvamento de task");
        log.info("Task salva com sucesso");
    }
}
```

---

## Boas práticas

- Use `info` para eventos importantes
- Use `debug` para detalhes técnicos de apoio
- Use `warn` para situações de atenção
- Use `error` para falhas reais
- Nunca registre senhas, tokens ou dados sensíveis
- Sempre prefira placeholders com `{}` em vez de concatenação