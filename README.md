# Atividade da aula 8 de Java
Nome: Riquelme Santos da Mata  
Turma: CCPH2

## Documentação da atividade realizada na aula 8
A atividade é uma continuação da atividade 7, onde precisamos aplicar o conceito de classe abstrata no projeto pessoal.

### Repositório model
A classe Pet foi classificada como classe abstrata, assim ela não será instanciada e um objeto genérico não será definido. 
```
public abstract class Pet {
    //conteúdo da classe
}
```
Na mesma classe, o método *emitirSom()* foi definido como um método abstrato, assim ele obrigatoriamente será utilizado nas classes filhas.
```
public abstract String emitirSom();
```
### Exibindo os resultados
<img src="resultado.png" width=400 height=198,11 alt="Diagrama Astah">

### Diagrama - ASTAH
<img src="diagrama8_img.png" width=500 height=426,59 alt="Diagrama Astah">

### Perguntas de reflexão
"No nosso loop for (Veiculo veiculo : frota), a variável veiculo é do tipo genérico Veiculo. Se esquecêssemos de criar o método calcularAutonomia() lá na classe mãe Veiculo, nós conseguiríamos chamá-lo dentro do loop, mesmo sabendo que ele existe dentro do Carro e da Moto? Por que o contrato precisa existir na base da hierarquia?"

Resposta: Não. Não. Veículo é um conceito abstrato que existe para agrupar características comuns — o que existe concretamente são carros, motos, caminhões. No código, a mesma lógica se aplica.

---

"Por que, então, no código, precisamos EXPLICITAMENTE dizer ao Java que Veiculo é abstract? Por que ele não deduz isso sozinho?"

Resposta: Porque o Java não conhece suas regras de negócio. Ele enxerga sintaxe, não intenção. O abstract é a forma de comunicar ao compilador — e à sua equipe — que aquela classe existe só como molde.

---

"Se esquecermos de colocar abstract, qual o risco que corremos? Alguém pode criar new Veiculo() e quebrar a lógica do nosso sistema?""

Resposta: Sem abstract, new Veiculo() compila normalmente. Você cria um objeto sem significado real, com comportamento genérico ou incompleto, e o sistema não quebra na hora — ele se comporta errado. Bug silencioso, descoberto tarde, no pior momento.
