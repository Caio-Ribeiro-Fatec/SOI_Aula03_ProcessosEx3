package controller;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class DistroController {

    private String os() {
        return System.getProperty("os.name");
    }

    public void exibeDistro() {
        String sistema = os();

        if (sistema.contains("Linux")) {
            try {
                Process p = Runtime.getRuntime().exec("cat /etc/os-release");
                BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));

                String line;
                String nome = "";
                String versao = "";

                while ((line = reader.readLine()) != null) {
                    if (line.startsWith("NAME=")) {
                        nome = line.replace("NAME=", "").replace("\"", "");
                    } else if (line.startsWith("VERSION=")) {
                        versao = line.replace("VERSION=", "").replace("\"", "");
                    }
                }

                reader.close();

                System.out.println("Distribuição Linux detectada:");
                System.out.println("Nome: " + nome);
                System.out.println("Versão: " + versao);

            } catch (Exception e) {
                System.err.println("Erro ao obter informações da distribuição: " + e.getMessage());
            }
        } else {
            System.out.println("O sistema operacional não é Linux.");
        }
    }
}
