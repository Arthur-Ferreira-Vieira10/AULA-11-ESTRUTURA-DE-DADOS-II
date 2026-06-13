public class Main {
    public static void main(String[] args) {
        AlunoHashTable tabela = new AlunoHashTable();

        Aluno a1 = new Aluno("João", "Engenharia", 20);
        Aluno a2 = new Aluno("Maria", "Direito", 22);
        Aluno a3 = new Aluno("Carlos", "Medicina", 21);

        tabela.put("João", "Engenharia", 20, a1);
        tabela.put("Maria", "Direito", 22, a2);
        tabela.put("Carlos", "Medicina", 21, a3);

        System.out.println("Size: " + tabela.size());
        System.out.println("isEmpty: " + tabela.isEmpty());

        System.out.println("get João: " + tabela.get("João", "Engenharia", 20));
        System.out.println("containsKey Maria: " + tabela.containsKey("Maria", "Direito", 22));

        tabela.remove("Maria", "Direito", 22);
        System.out.println("Após remove Maria - size: " + tabela.size());
        System.out.println("containsKey Maria após remove: " + tabela.containsKey("Maria", "Direito", 22));

        tabela.put("João", "Engenharia", 20, new Aluno("João", "Engenharia", 20));
        System.out.println("Após update João - size: " + tabela.size());

        tabela.clear();
        System.out.println("Após clear - size: " + tabela.size());
        System.out.println("isEmpty após clear: " + tabela.isEmpty());
    }
}
