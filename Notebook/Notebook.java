// Arquivo: Notebook.java

public class Notebook {
    private final String processador;
    private final String memoriaRam;
    private final String armazenamento;
    private final String placaDeVideo;
    private final String sistemaOperacional;

    private Notebook(Builder builder) {
        this.processador = builder.processador;
        this.memoriaRam = builder.memoriaRam;
        this.armazenamento = builder.armazenamento;
        this.placaDeVideo = builder.placaDeVideo;
        this.sistemaOperacional = builder.sistemaOperacional;
    }

    public String getProcessador() { return processador; }
    public String getMemoriaRam() { return memoriaRam; }
    public String getArmazenamento() { return armazenamento; }
    public String getPlacaDeVideo() { return placaDeVideo; }
    public String getSistemaOperacional() { return sistemaOperacional; }

    @Override
    public String toString() {
        return "Notebook Configurado {\n" +
                "  Processador: '" + processador + "'\n" +
                "  Memória RAM: '" + memoriaRam + "'\n" +
                "  Armazenamento: '" + armazenamento + "'\n" +
                "  Placa de Vídeo: '" + placaDeVideo + "'\n" +
                "  SO: '" + sistemaOperacional + "'\n" +
                '}';
    }

    public static class Builder {
        private String processador;
        private String memoriaRam;
        private String armazenamento;
        private String placaDeVideo;
        private String sistemaOperacional;

        public Builder processador(String processador) {
            if (processador == null || processador.trim().isEmpty()) {
                throw new IllegalArgumentException("O processador não pode ser nulo ou vazio.");
            }
            this.processador = processador;
            return this;
        }

        public Builder memoriaRam(String memoriaRam) {
            this.memoriaRam = memoriaRam;
            return this;
        }

        public Builder armazenamento(String armazenamento) {
            this.armazenamento = armazenamento;
            return this;
        }

        public Builder placaDeVideo(String placaDeVideo) {
            this.placaDeVideo = placaDeVideo;
            return this;
        }

        public Builder sistemaOperacional(String sistemaOperacional) {
            this.sistemaOperacional = sistemaOperacional;
            return this;
        }

        public Notebook build() {
            if (this.processador == null) {
                throw new IllegalStateException("Falha na montagem: Todo notebook precisa de um processador.");
            }
            if (this.memoriaRam == null) {
                throw new IllegalStateException("Falha na montagem: Memória RAM é obrigatória.");
            }
            
            return new Notebook(this);
        }
    }
}