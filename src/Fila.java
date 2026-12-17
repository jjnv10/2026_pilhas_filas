/**+
 * enqueue()	Insere um elemento no final da fila.
 * dequeue()	Remove o primeiro elemento da fila.
 * peek()	Consulta o primeiro elemento sem o remover.
 * isEmpty()	Verifica se a fila está vazia.
 * isFull()	Verifica se a fila está cheia.
 * size()	Devolve a quantidade de elementos na fila.
 * print()	Exibe os elementos da fila.
 */

public class Fila{
    private int[] elementos;
    private int inicio;
    private int fim;
    private int quantidade;
    private int capacidade;

    public Fila(int capacidade){
        this.capacidade = capacidade;
        inicio = 0;
        fim = -1;
        quantidade = 0;
        elementos = new int[capacidade];
    }
    public void enqueue(int elemento){
        if(isFull()){
            System.out.println("Fila está cheia!!");
            return;
        }
        fim = (fim + 1) % this.capacidade;
        elementos[fim] = elemento;
        quantidade++;
        System.out.println("Elemento enfilado!!");
    }

    public boolean isFull(){
        return this.quantidade == this.capacidade;
    }
    public boolean isEmpty(){
        return this.quantidade == 0;
    }
    public int size(){
        return this.quantidade;
    }
    public int dequeue(){
        if(isEmpty()){
            System.out.println("Fila vazia!!");
            return -1;
        }
        int elemento = elementos[inicio];
        inicio = (inicio + 1) % this.capacidade;
        return elemento;
    }
    public void print() {
        if (isEmpty()) {
            System.out.println("Fila vazia!");
            return;
        }

        System.out.println("Elementos da fila:");

        for (int i = 0; i < quantidade; i++) {
            int indice = (inicio + i) % capacidade;
            System.out.println("| " + elementos[indice] + " |");
        }

        System.out.println("-----");
    }


}
