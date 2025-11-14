package com.mycompany.finalprojet;

import java.util.Scanner;   // Para ler a digitação do usuário
import java.io.PrintWriter; // Para escrever no arquivo .txt
import java.io.IOException; // Para lidar com possíveis erros de arquivo

public class Finalprojet {

    public static void main(String[] args) {

        
        
        //limite de item
        final int limite_item = 100;

        // Vetores
        int[] peçasCodigos = new int[limite_item];
        String[] peçasNomes = new String[limite_item];
        int totalPeçasCadastradas = 0; 

        // Vetores 
        int[] serviçosCodigos = new int[limite_item];
        String[] serviçosDescricoes = new String[limite_item];
        double[] serviçosValores = new double[limite_item];
       
        int[] serviçosPeçaCodigo = new int[limite_item];
        int totalServiçosCadastrados = 0; 

   
        Scanner scanner = new Scanner(System.in);
        int opção = 0;

        
        while (true) {
            System.out.println("\n menu oficina");
            System.out.println("1 - cadastrar peça");
            System.out.println("2 - cadastrar serviço");
            System.out.println("3 - imprimir serviços (Tela e TXT)");
            System.out.println("4 - sair");
            System.out.print("Escolha uma opção: ");

            opção = scanner.nextInt();
            scanner.nextLine(); 

       
            switch (opção) {

                // Cadastrar Peça 
                case 1:
                    System.out.println("--- 1. cadastrar peça ---");
                    
                
                    if (totalPeçasCadastradas >= limite_item) {
                        System.out.println("muita peça atingida");
                        break;
                    }
                    
                    System.out.print("digite o codigo da peça: ");
                    int novoCodigoPeça = scanner.nextInt();
                    scanner.nextLine();
                    
                    System.out.print("digite o nome da peça: ");
                    String novoNomePeça = scanner.nextLine();
                    
                    
                    peçasCodigos[totalPeçasCadastradas] = novoCodigoPeça;
                    peçasNomes[totalPeçasCadastradas] = novoNomePeça;
                    
                  
                    totalPeçasCadastradas++;
                    
                    System.out.println("peça '" + novoNomePeça + "' cadastrada.");
                    break; 

                // Cadastrar Serviço 
                case 2:
                    System.out.println("--- 2. cadastrar serviço ---");
                    
                   
                    if (totalPeçasCadastradas == 0) {
                        System.out.println("erro: Cadastre pelo menos uma peça antes de cadastrar um serviço.");
                        break; 
                    }
                    
                
                    if (totalServiçosCadastrados >= limite_item) {
                        System.out.println("erro: Limite máximo de serviços atingido!");
                        break;
                    }

                    System.out.print("digite o código do serviço: ");
                    int novoCodigoServ = scanner.nextInt();
                    scanner.nextLine();
                    
                    System.out.print("digite a descrição: ");
                    String novaDescServ = scanner.nextLine();
                    
                    System.out.print("digite o valor: ");
                    double novoValorServ = scanner.nextDouble();
                    scanner.nextLine();

                  
                    System.out.println("peças cadastradas (escolha uma):");
                    
                 
                    for (int i = 0; i < totalPeçasCadastradas; i++) {
                        System.out.println("  -> Cód: " + peçasCodigos[i] + " | Nome: " + peçasNomes[i]);
                    }
                    
                    System.out.print("Digite o codigo da peça utilizada: ");
                    int peçaCodigoEscolhido = scanner.nextInt();
                    scanner.nextLine();

                
                    boolean peçaEncontrada = false;
                 
                    for (int i = 0; i < totalPeçasCadastradas; i++) {
                       
                        if (peçasCodigos[i] == peçaCodigoEscolhido) {
                            peçaEncontrada = true;
                            break; 
                        }
                    }
                    
                   
                    if (peçaEncontrada) {
                      
                        serviçosCodigos[totalServiçosCadastrados] = novoCodigoServ;
                        serviçosDescricoes[totalServiçosCadastrados] = novaDescServ;
                        serviçosValores[totalServiçosCadastrados] = novoValorServ;
                        serviçosPeçaCodigo[totalServiçosCadastrados] = peçaCodigoEscolhido; // Salva a "chave"
                        
            
                        totalServiçosCadastrados++;
                        System.out.println("serviço cadastrado com sucesso!");
                    } else {
                 
                        System.out.println("Erro: Peça com código " + peçaCodigoEscolhido + " não encontrada. Serviço NÃO cadastrado.");
                    }
                    break; 
                    
            
                case 3:
                    System.out.println("--- 3. imprimir serviços ---");
                    
                    if (totalServiçosCadastrados == 0) {
                        System.out.println("nenhum serviço para imprimir.");
                        break;
                    }
                    
               
                    StringBuilder relatorio = new StringBuilder();
                    
            
                    for (int i = 0; i < totalServiçosCadastrados; i++) {
                        
                    
                        int servCodigo = serviçosCodigos[i];
                        String servDesc = serviçosDescricoes[i];
                        double servValor = serviçosValores[i];
                        int peçaCodigo = serviçosPeçaCodigo[i];
                        
                       
                        String peçaNome = "PEÇA NÃO ENCONTRADA"; 
                        
              
                        for (int j = 0; j < totalPeçasCadastradas; j++) {
                            if (peçasCodigos[j] == peçaCodigo) {
                                peçaNome = peçasNomes[j];
                                break;
                            }
                        }
                        
                       
                        relatorio.append("---------------------------------\n");
                        relatorio.append("Serviço Cód: ").append(servCodigo).append("\n");
                        relatorio.append("Descrição: ").append(servDesc).append("\n");
                        relatorio.append("Valor: R$ ").append(servValor).append("\n");
                        relatorio.append("Peça Usada: ").append(peçaNome)
                                 .append(" (Cód: ").append(peçaCodigo).append(")\n");
                    }
                    relatorio.append("---------------------------------\n");
                    
                   
                    System.out.println(relatorio.toString());
                    
                   
                    try (PrintWriter writer = new PrintWriter("serviços.txt")) {
                        writer.print(relatorio.toString());
                        System.out.println("\n arquivo 'serviços.txt' gerado com sucesso na raiz do projeto!");
                    } catch (IOException e) {
                        System.out.println("\n erro ao gerar arquivo .txt: " + e.getMessage());
                    }
                    
                    break; 
                
              
                case 4:
                    System.out.println("saindo.");
                    scanner.close(); // Fecha o leitor
                    return; // Encerra o método 'main', fechando o programa
                            
            
                default:
                    System.out.println("!! Opção inválida! Por favor, digite um número de 1 a 4.");
                    break;
            }
        }
    }
}