// Certifique-se que este nome condiz com sua pasta

import java.util.Scanner;

public class indutancia {
    private Scanner s;
    private double indutancia;
    private double permeabilidadeNucleo;
    
    // Construtor
    public indutancia() {
        this.s = new Scanner(System.in);
        this.indutancia = 0;
        this.permeabilidadeNucleo = 0;
    }
    
    /**
     * Calcula a indutancia de um indutor considerando o tipo de nucleo
     * Formula: L = (mu * N^2 * A) / l
     * Onde:
     * L = Indutancia (Henry)
     * mu = Permeabilidade do nucleo (H/m)
     * N = Numero de espiras
     * A = Area da secao transversal (m^2)
     * l = Comprimento do nucleo (m)
     */
    public double calcularIndutancia() {
        try {
            System.out.println("\n=== CALCULO DE INDUTANCIA ===");
            
            // Solicita numero de espiras
            System.out.print("Digite o numero de espiras (N): ");
            double espiras = s.nextDouble();
            if (espiras <= 0) {
                throw new IllegalArgumentException("Numero de espiras deve ser maior que zero!");
            }
            
            // Solicita area da secao transversal
            System.out.print("Digite a area da secao transversal em m2 (A): ");
            double area = s.nextDouble();
            if (area <= 0) {
                throw new IllegalArgumentException("Area deve ser maior que zero!");
            }
            
            // Solicita comprimento do nucleo
            System.out.print("Digite o comprimento do nucleo em metros (l): ");
            double comprimento = s.nextDouble();
            if (comprimento <= 0) {
                throw new IllegalArgumentException("Comprimento deve ser maior que zero!");
            }
            
            // Menu para selecao do tipo de nucleo
            double permeabilidade = selecionarNucleo();
            
            // Calcula a indutancia usando a formula
            indutancia = (permeabilidade * Math.pow(espiras, 2) * area) / comprimento;
            
            System.out.printf("Permeabilidade do nucleo selecionado: %.2e H/m\n", permeabilidade);
            
            return indutancia;
            
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
            s.nextLine(); // Limpa o buffer do scanner
            return -1;
        }
    }
    
    private double selecionarNucleo() {
        System.out.println("\n--- SELECIONE O TIPO DE NUCLEO ---");
        System.out.println("1 - Nucleo de Ar (mu = 4pi x 10^-7 H/m)");
        System.out.println("2 - Nucleo de Ferro (mu aprox 6.3 x 10^-3 H/m)");
        System.out.println("3 - Nucleo de Ferrite (mu aprox 1.26 x 10^-3 H/m)");
        System.out.println("4 - Nucleo de Aco Silicio (mu aprox 5.0 x 10^-3 H/m)");
        System.out.print("Digite a opcao: ");
        
        int opcaoNucleo = s.nextInt();
        
        switch (opcaoNucleo) {
            case 1:
                return 4 * Math.PI * Math.pow(10, -7);
            case 2:
                return 5000 * 4 * Math.PI * Math.pow(10, -7);
            case 3:
                return 1000 * 4 * Math.PI * Math.pow(10, -7);
            case 4:
                return 4000 * 4 * Math.PI * Math.pow(10, -7);
            default:
                System.out.println("Opcao invalida! Usando nucleo de ar como padrao.");
                return 4 * Math.PI * Math.pow(10, -7);
        }
    }
    
    public double calcularIndutancia(double espiras, double area, double comprimento, int tipoNucleo) {
        double permeabilidade;
        switch (tipoNucleo) {
            case 1: permeabilidade = 4 * Math.PI * Math.pow(10, -7); break;
            case 2: permeabilidade = 5000 * 4 * Math.PI * Math.pow(10, -7); break;
            case 3: permeabilidade = 1000 * 4 * Math.PI * Math.pow(10, -7); break;
            case 4: permeabilidade = 4000 * 4 * Math.PI * Math.pow(10, -7); break;
            default: permeabilidade = 4 * Math.PI * Math.pow(10, -7);
        }
        
        this.indutancia = (permeabilidade * Math.pow(espiras, 2) * area) / comprimento;
        this.permeabilidadeNucleo = permeabilidade;
        return indutancia;
    }

    // Getters e Setters
    public double getIndutancia() { return indutancia; }
    public void setIndutancia(double indutancia) { this.indutancia = indutancia; }
    public double getPermeabilidadeNucleo() { return permeabilidadeNucleo; }
    public void setPermeabilidadeNucleo(double permeabilidadeNucleo) { this.permeabilidadeNucleo = permeabilidadeNucleo; }

    public void fecharScanner() {
        if (s != null) { s.close(); }
    }
}