package generics;

public class main {
    public static void main(String[] args) {
        bolsa<Object> bolsa = new bolsa<>();
        bolsa.adcionarItem("Maçã");
        
        bolsa.listarItems();
    }
}
