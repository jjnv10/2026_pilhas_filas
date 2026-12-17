//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        /**
         * Pilha pilha = new Pilha(8);
        pilha.push(9);
        pilha.push(89);
        pilha.push(90);
        pilha.push(17);
        pilha.push(11);
        Pilha p2 = new Pilha(8);
        p2.push(pilha.pop());
        p2.push(pilha.pop());
        p2.push(pilha.pop());
        p2.push(pilha.pop());
        p2.push(pilha.pop());


       System.out.println(pilha.pop());
        System.out.println(pilha.pop());
        System.out.println(pilha.pop());
        System.out.println(pilha.pop());
      System.out.println(pilha.size());
      System.out.println(pilha.pop());

        pilha.print();
        p2.print();
         **/

        Fila fila = new Fila(10);
        fila.enqueue(7);
        fila.enqueue(72);
        fila.enqueue(37);

        System.out.println(fila.dequeue());
        System.out.println(fila.dequeue());
        fila.enqueue(55);

        fila.print();






    }
}