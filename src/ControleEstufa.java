import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class ControleEstufa{
    public static void main(String[] args){

        System.out.println("\n--- SISTEMA DA ESTUFA ---\n");          // testando o sistema da estufa em diferentes situacoes

        System.out.println("\n--- Teste 1: Temperatura normal, esta em 25ºC");
        monitorarEstufa(25.0, false);

        System.out.println("\n--- Teste 2: Sensor mandando valor maluco 999ºC");
        monitorarEstufa(999.0, false);

        System.out.println("\n--- Teste 3: Temperatura alta 42ºC e o  Ventilador QUEBRADO");
        monitorarEstufa(42.0, true);
    }
    public static void monitorarEstufa(double temperatura, boolean ventiladorQuebrado){
        String statusParaLog = "Sucesso";
        try{                                                                                   // monitorando a estufa
            if (temperatura >= 999.00 || temperatura <= -500.00){
                statusParaLog = "Erro no Sensor: " + temperatura + "C";
                throw new LeituraInconsistente("Valor impossivel recebido: " + temperatura + "C");
            }
            if (temperatura > 35.0){
                System.out.println("Temperatura alta!, Tentando ligar o ventilador...");
                if (ventiladorQuebrado){
                    statusParaLog = "Erro: Falha no Ventilador";
                    throw new FalhaNoAtuador("O ventilador nao respondeu!");
                }
                System.out.println("Ventilador ligado com sucesso.");
                statusParaLog = "Ventilador acionado com sucesso";
            }else{
                System.out.println("Temperatura OK.");
                statusParaLog = "Temperatura normal: " + temperatura + "C";
            }
        }catch (LeituraInconsistente e){
            System.out.println("Log de erro: " + e.getMessage());
        } catch (FalhaNoAtuador e) {
            System.out.println("Log de erro critico: " + e.getMessage());
        } finally{
            salvarNoLog(statusParaLog);
        }
    }
    public static void salvarNoLog(String mensagem){
        try{
            FileWriter arquivo = new FileWriter("log_estufa", true);
            PrintWriter gravar = new PrintWriter(arquivo);
            gravar.println("Status da tentativa: " + mensagem);
            gravar.close();

            System.out.println("[Finally] Status gravado no arquivo de log.");
        }catch (IOException e){
            System.out.println("Erro ao tentar escrever no arquivo de log.");
        }
    }
}