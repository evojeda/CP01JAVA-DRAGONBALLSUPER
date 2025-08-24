// Carolina Santana Ferraz - RM86833
// Evellyn Valencia Choque - RM557929
// Milena Codinhoto da Silva - RM554682

package br.com.fiap.bean;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Representa um personagem de <b>Dragon Ball Super</b> e provê operações de
 * leitura/gravação em arquivo texto, conforme o contrato {@link IDBSuper}.
 *
 * <p><b>Formato do arquivo (.txt)</b> — 1 valor por linha, nesta ordem:
 * <ol>
 *   <li>nome</li>
 *   <li>ki</li>
 *   <li>tecnicas</li>
 *   <li>velocidade</li>
 *   <li>transformacoes</li>
 * </ol>
 * </p>
 *
 * <p><b>Nome do arquivo:</b> deve ser formado pelo <i>nome do personagem</i> +
 * extensão <code>.txt</code>. Ex.: <code>Vegeta.txt</code>.</p>
 *
 * <p><b>Exemplo de uso</b>:
 * <pre>{@code
 * DragonBallSuper p = new DragonBallSuper();
 * p.setNome("Vegeta");
 * p.setKi(8500);
 * p.setTecnicas(8200);
 * p.setVelocidade(85);
 * p.setTransformacoes(5);
 * System.out.println(p.gravar("dados"));    // grava em dados/Vegeta.txt
 *
 * DragonBallSuper lido = new DragonBallSuper();
 * lido.ler("dados", "Vegeta");              // lê de dados/Vegeta.txt
 * }</pre>
 * </p>
 */
public class DragonBallSuper implements IDBSuper {

    private String nome;
    private int ki;
    private int tecnicas;
    private int velocidade;
    private int transformacoes;

    /** Construtor vazio. Inicializa o objeto sem valores. */
    public DragonBallSuper() {}

    /** @return Nome do personagem. */
    public String getNome() { return nome; }
    /**
     * @param nome Nome do personagem (também é usado como nome do arquivo ao gravar).
     */
    public void setNome(String nome) { this.nome = nome; }

    /** @return Quantidade de Ki. */
    public int getKi() { return ki; }
    /** @param ki Quantidade de Ki. */
    public void setKi(int ki) { this.ki = ki; }

    /** @return Quantidade de técnicas. */
    public int getTecnicas() { return tecnicas; }
    /** @param tecnicas Quantidade de técnicas. */
    public void setTecnicas(int tecnicas) { this.tecnicas = tecnicas; }

    /** @return Velocidade. */
    public int getVelocidade() { return velocidade; }
    /** @param velocidade Velocidade. */
    public void setVelocidade(int velocidade) { this.velocidade = velocidade; }

    /** @return Quantidade de transformações. */
    public int getTransformacoes() { return transformacoes; }
    /** @param transformacoes Quantidade de transformações. */
    public void setTransformacoes(int transformacoes) { this.transformacoes = transformacoes; }

    /**
     * Lê os dados do personagem a partir do arquivo
     * {@code path + "/" + nomeArquivo + ".txt"} e popula este objeto.
     *
     * <p>Espera que o arquivo esteja no formato descrito na documentação da classe
     * (uma informação por linha, na ordem: nome, ki, tecnicas, velocidade, transformacoes).</p>
     *
     * @param path        diretório onde o arquivo está localizado.
     * @param nomeArquivo nome do arquivo (sem extensão), normalmente o nome do personagem.
     * @return o próprio {@code this}, já preenchido.
     * @throws IOException caso o arquivo não exista, não possa ser aberto ou ocorra erro de leitura.
     * @see #gravar(String)
     */
    @Override
    public DragonBallSuper ler(String path, String nomeArquivo) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(path + "/" + nomeArquivo + ".txt"));
        this.nome = br.readLine();
        this.ki = Integer.parseInt(br.readLine());
        this.tecnicas = Integer.parseInt(br.readLine());
        this.velocidade = Integer.parseInt(br.readLine());
        this.transformacoes = Integer.parseInt(br.readLine());
        br.close();
        return this;
    }

    /**
     * Grava os dados do personagem no arquivo {@code path + "/" + nome + ".txt"}.
     * Se o diretório informado não existir, ele será criado.
     *
     * <p>O conteúdo é escrito em cinco linhas, na ordem:
     * nome, ki, tecnicas, velocidade, transformacoes.</p>
     *
     * @param path diretório de destino onde o arquivo será salvo.
     * @return mensagem indicando sucesso ou falha com o motivo.
     * @see #ler(String, String)
     */
    @Override
    public String gravar(String path) {
        try {
            File dir = new File(path);
            if (!dir.exists()) {
                dir.mkdir(); // cria o diretório caso não exista
            }
            PrintWriter pw = new PrintWriter(path + "/" + nome + ".txt");
            pw.println(nome);
            pw.println(ki);
            pw.println(tecnicas);
            pw.println(velocidade);
            pw.println(transformacoes);
            pw.flush();
            pw.close();
            return "Arquivo gravado com sucesso!";
        } catch (IOException e) {
            return "Falha ao gravar arquivo: " + e.getMessage();
        }
    }
}
