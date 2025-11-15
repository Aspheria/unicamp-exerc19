package engsoft;

/**
 *
 *   O componente Hardware é um emulador responsável pelo controle do hardware
 *   da cafeteira.
 *   Numa cafeteira real, isto é, com uma implementação física do hardware, esta
 *   classe e a classe JanelaCafeteira não existiriam.
 *
 */
public class Hardware {

    /**
     * Variáveis de estado utilizadas pelo hardware
     * para gerenciar cada um de seus componentes.
     */
    private EstadoHardware estadoAquecedor;
    private EstadoHardware estadoEbulidor;
    private EstadoHardware estadoInterruptor;
    private EstadoHardware estadoElementoEbulidor;
    private EstadoHardware estadoElementoAquecedor;
    private EstadoHardware estadoLuzIndicadora;
    private EstadoHardware estadoValvulaPressao;

    /**
     * nivelDeAgua e nivelDeCafe contém as quantidades de água
     * e café existentes na cafeteira.
     */
    private int nivelDeAgua;
    private int nivelDeCafe;

    /**
     *
     * O hardware é composto por dois módulos, representados respectivamente por
     * esta classe, Hardware, e pela classe JanelaCafeteira que implementa uma
     * representação visual da cafeteira (interface humano-computador).
     *
     * janelaCafeteira: o relacionamento entre as duas classes é bidirecional, mas é o Hardware
     * que instancia e inicia a interface, variável jc
     *
     * hasIHC: é possível executar o harware sem executar a interface. Essa configuração
     * permite a implementação de testes do hardware independentemente de sua interface
     * (separação de preocupações, modularização).
     *
     */

    private Boolean hasIHC;
    private JanelaCafeteira jc;

    /**
     * Assim que a cafeteira é energizada,
     * o emulador do Hardware é iniciado no seguinte estado:
     * aquecedor: desligado, jarra vazia presente;
     * ebulidor: desligado, sem água (vazio);
     * valvula: fechada
     * interruptor: solto (desligado)
     * luz indicadora: desligada
     *
     *
     * @param hasIHC : true indica que a IHC (JanelaCafeteira) está conectada
     *               e ativa.
     *
     */
    public Hardware(Boolean hasIHC) {

        this.hasIHC = hasIHC;

        estadoAquecedor = EstadoHardware.ehJarraVazia;
        estadoEbulidor = EstadoHardware.ehEbulidorVazio;
        estadoInterruptor = EstadoHardware.ehInterruptorSolto;
        estadoElementoEbulidor = EstadoHardware.ehEbulidorDesligado;
        estadoElementoAquecedor = EstadoHardware.ehAquecedorDesligado;
        estadoLuzIndicadora = EstadoHardware.ehIndicadoraDesligada;
        estadoValvulaPressao = EstadoHardware.ehValvulaFechada;

        nivelDeAgua = 0;
        nivelDeCafe = 0;

        jc = null;
        if (this.hasIHC) {
            jc = new JanelaCafeteira(this);
        }
    }

    /**
     * Os métodos seguintes implementam a interface de programação (API)
     * fornecida pelo Hardware para a implementação da cafeteira.
     *
     */

    /**
     * O Aquecedor (placa aquecedora) permite que seu estado corrente seja lido e alterado.
     * O aquecedor é responsável por manter o café aquecido na temperatura correta para consumo.
     *
     * Veja a documentação da cafeteira.
     */
    public EstadoHardware leEstadoAquecedor() {
        return estadoAquecedor;
    }

    public void atuElementoAquecedor(EstadoHardware modo) {
        if (modo.equals(EstadoHardware.ehAquecedorLigado)
                || modo.equals(EstadoHardware.ehAquecedorDesligado)) {
            estadoElementoAquecedor = modo;
            if (this.hasIHC) {
                System.out.println("atuElementoAquecedor\n");
                jc.atualizaEstado();
            }
        }
    }

    /**
     * O Ebulidaor permite que o seu estado seja lido e alterado.
     * O ebulidor é responsável pelo aquecimento da água contida no reservatório da cafeteira
     * até a ebulição (fervura, vaporização). O vapor de água é aspergido sobre o café.
     *
     * Veja a documentação da cafeteira.
     */
    public EstadoHardware leEstadoEbulidor() {
        return estadoEbulidor;
    }

    public void atuEstadoElementoEbulidor(EstadoHardware modo) {
        if (modo.equals(EstadoHardware.ehEbulidorLigado)
                || modo.equals(EstadoHardware.ehEbulidorDesligado)) {
            estadoElementoEbulidor = modo;
            if (this.hasIHC) {
                System.out.println("atuEstadoElmentoEbulidor\n");
                jc.atualizaEstado();
            }
        }
    }


