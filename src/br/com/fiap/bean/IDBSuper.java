package br.com.fiap.bean;

import java.io.IOException;

/**
 * Contrato para persistência e leitura de personagens de Dragon Ball Super
 * em arquivos de texto.
 *
 * <p>As implementações devem:
 * <ul>
 *   <li>Gravar os dados do personagem em um arquivo <b>nome_do_personagem.txt</b>.</li>
 *   <li>Ler os dados a partir de um arquivo existente no path informado.</li>
 * </ul>
 * </p>
 */
public interface IDBSuper {

    /**
     * Lê os dados do personagem a partir de um arquivo texto cujo nome é
     * {@code nomeArquivo + ".txt"} localizado em {@code path}.
     *
     * @param path        diretório onde o arquivo se encontra.
     * @param nomeArquivo nome do personagem (sem a extensão), ex.: {@code "Vegeta"}.
     * @return um objeto {@link DragonBallSuper} preenchido com os dados lidos (normalmente {@code this}).
     * @throws IOException se ocorrer falha de I/O (arquivo inexistente, permissão, etc.).
     */
    DragonBallSuper ler(String path, String nomeArquivo) throws IOException;

    /**
     * Grava os dados do personagem em {@code path}/{@code nome}.txt.
     *
     * @param path diretório de destino. Será criado se não existir.
     * @return mensagem de sucesso ou de falha (com o motivo).
     */
    String gravar(String path);
}
