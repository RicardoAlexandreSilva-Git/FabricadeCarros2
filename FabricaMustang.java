public class FabricaMustang implements FabricadeCarro{
    public Carro criarCarro(){
        return new Mustang();
}
    public Motor criarMotor(){
        return new MotorMustang();
}
    public Valor criarValor() {
        return new ValorMustang();
    }
}