    public EstadoHardware leEstadoElementoEbulidor() {
        return estadoElementoEbulidor;
    }

    // Interruptor
    public EstadoHardware leEstadoInterruptor() {
        EstadoHardware modo = estadoInterruptor;
        estadoInterruptor = EstadoHardware.ehInterruptorSolto;
        return modo;
    }

    // Luz indicadora
    public void atuLuzIndicadora(EstadoHardware modo) {
        if (modo.equals(EstadoHardware.ehIndicadoraLigada)
                || modo.equals(EstadoHardware.ehIndicadoraDesligada)) {
            estadoLuzIndicadora = modo;
            if (this.hasIHC) {
                System.out.println("atuLuzIndicadora\n");
                jc.atualizaEstado();
            }
        }
    }

    // Válvula de pressão
    public void atuValvulaPressao(EstadoHardware modo) {
        if (modo.equals(EstadoHardware.ehValvulaAberta)
                || modo.equals(EstadoHardware.ehValvulaFechada)) {
            estadoValvulaPressao = modo;
            if (this.hasIHC) {
                System.out.println("atuValvulaPressao\n");
                jc.atualizaEstado();
            }
        }
    }

    // Metodos usados na 'implementação' do harware. São usados pela
    // interface gráfica.
    public EstadoHardware leEstadoLuzIndicadora() {
        return estadoLuzIndicadora;
    }



    public EstadoHardware leEstadoValvulaPressao() {
        return estadoValvulaPressao;
    }

    public EstadoHardware leEstadoElementoAquecedor() {
        return estadoElementoAquecedor;
    }

    public void colocaJarra() {
        if (nivelDeCafe == 0) {
            estadoAquecedor = EstadoHardware.ehJarraVazia;
        } else {
            estadoAquecedor = EstadoHardware.ehJarraNaoVazia;
        }
    }

    public void removeJarra() {
        estadoAquecedor = EstadoHardware.ehPlacaVazia;
    }

    public void pressionaBotao() {
        estadoInterruptor = EstadoHardware.ehInterruptorPressionado;
    }

    public synchronized int pegaNivelDeAgua() {
        return nivelDeAgua;
    }

    public synchronized int pegaNivelDeCafe() {
        return nivelDeCafe;
    }

    public synchronized void ajustaNivelDeAgua(int nivel) {
        if ((nivel >= 0) && (nivel <= 100)) {
            nivelDeAgua = nivel;
            if (nivelDeAgua == 0) {
                estadoEbulidor = EstadoHardware.ehEbulidorVazio;
            } else {
                estadoEbulidor = EstadoHardware.ehEbulidorNaoVazio;
            }
            if (this.hasIHC) {
                System.out.println("ajustaNivelDeAgua\n");
                jc.atualizaEstado();
            }
        }
    }

    public synchronized void ajustaNivelDeCafe(int nivel) {
        if ((nivel >= 0) && (nivel <= 100)) {
            nivelDeCafe = nivel;
            if (!estadoAquecedor.equals(EstadoHardware.ehPlacaVazia)) {
                if (nivelDeCafe == 0) {
                    estadoAquecedor = EstadoHardware.ehJarraVazia;
                } else {
                    estadoAquecedor = EstadoHardware.ehJarraNaoVazia;
                }
            }
            if (this.hasIHC) {
                System.out.println("ajustaNivelDeCafe\n");
                jc.atualizaEstado();
            }
        }
    }

    // Implementação do 'funcionamento' do hardware. É totalmente
    // independente do software de controle e engloba a interface
    // gráfica.
    public synchronized void executa() {
        if (estadoEbulidor.equals(EstadoHardware.ehEbulidorNaoVazio)
                && estadoElementoEbulidor.equals(EstadoHardware.ehEbulidorLigado)
                && estadoValvulaPressao.equals(EstadoHardware.ehValvulaFechada)) {
            ajustaNivelDeAgua(pegaNivelDeAgua() - 1);
            ajustaNivelDeCafe(pegaNivelDeCafe() + 1);
        }
    }

    public void iniciar() {
        // Inicia a ebulição da água
        new Microcontrolador(this).start();
        // Inicia a interface gráfica
        if (this.hasIHC) {
            System.out.println("iniciar\n");
            jc.preparaJanela();
        }
    }

    class Microcontrolador extends Thread {

        private Hardware hardware;

        public Microcontrolador(Hardware hardware) {
            this.hardware = hardware;
        }

        public void run() {
            try {
                while (true) {
                    sleep(500);
                    hardware.executa();
                }
            } catch (InterruptedException e) {
            }
        }
    }

}
