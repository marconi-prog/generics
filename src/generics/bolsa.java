package generics;

import java.util.ArrayList;
import java.util.List;

public class bolsa <T> {
    private List <T> items;

    public bolsa() {
        this.items = new ArrayList<>();
    }

    public void adcionarItem(T item) {
        items.add(item);
    }
    public void listarItems(){
        for(T item : items){
            System.out.println(item);
        }
    }
    public void listarQuantidadeItems(){
        System.out.println("Quantidade de items na bolsa: " + items.size());
    }

    @Override
    public String toString() {
        return "bolsa{" +
                "items=" + items +
                '}';
    }
}
