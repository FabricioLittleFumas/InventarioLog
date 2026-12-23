# API de inventário

Use a base `/APIInventarioDevices` com o token Bearer do sistema.
Cada recurso aceita POST e GET na coleção e GET, PUT e DELETE em `/{id}`.
O PUT substitui os campos editáveis. O ID da URL prevalece. A listagem usa
`?page=0&size=20`, com até 100 itens por página.

## Sequência para registrar uma coleta

1. POST `/computadores` com `{"nome":"REUNIAO","fabricante":"LENOVO","modelo":"81G7"}`.
2. Cadastre, se necessário, os vínculos em `/usuarios-inventario` (login e dominio),
   `/setores` (nome e setorPaiId opcional) e `/sistemas-operacionais` (nome).
3. POST `/inventarios` com o ID retornado no primeiro passo. Exemplo para ID 1

```json
{"computadorId":1,"dataColeta":"2026-12-14T14:11:06","memoriaTotalGb":3.91}
```

4. Envie os componentes para `/processadores`, `/memorias-ram`, `/discos`,
   `/monitores`, `/mouses` e `/teclados` com o inventarioId recebido.
   Exemplo para discos com inventário 7

```json
{"inventarioId":7,"tipoDisco":"SSD","modelo":"SSD 256GB","capacidadeGb":238.47}
```

5. POST `/softwares` com `{"nome":"Spark"}`. Vincule o ID retornado em
   `/inventario-softwares` com `{"inventarioId":7,"softwareId":2,"versao":"2.8.3.960"}`.

Consulte o histórico em `/inventarios?computadorId=1` e os componentes ou
instalações com `?inventarioId=7`. Cada requisição possui sua própria transação.
Excluir um inventário exclui os componentes e vínculos de software dessa coleta.
O catálogo de softwares permanece. Um computador com histórico não pode ser excluído.

## Testes

Use um banco PostgreSQL exclusivo de testes. A inicialização aplica migrações e
pode criar a conta administrativa. Configure SPRING_DATASOURCE_URL,
SPRING_DATASOURCE_USERNAME e SPRING_DATASOURCE_PASSWORD antes de executar no PowerShell.

```powershell
$env:INVENTARIO_TEST_DB = 'true'
.\mvnw.cmd clean test
```

Os testes MockMvc exercitam os controllers sem os filtros JWT.
