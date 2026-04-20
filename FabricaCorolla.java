public class FabricaCorolla implements FabricadeCarro{
    public Carro criarCarro(){
        return new Corolla();
    }
    public Motor criarMotor(){
        return new MotorCorolla();
    }
    public Valor criarValor(){
        return new ValorCorolla();
    }
}
