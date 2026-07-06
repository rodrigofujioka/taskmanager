# Lombok no Java

O Lombok é uma biblioteca que reduz código repetitivo em Java, gerando automaticamente métodos como getters, setters, construtores, `toString`, `equals`, `hashCode` e muito mais.

A ideia principal é deixar a classe mais limpa e focada na regra de negócio.

---

## Principais anotações do Lombok

| Anotação | O que faz |
|---|---|
| `@Getter` | Gera os métodos getters automaticamente |
| `@Setter` | Gera os métodos setters automaticamente |
| `@NoArgsConstructor` | Gera um construtor vazio |
| `@AllArgsConstructor` | Gera um construtor com todos os atributos |
| `@RequiredArgsConstructor` | Gera construtor com atributos `final` |
| `@ToString` | Gera o método `toString()` |
| `@EqualsAndHashCode` | Gera `equals()` e `hashCode()` |
| `@Data` | Junta `@Getter`, `@Setter`, `@ToString`, `@EqualsAndHashCode` e `@RequiredArgsConstructor` |
| `@Builder` | Permite criar objetos com padrão Builder |
| `@Slf4j` | Cria automaticamente o logger da classe |

---

## Exemplo sem Lombok

```java
public class Task {

    private Long id;
    private String title;
    private String description;
    private String status;

    public Task() {
    }

    public Task(Long id, String title, String description, String status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
```

---

## Exemplo com Lombok

```java
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {

    private Long id;
    private String title;
    private String description;
    private String status;
}
```

---

## Exemplo usando apenas `@Getter` e `@Setter`

```java
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Task {

    private Long id;
    private String title;
    private String description;
    private String status;
}
```

---

## Exemplo usando `@Builder`

```java
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Task {

    private Long id;
    private String title;
    private String description;
    private String status;
}
```

### Uso do Builder

```java
Task task = Task.builder()
        .id(1L)
        .title("Estudar Spring Boot")
        .description("Aula prática com Lombok")
        .status("PENDING")
        .build();
```

---

## Exemplo usando `@RequiredArgsConstructor`

```java
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
}
```

---

## Quando usar cada anotação

- `@Getter` e `@Setter` quando você quer controle mais explícito
- `@Data` em classes simples como DTOs e modelos de apoio
- `@Builder` quando a criação do objeto precisa ser mais legível
- `@RequiredArgsConstructor` para injeção de dependência com campos `final`

---

## Boas práticas

- Evite usar `@Data` em entidades JPA sem avaliar o contexto
- Prefira anotações mais específicas quando a classe tiver comportamento sensível
- Use Lombok para reduzir código mecânico, não para esconder regras de negócio