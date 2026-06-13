public class AlunoHashTable {
    private Node[] table;
    private int tableSize;
    private int size;
    private static final double LOAD_FACTOR = 0.75;

    public AlunoHashTable() {
        this.tableSize = 16;
        this.table = new Node[tableSize];
        this.size = 0;
    }

    private int hashFunction(String key, int tableSize) {
        long hash = 0;
        for (int i = 0; i < key.length(); i++) {
            hash = hash + key.charAt(i);
        }
        return (int) (Math.abs(hash) % tableSize);
    }

    private String buildKey(String nome, String curso, int idade) {
        return nome + curso + idade;
    }

    private void resize() {
        int newSize = tableSize * 2;
        Node[] newTable = new Node[newSize];

        for (int i = 0; i < tableSize; i++) {
            Node current = table[i];
            while (current != null) {
                Node next = current.next;
                int newIndex = hashFunction(current.key, newSize);
                current.next = newTable[newIndex];
                newTable[newIndex] = current;
                current = next;
            }
        }

        table = newTable;
        tableSize = newSize;
    }

    public void put(String nome, String curso, int idade, Aluno aluno) {
        if ((double) size / tableSize >= LOAD_FACTOR) {
            resize();
        }

        String key = buildKey(nome, curso, idade);
        int index = hashFunction(key, tableSize);

        Node current = table[index];
        while (current != null) {
            if (current.key.equals(key)) {
                current.aluno = aluno;
                return;
            }
            current = current.next;
        }

        Node newNode = new Node(key, aluno);
        newNode.next = table[index];
        table[index] = newNode;
        size++;
    }

    public Aluno get(String nome, String curso, int idade) {
        String key = buildKey(nome, curso, idade);
        int index = hashFunction(key, tableSize);

        Node current = table[index];
        while (current != null) {
            if (current.key.equals(key)) {
                return current.aluno;
            }
            current = current.next;
        }

        return null;
    }

    public void remove(String nome, String curso, int idade) {
        String key = buildKey(nome, curso, idade);
        int index = hashFunction(key, tableSize);

        Node current = table[index];
        Node previous = null;

        while (current != null) {
            if (current.key.equals(key)) {
                if (previous == null) {
                    table[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                size--;
                return;
            }
            previous = current;
            current = current.next;
        }
    }

    public boolean containsKey(String nome, String curso, int idade) {
        String key = buildKey(nome, curso, idade);
        int index = hashFunction(key, tableSize);

        Node current = table[index];
        while (current != null) {
            if (current.key.equals(key)) {
                return true;
            }
            current = current.next;
        }

        return false;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        table = new Node[tableSize];
        size = 0;
    }
}
