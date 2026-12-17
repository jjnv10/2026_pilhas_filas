/**
 *   push()	Insere um elemento no topo da pilha.
 *   pop()	Remove e devolve o elemento do topo.
 *   peek()	Consulta o elemento do topo sem o remover.
 *   isEmpty()	Verifica se a pilha está vazia.
 *   isFull()	Verifica se a pilha atingiu a capacidade máxima.
 *   size()	Devolve a quantidade de elementos armazenados.
 *
 */
public class Pilha {
    private int[] elementos;
    private int topo;
    private int capacidade;

    public Pilha(int capacidade){
       this.elementos = new int[capacidade];
       this.topo = -1;
       this.capacidade = capacidade;
    }


    public void push(int valor){
        if (isFull()) {
            System.out.println("Erro: Pilha cheia!");
            return;
        }

        topo++;
        elementos[topo] = valor;
        System.out.println(valor + " inserido na pilha.");
    }

    public int pop(){  //para remover elemento na pilha
        if (isEmpty()) {
            System.out.println("Erro: Pilha vazia!");
            return -1;
        }
        int valor = elementos[topo];
        topo--;
        return valor;
    }

    public boolean isEmpty() {
        return topo == -1;
    }
    public boolean isFull() {
        return topo == capacidade - 1;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Erro: Pilha vazia!");
            return -1;
        }
        return elementos[topo];
    }

    public int size() {
        return topo + 1;
    }

    public void print() {
        for (int i = topo; i >= 0; i--) {
            System.out.print(elementos[i] + " ");
        }
    }
}