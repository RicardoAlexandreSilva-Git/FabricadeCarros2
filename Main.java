    import java.util.Scanner;


    public class Main {
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.println("Temos dois carros saindo de fabrica, informe qual você quer escolher.");
            System.out.println("1-Corolla");
            System.out.println("2-Mustang");

            int escolha=sc.nextInt();
            FabricadeCarro fabrica;
            if(escolha==1){
                fabrica = new FabricaCorolla();
            }
            else if (escolha==2) {
                fabrica = new FabricaMustang();

            }
            else{
                System.out.println("Use apenas 1 ou 2 para opção.");
                return;
            }
            Carro carro = fabrica.criarCarro();
            Motor motor = fabrica.criarMotor();
            Valor valor = fabrica.criarValor();
            System.out.println("\n\n---Carro escolhido---\n\n");
            System.out.println("Modelo: "+ carro.getNome());
            System.out.println("Potência: "+ motor.getCavalo());
            System.out.println("Valor: "+valor.getPreco());
        }


    }
