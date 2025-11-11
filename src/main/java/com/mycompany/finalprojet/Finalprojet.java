package com.mycompany.finalprojet;

import java.util.ArrayList; // Para "listas" de peças e serviços
import java.util.Scanner;   // Para ler a digitação do usuário
import java.io.PrintWriter; // Para escrever no arquivo .txt
import java.io.IOException; // Para lidar com possíveis erros de arquivo

/**
 * Classe "molde" para uma Peça.
 * (Fora da classe principal para facilitar a organização)
 */
class Peça {
    int codigo;
    String nome;
}

/**
 * Classe "molde" para um Serviço.
 * Repare que ele "tem uma" Peça dentro dele.
 */
class Serviço {
    int codigo;
    String descricao;
    double valor;
    Peça peçaUtilizada; // Armazena o objeto Peça inteiro
}

/**
 * Classe principal que contém o menu e toda a lógica.
 */
public class Finalprojet {

    public static void main(String[] args) {
        
        // --- 1. Ferramentas Essenciais ---
        
        // O "leitor" do teclado
        Scanner scanner = new Scanner(System.in); 
        
        // Nossas "gavetas" para guardar os objetos criados
        ArrayList<Peça> listaDePeças = new ArrayList<>();
        ArrayList<Serviço> listaDeServiços = new ArrayList<>();
        
        // Variável para guardar a escolha do menu
        int opção = 0; 

        // --- 2. ESTRUTURA DE REPETIÇÃO (O Menu) ---
        // Vamos usar 'while(true)' que significa "repita para sempre"
        // A única forma de sair é usar o 'break' (na opção 4)
        
        while (true) {
            
            // Exibe o menu principal
            System.out.println("\n=== Menu Oficina ===");
            System.out.println("1 - Cadastrar Peça");
            System.out.println("2 - Cadastrar Serviço");
            System.out.println("3 - Imprimir Serviços (Tela e TXT)");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");
            
            opção = scanner.nextInt();
            scanner.nextLine(); // --> Importante: "limpa" o Enter do teclado
            
            // --- 3. ESTRUTURA CONDICIONAL (A Escolha) ---
            // 'switch' é como um 'if-else' gigante, perfeito para menus.
            // "Baseado no valor da 'opção', faça..."
            
            switch (opção) {
                
                // --- CASO 1: Cadastrar Peça ---
                case 1:
                    System.out.println("--- 1. Cadastrar Peça ---");
                    
                    // 1. Cria um objeto Peça "vazio"
                    Peça novaPeça = new Peça();
                    
                    // 2. Preenche os dados
                    System.out.print("Digite o código da peça: ");
                    novaPeça.codigo = scanner.nextInt();
                    scanner.nextLine(); // Limpa o Enter
                    
                    System.out.print("Digite o nome da peça: ");
                    novaPeça.nome = scanner.nextLine();
                    
                    // 3. Guarda na "gaveta" (lista)
                    listaDePeças.add(novaPeça);
                    
                    System.out.println("Peça '" + novaPeça.nome + "' cadastrada com sucesso!");
                    break; // Termina o 'case 1'

                // --- CASO 2: Cadastrar Serviço ---
                case 2:
                    System.out.println("--- 2. Cadastrar Serviço ---");
                    
                    // REGRA: "Não pode cadastrar serviço sem peça"
                    if (listaDePeças.isEmpty()) {
                        System.out.println("!! ERRO: Cadastre pelo menos uma PEÇA antes de cadastrar um serviço.");
                        break; // Sai do 'case 2' e volta ao menu
                    }
                    
                    // 1. Cria o objeto Serviço "vazio"
                    Serviço novoServiço = new Serviço();

                    // 2. Preenche os dados do serviço
                    System.out.print("Digite o código do serviço: ");
                    novoServiço.codigo = scanner.nextInt();
                    scanner.nextLine(); // Limpa o Enter
                    
                    System.out.print("Digite a descrição: ");
                    novoServiço.descricao = scanner.nextLine();
                    
                    System.out.print("Digite o valor: ");
                    novoServiço.valor = scanner.nextDouble();
                    scanner.nextLine(); // Limpa o Enter

                    // 3. Lógica para escolher a Peça
                    System.out.println("Peças cadastradas (Escolha uma):");
                    
                    // REPETIÇÃO 'for-each' para mostrar todas as peças
                    for (Peça p : listaDePeças) {
                        System.out.println("  -> Cód: " + p.codigo + " | Nome: " + p.nome);
                    }
                    
                    System.out.print("Digite o CÓDIGO da peça utilizada: ");
                    int codigoPeçaEscolhida = scanner.nextInt();
                    scanner.nextLine();

                    // 4. Encontrar a peça na lista
                    Peça peçaEncontrada = null; // Começa "vazio"
                    
                    // REPETIÇÃO 'for-each' para procurar a peça
                    for (Peça p : listaDePeças) {
                        if (p.codigo == codigoPeçaEscolhida) {
                            peçaEncontrada = p; // Achamos!
                            break; // Para de procurar
                        }
                    }
                    
                    // 5. REGRA: "Não pode cadastrar com peça que não existe"
                    if (peçaEncontrada == null) {
                        System.out.println("!! ERRO: Peça não encontrada. Serviço NÃO cadastrado.");
                    } else {
                        // SUCESSO!
                        novoServiço.peçaUtilizada = peçaEncontrada;
                        listaDeServiços.add(novoServiço);
                        System.out.println("Serviço de '" + novoServiço.descricao + "' cadastrado!");
                    }
                    break; // Termina o 'case 2'
                    
                // --- CASO 3: Imprimir Serviços ---
                case 3:
                    System.out.println("--- 3. Imprimir Serviços ---");
                    
                    if (listaDeServiços.isEmpty()) {
                        System.out.println("Nenhum serviço para imprimir.");
                        break;
                    }
                    
                    // Vamos usar um 'StringBuilder' para construir o texto
                    StringBuilder relatorio = new StringBuilder();
                    
                    // REPETIÇÃO para montar o texto
                    for (Serviço s : listaDeServiços) {
                        relatorio.append("---------------------------------\n");
                        relatorio.append("Serviço Cód: ").append(s.codigo).append("\n");
                        relatorio.append("Descrição: ").append(s.descricao).append("\n");
                        relatorio.append("Valor: R$ ").append(s.valor).append("\n");
                        relatorio.append("Peça Usada: ").append(s.peçaUtilizada.nome)
                                 .append(" (Cód: ").append(s.peçaUtilizada.codigo).append(")\n");
                    }
                    relatorio.append("---------------------------------\n");
                    
                    // 1. Imprimir na Tela
                    System.out.println(relatorio.toString());
                    
                    // 2. Gerar .txt
                    try (PrintWriter writer = new PrintWriter("serviços.txt")) {
                        writer.print(relatorio.toString());
                        System.out.println("\nArquivo 'serviços.txt' gerado com sucesso!");
                    } catch (IOException e) {
                        System.out.println("\n!! ERRO ao gerar arquivo .txt: " + e.getMessage());
                    }
                    
                    break; // Termina o 'case 3'
                
                // --- CASO 4: Sair ---
                case 4:
                    System.out.println("Saindo do sistema... Até logo!");
                    scanner.close(); // Fecha o leitor
                    return; // Termina o programa (sai do 'main')
                            // Também poderíamos ter usado 'System.exit(0)'
                    
                // --- 'else' do switch ---
                default:
                    System.out.println("!! Opção inválida! Por favor, digite um número de 1 a 4.");
                    break; // Termina o 'default'
            }
        }
    }
}