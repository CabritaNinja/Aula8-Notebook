public class Main {
    public static void main(String[] args) {
        try {
            Notebook meuNotebook = new Notebook.Builder()
                    .processador("AMD Ryzen 9 7900")
                    .placaDeVideo("NVIDIA RTX 4070 Ti Super")
                    .memoriaRam("32GB DDR5 6000MHz")
                    .armazenamento("2TB NVMe M.2 Gen4")
                    .sistemaOperacional("Windows 11 Pro")
                    .build();

            System.out.println("Montagem concluída com sucesso!");
            System.out.println(meuNotebook);

        } catch (Exception e) {
            System.err.println("Erro ao montar o notebook: " + e.getMessage());
        }
    }
}