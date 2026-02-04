import java.util.Scanner;

public class polarizacaoemissorTBJ {
    private  double VRB;
    private  double VBE;
    private  double VCC;
    private  double IB;
    private  double IC; 
    private  double RB;
    private  double RE; 
    private  double VRC;
    private  double VRE;
    private double VCE;
    private double beta;
    private double RC;
    private double VBC;
    private Scanner s;
    //construtor
    public polarizacaoemissorTBJ() {
        this.s = new Scanner(System.in);
        this.VRB = 0;
        this.VBE = 0;
        this.VCC = 0;
        this.IB = 0;
        this.IC = 0;
        this.RB = 0;
        this.RE = 0;
        this.VRC = 0;
        this.VRE = 0;
        this.VCE = 0;
    }
    public void executarMenu() {
        int opc = 0;
        while (opc != 9) {
            System.out.println("========MENU========");
            System.out.println("1-Calcular IB");
            System.out.println("2-Calcular IC");
            System.out.println("3-Calcular VCE");
            System.out.println("4-Calcular VRC");
            System.out.println("5-Calcular VC");
            System.out.println("6-Calcular VRE");
            System.out.println("7-Calcular VB");
            System.out.println("8-Calcular VBC");
            System.out.println("9-Sair");
            System.out.print("Digite uma opcao: ");
            opc = s.nextInt();

            switch (opc) {
                case 1:

                    System.out.println("digite o valor de VCC: ");
                    VCC = s.nextDouble();
                    System.out.println("digite o valor de VBE: ");
                    VBE = s.nextDouble();
                    System.out.print("Digite o valor de RB: ");
                    RB = s.nextDouble();
                    System.out.println("digite o valor de beta: ");
                    beta = s.nextDouble();
                    System.out.println("digite o valor de RE: ");
                    RE = s.nextDouble();

                    IB =  (VCC - VBE) / (RB + (beta +1) * RE);
                    System.out.println("O valor de IB e: " + IB + "uA");
                    break;

                case 2:
                    IC = IB * beta;
                    System.out.println("O valor de IC e: " + IC + "mA");
                    break;
                case 3:
                    System.out.println("digite o valor de RC: ");
                    RC = s.nextDouble();
                    VCE = VCC - IC * (RC +RE);
                    System.out.printf("O valor de VCE e: %.2f V\n", VCE);
                    break;
                case 4:
                    VRC = IC * RC;
                    System.out.printf("O valor de VRC e: %.2f V\n", VRC);
                    break;
                case 5:
                    double VC = VCC - VRC;
                    System.out.printf("O valor de VC e: %.2f V\n", VC);
                    break;
                case 6:
                    double VRE = IC * RE;
                    System.out.printf("O valor de VRE e: %.2f V\n", VRE);
                    break;
                case 7:
                double VRE_case7 = IC * RE;
                double VB = VRE_case7 + VBE;
                    System.out.printf("O valor de VB e: %.2f V\n", VB);
                    break;
                case 8:
                    double VRE_case8 = IC * RE;
                    double VC_case8 = VCC - (IC * RC);
                    double VB_case8 = VRE_case8 + VBE;
                    double VBC = VB_case8 - VC_case8;
                    System.out.printf("O valor de VBC e: %.2f V\n", VBC);
                    break;
                case 9:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }
        }
    }

    /**
     * @return double return the VRB
     */
    public double getVRB() {
        return VRB;
    }

    /**
     * @param VRB the VRB to set
     */
    public void setVRB(double VRB) {
        this.VRB = VRB;
    }

    /**
     * @return double return the VBE
     */
    public double getVBE() {
        return VBE;
    }

    /**
     * @param VBE the VBE to set
     */
    public void setVBE(double VBE) {
        this.VBE = VBE;
    }

    /**
     * @return double return the VCC
     */
    public double getVCC() {
        return VCC;
    }

    /**
     * @param VCC the VCC to set
     */
    public void setVCC(double VCC) {
        this.VCC = VCC;
    }

    /**
     * @return double return the IB
     */
    public double getIB() {
        return IB;
    }

    /**
     * @param IB the IB to set
     */
    public void setIB(double IB) {
        this.IB = IB;
    }

    /**
     * @return double return the IC
     */
    public double getIC() {
        return IC;
    }

    /**
     * @param IC the IC to set
     */
    public void setIC(double IC) {
        this.IC = IC;
    }

    /**
     * @return double return the RB
     */
    public double getRB() {
        return RB;
    }

    /**
     * @param RB the RB to set
     */
    public void setRB(double RB) {
        this.RB = RB;
    }

    /**
     * @return double return the RE
     */
    public double getRE() {
        return RE;
    }

    /**
     * @param RE the RE to set
     */
    public void setRE(double RE) {
        this.RE = RE;
    }

    /**
     * @return double return the VRC
     */
    public double getVRC() {
        return VRC;
    }

    /**
     * @param VRC the VRC to set
     */
    public void setVRC(double VRC) {
        this.VRC = VRC;
    }

    /**
     * @return double return the VRE
     */
    public double getVRE() {
        return VRE;
    }

    /**
     * @param VRE the VRE to set
     */
    public void setVRE(double VRE) {
        this.VRE = VRE;
    }

    /**
     * @return double return the VCE
     */
    public double getVCE() {
        return VCE;
    }

    /**
     * @param VCE the VCE to set
     */
    public void setVCE(double VCE) {
        this.VCE = VCE;
    }

    /**
     * @return double return the beta
     */
    public double getBeta() {
        return beta;
    }

    /**
     * @param beta the beta to set
     */
    public void setBeta(double beta) {
        this.beta = beta;
    }

    /**
     * @return Scanner return the s
     */
    public Scanner getS() {
        return s;
    }

    /**
     * @param s the s to set
     */
    public void setS(Scanner s) {
        this.s = s;
    }


    /**
     * @return double return the RC
     */
    public double getRC() {
        return RC;
    }

    /**
     * @param RC the RC to set
     */
    public void setRC(double RC) {
        this.RC = RC;
    }

    /**
     * @return double return the VBC
     */
    public double getVBC() {
        return VBC;
    }

    /**
     * @param VBC the VBC to set
     */
    public void setVBC(double VBC) {
        this.VBC = VBC;
    }

}
