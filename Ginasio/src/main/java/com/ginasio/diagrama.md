```mermaid
classDiagram

class Funcionario {
    + idFuncionario: int
    + nomeUsuario: String
    + chaveSecreta: String
}

class Componente {
    + idComponente: int
    + tipo: String // A, B ou C
    + produzidoPor: Funcionario
}

class Produto {
    + idProduto: int
    + tipo: String // X ou Y
    + montadoPor: Funcionario
    + componentes: List<Componente>
}

class Verificacao {
    + idVerificacao: int
    + produto: Produto
    + verificadoPor: Funcionario
}

Funcionario "1" --> "*" Componente : produz
Funcionario "1" --> "*" Produto : monta
Produto "*" --> "*" Componente : composto_de
Funcionario "1" --> "*" Verificacao : verifica
Produto "1" --> "1" Verificacao : possui_verificacao
```