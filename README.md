# Mini-CRM Lead Automation (Java Console)

[Read in English](#english-version) | [Leia em Português](#versão-em-português)

---

## English Version

This is a Java-based project developed to consolidate the fundamentals of **Object-Oriented Programming (OOP)** and Software Engineering best practices. The system simulates the back-end operation of a sales funnel (CRM), managing the intake and status updates of potential customers (Leads) via the console terminal.

The project was built based on a **technical requirement specification**, simulating a software developer's real-world workflow.

### 🛠️ Technologies and Concepts Applied

- **Language:** Java (JDK 21)
- **Strict Encapsulation:** Class attributes are set to `private` to ensure data security, allowing modifications only through specific validation methods.
- **Data Structures:** Fixed-size Arrays are used for in-memory data management, combined with loop control structures (`for`) to scan collections.
- **Interactivity:** Integrated with the `Scanner` class to capture real-time user inputs directly from the terminal.

### 📌 Implemented Business Rules

1. **Automatic Initialization:** Every lead created in the system is automatically initialized with the default status `"new"`, requiring no manual input from the user.
2. **Status Validation:** The `setStats` method features a restrictive conditional structure that prevents a lead from receiving an invalid status. The only accepted values are: `new`, `inProgress`, and `gain`. Any other input is blocked, and an error message is printed to the console.
3. **Funnel Pipeline Management:** The class responsible for the pipeline dynamically monitors the array's storage limit using a counter tracker, preventing memory overflows (`ArrayIndexOutOfBoundsException`).

### 💻 Code Architecture

- `Leads.java`: The blueprint class (entity) defining the customer properties and data validation constraints.
- `Pipeline.java`: The manager class responsible for batch-storing the leads and listing the funnel status.
- `Main.java`: The controller class (orchestrator) handling the keyboard input flow, object instantiation, and final output display.

### 🚀 How to Run and Test

1. Ensure you have Java JDK installed on your machine.
2. Clone this repository or download the source code files.
3. Open the project in your preferred IDE (e.g., IntelliJ IDEA).
4. Run the `Main` class.
5. Enter the lead's name and email in the terminal when prompted, and observe the storage flow and the automated status update tests.

---

## Versão em Português

Este é um projeto desenvolvido em Java para consolidar os fundamentos de **Orientação a Objetos (POO)** e boas práticas de Engenharia de Software. O sistema simula o funcionamento back-end de um funil de vendas (CRM), gerenciando a entrada e a mudança de status de potenciais clientes (Leads) através do console.

O projeto foi desenvolvido com base em uma **especificação técnica de requisitos**, simulando o fluxo de trabalho real de um desenvolvedor de software no mercado.

### 🛠️ Tecnologias e Conceitos Aplicados

- **Linguagem:** Java (JDK 21)
- **Encapsulamento Rígido:** Atributos privados (`private`) nas classes para garantir a segurança dos dados, permitindo alterações apenas através de métodos validadores.
- **Estruturas de Dados:** Uso de Arrays fixos para o gerenciamento de dados na memória e laços de repetição (`for`) para varredura de coleções.
- **Interatividade:** Integração com a classe `Scanner` para captura de dados em tempo real diretamente via terminal de comando.

### 📌 Regras de Negócio Implementadas

1. **Inicialização Automática:** Todo lead criado no sistema nasce obrigatoriamente com o status padrão `"new"`, sem necessidade de inserção manual pelo usuário.
2. **Validação de Status (Alfândega de Dados):** O método `setStats` possui uma estrutura condicional restritiva que impede que um lead receba um status inválido. Os únicos estados aceitos são: `new`, `inProgress` e `gain`. Qualquer outra tentativa é bloqueada, exibindo uma mensagem de erro no console.
3. **Gerenciamento de Pipeline:** A classe responsável pelo funil controla dinamicamente o limite de armazenamento do array através de um contador, evitando estouro de memória (`ArrayIndexOutOfBoundsException`).

### 💻 Estrutura do Código

- `Leads.java`: Classe molde (entidade) que define as propriedades do cliente e suas regras de validação.
- `Pipeline.java`: Classe gerenciadora responsável por armazenar os leads em lote e listar o status do funil.
- `Main.java`: Classe controladora (maestro) que gerencia o fluxo de entrada do teclado, instanciação de objetos e exibição dos resultados.

### 🚀 Como Executar e Testar

1. Certifique-se de ter o Java JDK instalado na sua máquina.
2. Clone este repositório ou baixe os arquivos de código.
3. Abra o projeto em sua IDE de preferência (ex: IntelliJ IDEA).
4. Execute a classe `Main`.
5. Insira o nome e o e-mail do lead no terminal quando solicitado e observe o fluxo de armazenamento e teste automático de mudança de status.low and the automated status update tests.