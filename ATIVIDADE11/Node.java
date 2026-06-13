public class Node {
    String key;
    Aluno aluno;
    Node next;

    public Node(String key, Aluno aluno) {
        this.key = key;
        this.aluno = aluno;
        this.next = null;
    }
}
