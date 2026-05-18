package org.example;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.awt.Desktop;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress("localhost", 0), 0);
        server.createContext("/", Main::handleHome);
        server.createContext("/favicon.ico", Main::handleNoContent);
        server.start();

        int port = server.getAddress().getPort();
        URI address = URI.create("http://localhost:" + port + "/");
        openBrowser(address);

        System.out.println("PortifolioHUB rodando em " + address);
    }

    private static void handleHome(HttpExchange exchange) throws IOException {
        if (!"GET".equalsIgnoreCase(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(405, -1);
            return;
        }

        byte[] response = page().getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        exchange.sendResponseHeaders(200, response.length);

        try (OutputStream body = exchange.getResponseBody()) {
            body.write(response);
        }
    }

    private static void handleNoContent(HttpExchange exchange) throws IOException {
        exchange.sendResponseHeaders(204, -1);
    }

    private static void openBrowser(URI address) {
        if (!Desktop.isDesktopSupported()) {
            return;
        }

        Desktop desktop = Desktop.getDesktop();
        if (!desktop.isSupported(Desktop.Action.BROWSE)) {
            return;
        }

        try {
            desktop.browse(address);
        } catch (IOException exception) {
            System.err.println("Nao foi possivel abrir o navegador automaticamente.");
        }
    }

    private static String page() {
        return """
                <!doctype html>
                <html lang="pt-BR">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>PortifolioHUB</title>
                    <style>
                        :root {
                            color-scheme: light;
                            --ink: #18212f;
                            --muted: #607086;
                            --line: #d9e2ec;
                            --panel: #ffffff;
                            --accent: #0f8b8d;
                            --accent-dark: #0b5d5e;
                            --mark: #f3b61f;
                            --soft: #eef7f6;
                        }

                        * {
                            box-sizing: border-box;
                        }

                        body {
                            margin: 0;
                            min-height: 100vh;
                            font-family: Arial, Helvetica, sans-serif;
                            color: var(--ink);
                            background:
                                linear-gradient(135deg, rgba(15, 139, 141, 0.12), transparent 34%),
                                linear-gradient(315deg, rgba(243, 182, 31, 0.16), transparent 30%),
                                #f8fafc;
                        }

                        main {
                            width: min(1120px, calc(100% - 40px));
                            margin: 0 auto;
                            padding: 48px 0;
                        }

                        .hero {
                            display: grid;
                            grid-template-columns: minmax(0, 1.1fr) minmax(300px, 0.9fr);
                            gap: 36px;
                            align-items: center;
                            min-height: calc(100vh - 96px);
                        }

                        .eyebrow {
                            width: fit-content;
                            margin-bottom: 18px;
                            padding: 7px 12px;
                            border: 1px solid var(--line);
                            border-radius: 999px;
                            background: rgba(255, 255, 255, 0.72);
                            color: var(--accent-dark);
                            font-size: 0.82rem;
                            font-weight: 700;
                            letter-spacing: 0;
                            text-transform: uppercase;
                        }

                        h1 {
                            margin: 0;
                            max-width: 720px;
                            font-size: clamp(3rem, 8vw, 6.5rem);
                            line-height: 0.92;
                            letter-spacing: 0;
                        }

                        .lead {
                            max-width: 650px;
                            margin: 24px 0 0;
                            color: var(--muted);
                            font-size: 1.18rem;
                            line-height: 1.7;
                        }

                        .actions {
                            display: flex;
                            flex-wrap: wrap;
                            gap: 12px;
                            margin-top: 32px;
                        }

                        .button {
                            display: inline-flex;
                            align-items: center;
                            justify-content: center;
                            min-height: 46px;
                            padding: 0 18px;
                            border: 1px solid var(--accent);
                            border-radius: 8px;
                            background: var(--accent);
                            color: #ffffff;
                            font-weight: 700;
                            text-decoration: none;
                        }

                        .button.secondary {
                            background: transparent;
                            color: var(--accent-dark);
                        }

                        .panel {
                            border: 1px solid var(--line);
                            border-radius: 8px;
                            background: rgba(255, 255, 255, 0.82);
                            box-shadow: 0 20px 60px rgba(24, 33, 47, 0.12);
                            overflow: hidden;
                        }

                        .panel-header {
                            display: flex;
                            gap: 8px;
                            padding: 14px;
                            border-bottom: 1px solid var(--line);
                            background: #f4f7fb;
                        }

                        .dot {
                            width: 12px;
                            height: 12px;
                            border-radius: 50%;
                            background: var(--mark);
                        }

                        .dot:nth-child(2) {
                            background: var(--accent);
                        }

                        .dot:nth-child(3) {
                            background: #ef476f;
                        }

                        .panel-body {
                            padding: 28px;
                        }

                        .metric {
                            display: grid;
                            grid-template-columns: 76px 1fr;
                            gap: 16px;
                            align-items: center;
                            padding: 18px 0;
                            border-bottom: 1px solid var(--line);
                        }

                        .metric:last-child {
                            border-bottom: 0;
                        }

                        .metric strong {
                            color: var(--accent-dark);
                            font-size: 1.45rem;
                        }

                        .metric span {
                            color: var(--muted);
                            line-height: 1.5;
                        }

                        .stack {
                            display: flex;
                            flex-wrap: wrap;
                            gap: 8px;
                            margin-top: 24px;
                        }

                        .tag {
                            padding: 8px 10px;
                            border-radius: 8px;
                            background: var(--soft);
                            color: var(--accent-dark);
                            font-size: 0.9rem;
                            font-weight: 700;
                        }

                        @media (max-width: 820px) {
                            main {
                                width: min(100% - 28px, 640px);
                                padding: 28px 0;
                            }

                            .hero {
                                grid-template-columns: 1fr;
                                min-height: auto;
                            }

                            h1 {
                                font-size: clamp(2.7rem, 15vw, 4.5rem);
                            }
                        }
                    </style>
                </head>
                <body>
                    <main>
                        <section class="hero" aria-label="Apresentacao do projeto">
                            <div>
                                <div class="eyebrow">Primeira versao</div>
                                <h1>PortifolioHUB</h1>
                                <p class="lead">
                                    Um projeto Java criado para apresentar a evolucao do portfolio,
                                    concentrando estudos, entregas e proximas funcionalidades em uma
                                    experiencia web simples, clara e responsiva.
                                </p>
                                <div class="actions">
                                    <a class="button" href="https://github.com/lucasboudensr-ceub/PortifolioHUB">Ver repositorio</a>
                                    <a class="button secondary" href="#detalhes">Detalhes do projeto</a>
                                </div>
                            </div>

                            <aside class="panel" id="detalhes">
                                <div class="panel-header" aria-hidden="true">
                                    <span class="dot"></span>
                                    <span class="dot"></span>
                                    <span class="dot"></span>
                                </div>
                                <div class="panel-body">
                                    <div class="metric">
                                        <strong>Java</strong>
                                        <span>Aplicacao local servida por um HTTP server embutido.</span>
                                    </div>
                                    <div class="metric">
                                        <strong>Web</strong>
                                        <span>Pagina HTML estilizada aberta automaticamente no navegador.</span>
                                    </div>
                                    <div class="metric">
                                        <strong>HUB</strong>
                                        <span>Base para reunir novos projetos, estudos e entregas.</span>
                                    </div>
                                    <div class="stack" aria-label="Tecnologias">
                                        <span class="tag">Java 25</span>
                                        <span class="tag">Maven</span>
                                        <span class="tag">HTML</span>
                                        <span class="tag">CSS</span>
                                    </div>
                                </div>
                            </aside>
                        </section>
                    </main>
                </body>
                </html>
                """;
    }
}
