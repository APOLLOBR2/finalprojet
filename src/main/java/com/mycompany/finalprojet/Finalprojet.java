import java.util.Scanner;   // Para ler a digitação do usuário
import java.io.PrintWriter; // Para escrever no arquivo .txt
import java.io.IOException; // Para lidar com possíveis erros de arquivo

public class Finalprojet {

    public static void main(String[] args) {

        // --- 1. Definição da Estrutura de Dados ---
        
        // Definimos um limite máximo de itens que podemos cadastrar
        final int MAX_ITENS = 100;

        // Vetores paralelos para PEÇAS
        // A Peça na posição [i] terá seu código em peçasCodigos[i] e nome em peçasNomes[i]
        int[] peçasCodigos = new int[MAX_ITENS];
        String[] peçasNomes = new String[MAX_ITENS];
        int totalPeçasCadastradas = 0; // Contador de quantas peças já temos

        // Vetores paralelos para SERVIÇOS
        int[] serviçosCodigos = new int[MAX_ITENS];
        String[] serviçosDescricoes = new String[MAX_ITENS];
        double[] serviçosValores = new double[MAX_ITENS];
        // Esta é a "chave estrangeira": armazena o CÓDIGO da peça usada
        int[] serviçosPeçaCodigo = new int[MAX_ITENS];
        int totalServiçosCadastrados = 0; // Contador de serviços

        // --- 2. Ferramentas Essenciais ---
        Scanner scanner = new Scanner(System.in);
        int opção = 0;

        // --- 3. ESTRUTURA DE REPETIÇÃO (O Menu) ---
        // O loop 'while(true)' garante que o menu sempre volte a aparecer
        while (true) {
            System.out.println("\n=== Menu Oficina ===");
            System.out.println("1 - Cadastrar Peça");
            System.out.println("2 - Cadastrar Serviço");
            System.out.println("3 - Imprimir Serviços (Tela e TXT)");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");

            opção = scanner.nextInt();
            scanner.nextLine(); // "Limpa" o Enter do teclado

            // --- 4. ESTRUTURA CONDICIONAL (A Escolha) ---
            switch (opção) {

                // --- CASO 1: Cadastrar Peça ---
                case 1:
                    System.out.println("--- 1. Cadastrar Peça ---");
                    
                    // Verifica se o vetor está cheio
                    if (totalPeçasCadastradas >= MAX_ITENS) {
                        System.out.println("!! ERRO: Limite máximo de peças atingido!");
                        break;
                    }
                    
                    System.out.print("Digite o código da peça: ");
                    int novoCodigoPeça = scanner.nextInt();
                    scanner.nextLine(); // Limpa o Enter
                    
                    System.out.print("Digite o nome da peça: ");
                    String novoNomePeça = scanner.nextLine();
                    
                    // Salva os dados nos vetores paralelos, na próxima posição livre
                    peçasCodigos[totalPeçasCadastradas] = novoCodigoPeça;
                    peçasNomes[totalPeçasCadastradas] = novoNomePeça;
                    
                    // Atualiza o contador
                    totalPeçasCadastradas++;
                    
                    System.out.println("Peça '" + novoNomePeça + "' cadastrada com sucesso!");
                    break; // Termina o 'case 1'

                // --- CASO 2: Cadastrar Serviço ---
                case 2:
                    System.out.println("--- 2. Cadastrar Serviço ---");
                    
                    // REGRA: "Não pode cadastrar serviço sem alguma peça utilizada"
                    if (totalPeçasCadastradas == 0) {
                        System.out.println("!! ERRO: Cadastre pelo menos uma PEÇA antes de cadastrar um serviço.");
                        break; // Volta ao menu
                    }
                    
                    // Verifica se o vetor de serviços está cheio
                    if (totalServiçosCadastrados >= MAX_ITENS) {
                        System.out.println("!! ERRO: Limite máximo de serviços atingido!");
                        break;
                    }

                    System.out.print("Digite o código do serviço: ");
                    int novoCodigoServ = scanner.nextInt();
                    scanner.nextLine();
                    
                    System.out.print("Digite a descrição: ");
                    String novaDescServ = scanner.nextLine();
                    
                    System.out.print("Digite o valor: ");
                    double novoValorServ = scanner.nextDouble();
                    scanner.nextLine();

                    // REGRA: "Ao cadastrar um serviço deve-se exibir as peças cadastradas"
                    System.out.println("Peças cadastradas (Escolha uma):");
                    
                    // ESTRUTURA DE REPETIÇÃO 'for' para mostrar as peças
                    for (int i = 0; i < totalPeçasCadastradas; i++) {
                        System.out.println("  -> Cód: " + peçasCodigos[i] + " | Nome: " + peçasNomes[i]);
                    }
                    
                    System.out.print("Digite o CÓDIGO da peça utilizada: ");
                    int peçaCodigoEscolhido = scanner.nextInt();
                    scanner.nextLine();

                    // REGRA: "...e nem com peça que não esteja cadastrada"
                    // Precisamos validar se o código da peça existe
                    
                    boolean peçaEncontrada = false;
                    // ESTRUTURA DE REPETIÇÃO 'for' para procurar a peça
                    for (int i = 0; i < totalPeçasCadastradas; i++) {
                        // ESTRUTURA CONDICIONAL 'if' para verificar
                        if (peçasCodigos[i] == peçaCodigoEscolhido) {
                            peçaEncontrada = true;
                            break; // Achou, pode parar de procurar
                        }
                    }
                    
                    // ESTRUTURA CONDICIONAL 'if' para o resultado da busca
                    if (peçaEncontrada) {
                        // SUCESSO! Salva os dados
                        serviçosCodigos[totalServiçosCadastrados] = novoCodigoServ;
                        serviçosDescricoes[totalServiçosCadastrados] = novaDescServ;
                        serviçosValores[totalServiçosCadastrados] = novoValorServ;
                        serviçosPeçaCodigo[totalServiçosCadastrados] = peçaCodigoEscolhido; // Salva a "chave"
                        
                        // Atualiza o contador de serviços
                        totalServiçosCadastrados++;
                        System.out.println("Serviço cadastrado com sucesso!");
                    } else {
                        // FALHA!
                        System.out.println("!! ERRO: Peça com código " + peçaCodigoEscolhido + " não encontrada. Serviço NÃO cadastrado.");
                    }
                    break; // Termina o 'case 2'
                    
                // --- CASO 3: Imprimir Serviços ---
                case 3:
                    System.out.println("--- 3. Imprimir Serviços ---");
                    
                    if (totalServiçosCadastrados == 0) {
                        System.out.println("Nenhum serviço para imprimir.");
                        break;
                    }
                    
                    // Usamos StringBuilder para "construir" o texto do relatório
                    StringBuilder relatorio = new StringBuilder();
                    
                    // ESTRUTURA DE REPETIÇÃO 'for' para cada serviço
                    for (int i = 0; i < totalServiçosCadastrados; i++) {
                        
                        // 1. Pega os dados do serviço atual (i)
                        int servCodigo = serviçosCodigos[i];
                        String servDesc = serviçosDescricoes[i];
                        double servValor = serviçosValores[i];
                        int peçaCodigo = serviçosPeçaCodigo[i];
                        
                        // 2. Precisamos achar o NOME da peça a partir do CÓDIGO
                        String peçaNome = "PEÇA NÃO ENCONTRADA"; // Valor padrão
                        
                        // REPETIÇÃO ANINHADA: Procura o nome da peça
                        for (int j = 0; j < totalPeçasCadastradas; j++) {
                            if (peçasCodigos[j] == peçaCodigo) {
                                peçaNome = peçasNomes[j];
                                break;
                            }
                        }
                        
                        // 3. Monta o texto para este serviço
                        relatorio.append("---------------------------------\n");
                        relatorio.append("Serviço Cód: ").append(servCodigo).append("\n");
                        relatorio.append("Descrição: ").append(servDesc).append("\n");
                        relatorio.append("Valor: R$ ").append(servValor).append("\n");
                        relatorio.append("Peça Usada: ").append(peçaNome)
                                 .append(" (Cód: ").append(peçaCodigo).append(")\n");
                    }
                    relatorio.append("---------------------------------\n");
                    
                    // 1. Imprimir na Tela
                    System.out.println(relatorio.toString());
                    
                    // 2. Gerar .txt
                    try (PrintWriter writer = new PrintWriter("serviços.txt")) {
                        writer.print(relatorio.toString());
                        System.out.println("\nArquivo 'serviços.txt' gerado com sucesso na raiz do projeto!");
                    } catch (IOException e) {
                        System.out.println("\n!! ERRO ao gerar arquivo .txt: " + e.getMessage());
                    }
                    
                    break; // Termina o 'case 3'
                
                // --- CASO 4: Sair ---
                case 4:
                    System.out.println("Saindo do sistema... Até logo!");
                    scanner.close(); // Fecha o leitor
                    return; // Encerra o método 'main', fechando o programa
                            
                // --- 'else' do switch ---
                default:
                    System.out.println("!! Opção inválida! Por favor, digite um número de 1 a 4.");
                    break;
            }
        }
    }
}