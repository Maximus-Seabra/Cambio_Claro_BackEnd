# Câmbio Claro – API REST

API REST em **Java 17 + Spring Boot 3.3** para simulação e educação cambial.
Projeto da A3 (Spring Boot / Usabilidade, Desenvolvimento Web, Mobile e Jogos Digitais).

**Tema (FAQ do Banco Central – "Câmbio e Capital Internacional"):** ajudar o consumidor a entender o que é câmbio e taxa de câmbio, comparar quanto custa comprar moeda estrangeira (cotação + spread + IOF) em espécie, cartão ou conta global, e planejar metas de viagem.

## Integrantes

| Nome | RA |
|------|------------------|
| _Guilherme Souza Dos Santos_ | _172511565_ |
| _Cauã Dolatto Grinfelder_ | _1725110677_ |
| _Caio Luan de Camargo_ | _172514862_ |
| _Maximus Seabra Toledo_ | _1725110650_ |

## Tecnologias

- Java 17, Spring Boot 3.3.5 (Web, Data JPA/Hibernate, Validation)
- MySQL 8
- Maven, Lombok
- Aplicação Web (HTML/CSS/JS) e Android: repositórios separados (consomem esta API)

## Arquitetura (MVC em camadas)

```
com.cambioclaro
├── model        Entidades JPA (+ validações)
├── repository   Spring Data JPA
├── service      Regras de negócio (BaseService = CRUD genérico)
├── controller   Rotas REST (BaseController = CRUD genérico)
├── exception    Erros padronizados em JSON
└── config       CORS e carga inicial de dados
```

## Entidades e relacionamentos

```
Usuario 1──N Simulacao N──1 Moeda 1──N Cotacao
Usuario 1──N MetaViagem N──1 Moeda
ArtigoEducativo (conteúdo educativo baseado na FAQ do BC)
```

## Como executar

**Pré-requisitos:** JDK 17+, Maven 3.9+ e MySQL 8 rodando na porta 3306.

1. Clone o repositório.
2. Defina o usuário/senha do MySQL (padrão: `root` / `root`):
   - Linux/macOS: `export DB_USER=root DB_PASSWORD=suasenha`
   - Windows (PowerShell): `$env:DB_USER="root"; $env:DB_PASSWORD="suasenha"`
3. Rode:
   ```
   mvn spring-boot:run
   ```
4. A API sobe em `http://localhost:8080`. O banco `cambio_claro` e as tabelas são criados automaticamente, e são carregadas 4 moedas e 5 artigos educativos.

**Importante:** cadastre ao menos uma cotação por moeda (POST `/api/cotacoes`) antes de criar simulações. Os valores de cotação não são pré-cadastrados porque mudam todo dia; consulte a cotação em bcb.gov.br. A alíquota de IOF usada nas simulações fica em `application.properties` (`cambio.iof.*`) e deve ser conferida com a regra vigente.

### Acesso pelo Android / outros dispositivos

- Emulador Android: use `http://10.0.2.2:8080`.
- Celular físico: use o IP da máquina na rede (ex.: `http://192.168.0.10:8080`), na mesma rede Wi-Fi, e libere a porta 8080 no firewall.
- Aplicação Web: `http://localhost:8080`. O CORS já está liberado para `/api/**`.

## Endpoints

Todas as entidades têm o CRUD padrão:

| Método | Rota | Ação |
|--------|------|------|
| GET | `/api/{recurso}` | Lista |
| GET | `/api/{recurso}/{id}` | Detalhe |
| POST | `/api/{recurso}` | Cria (201) |
| PUT | `/api/{recurso}/{id}` | Atualiza |
| DELETE | `/api/{recurso}/{id}` | Exclui (204) |

Recursos: `usuarios`, `moedas`, `cotacoes`, `simulacoes`, `metas`, `artigos`.

Rotas extras:

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/api/cotacoes/moeda/{moedaId}` | Histórico de cotações da moeda |
| GET | `/api/cotacoes/moeda/{moedaId}/ultima` | Cotação mais recente |
| GET | `/api/simulacoes/usuario/{usuarioId}` | Simulações do usuário |
| GET | `/api/metas/usuario/{usuarioId}` | Metas do usuário |
| GET | `/api/artigos/categoria/{categoria}` | Artigos por categoria |

### Exemplos (JSON)

**Usuário** – `POST /api/usuarios`
```json
{ "nome": "Maria Silva", "email": "maria@email.com" }
```

**Cotação** – `POST /api/cotacoes` (valores de exemplo, use a cotação do dia)
```json
{ "moeda": { "id": 1 }, "valorCompra": 5.00, "valorVenda": 5.10, "dataCotacao": "2026-11-24" }
```

**Simulação** – `POST /api/simulacoes` (o servidor calcula cotação, spread, IOF e total)
```json
{
  "usuario": { "id": 1 },
  "moeda": { "id": 1 },
  "formaPagamento": "CARTAO",
  "valorMoeda": 500,
  "spreadPercentual": 2.0
}
```
`formaPagamento`: `ESPECIE`, `CARTAO` ou `CONTA_GLOBAL`.

**Meta de viagem** – `POST /api/metas`
```json
{
  "usuario": { "id": 1 },
  "moeda": { "id": 2 },
  "destino": "Lisboa",
  "valorMeta": 2000,
  "valorGuardadoReais": 3000,
  "dataViagem": "2027-07-15"
}
```

**Artigo** – `POST /api/artigos`
```json
{ "pergunta": "O que é câmbio?", "categoria": "Câmbio", "resposta": "..." }
```

### Respostas de erro (padrão JSON)

```json
{ "timestamp": "...", "status": 400, "erro": "Bad Request",
  "mensagem": "Dados inválidos. Verifique os campos informados.",
  "campos": { "email": "E-mail inválido" } }
```

| Status | Quando |
|--------|--------|
| 400 | Validação de campos / JSON inválido |
| 404 | Registro não encontrado |
| 409 | Registro em uso por outro cadastro (ao excluir) ou valor duplicado |
| 422 | Regra de negócio (ex.: simular sem cotação cadastrada) |

## Próximos passos do projeto

- Repositório da **aplicação Web** (HTML/CSS/JS com `fetch`).
- Repositório do **aplicativo Android** (Kotlin/Java + Retrofit).
