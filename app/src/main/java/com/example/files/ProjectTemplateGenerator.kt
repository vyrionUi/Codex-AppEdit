package com.example.files

import com.example.model.ProjectTemplate

object ProjectTemplateGenerator {

    fun generateFiles(projectName: String, template: ProjectTemplate): Map<String, String> {
        return when (template) {
            ProjectTemplate.HTML_BASIC -> mapOf(
                "index.html" to """
                    <!DOCTYPE html>
                    <html lang="es">
                    <head>
                        <meta charset="UTF-8" />
                        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
                        <title>$projectName</title>
                        <style>
                            body {
                                font-family: system-ui, -apple-system, sans-serif;
                                background: #111318;
                                color: #F1F3F8;
                                margin: 0;
                                padding: 24px;
                            }
                            .card {
                                background: #191C23;
                                border: 1px solid #303641;
                                border-radius: 10px;
                                padding: 20px;
                                max-width: 560px;
                            }
                            h1 { color: #4F8CFF; margin-top: 0; }
                        </style>
                    </head>
                    <body>
                        <main class="card">
                            <h1>$projectName</h1>
                            <p>Proyecto HTML5 creado con CodeX IDE.</p>
                        </main>
                    </body>
                    </html>
                """.trimIndent() + "\n",
                "README.md" to """
                    # $projectName

                    Proyecto HTML básico generado en CodeX IDE.
                    Abre `index.html` y pulsa **Vista Previa** para visualizar el resultado.
                """.trimIndent() + "\n"
            )

            ProjectTemplate.HTML_CSS_JS -> mapOf(
                "index.html" to """
                    <!DOCTYPE html>
                    <html lang="es">
                    <head>
                        <meta charset="UTF-8" />
                        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
                        <title>$projectName</title>
                        <link rel="stylesheet" href="styles/main.css" />
                    </head>
                    <body>
                        <div class="container">
                            <header class="header">
                                <span class="badge">WEB APP</span>
                                <h1>$projectName</h1>
                                <p class="subtitle">HTML + CSS + JavaScript funcionando en vista previa local.</p>
                            </header>
                            <section class="panel">
                                <p>Contador interactivo: <strong id="counter-value">0</strong></p>
                                <div class="actions">
                                    <button id="btn-increment" type="button">Incrementar</button>
                                    <button id="btn-reset" class="secondary" type="button">Reiniciar</button>
                                </div>
                            </section>
                        </div>
                        <script src="scripts/app.js"></script>
                    </body>
                    </html>
                """.trimIndent() + "\n",
                "styles/main.css" to """
                    :root {
                        --bg: #111318;
                        --panel: #191C23;
                        --border: #303641;
                        --accent: #4F8CFF;
                        --text: #F1F3F8;
                        --muted: #9BA4B4;
                    }

                    * { box-sizing: border-box; }

                    body {
                        margin: 0;
                        font-family: system-ui, -apple-system, sans-serif;
                        background-color: var(--bg);
                        color: var(--text);
                        padding: 20px;
                    }

                    .container {
                        max-width: 640px;
                        margin: 0 auto;
                    }

                    .badge {
                        display: inline-block;
                        font-size: 11px;
                        font-weight: 600;
                        color: var(--accent);
                        border: 1px solid var(--accent);
                        border-radius: 4px;
                        padding: 2px 8px;
                    }

                    .subtitle { color: var(--muted); }

                    .panel {
                        background: var(--panel);
                        border: 1px solid var(--border);
                        border-radius: 10px;
                        padding: 18px;
                        margin-top: 16px;
                    }

                    .actions {
                        display: flex;
                        gap: 10px;
                        margin-top: 12px;
                    }

                    button {
                        background: var(--accent);
                        color: #fff;
                        border: none;
                        border-radius: 6px;
                        padding: 10px 16px;
                        font-weight: 600;
                        cursor: pointer;
                    }

                    button.secondary {
                        background: #20242D;
                        border: 1px solid var(--border);
                    }
                """.trimIndent() + "\n",
                "scripts/app.js" to """
                    document.addEventListener("DOMContentLoaded", () => {
                        let count = 0;
                        const counterEl = document.getElementById("counter-value");
                        const incBtn = document.getElementById("btn-increment");
                        const resetBtn = document.getElementById("btn-reset");

                        function render() {
                            counterEl.textContent = String(count);
                        }

                        incBtn.addEventListener("click", () => {
                            count += 1;
                            console.log("Contador actualizado:", count);
                            render();
                        });

                        resetBtn.addEventListener("click", () => {
                            count = 0;
                            console.info("Contador reiniciado");
                            render();
                        });

                        console.log("Aplicación web inicializada:", "$projectName");
                    });
                """.trimIndent() + "\n",
                "data/config.json" to """
                    {
                      "project": "$projectName",
                      "version": "1.0.0",
                      "features": ["html", "css", "javascript"]
                    }
                """.trimIndent() + "\n"
            )

            ProjectTemplate.JAVASCRIPT -> mapOf(
                "index.html" to """
                    <!DOCTYPE html>
                    <html lang="es">
                    <head>
                        <meta charset="UTF-8" />
                        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
                        <title>$projectName - JS Runner</title>
                        <style>
                            body { font-family: monospace; background: #111318; color: #F1F3F8; padding: 20px; }
                            pre { background: #191C23; border: 1px solid #303641; padding: 14px; border-radius: 8px; }
                        </style>
                    </head>
                    <body>
                        <h3>Salida JavaScript ($projectName)</h3>
                        <pre id="output"></pre>
                        <script src="src/utils.js"></script>
                        <script src="src/main.js"></script>
                    </body>
                    </html>
                """.trimIndent() + "\n",
                "src/utils.js" to """
                    function formatCurrency(amount, currency = "USD") {
                        return `${'$'}{amount.toFixed(2)} ${'$'}{currency}`;
                    }

                    function sum(values) {
                        return values.reduce((acc, item) => acc + item, 0);
                    }
                """.trimIndent() + "\n",
                "src/main.js" to """
                    const prices = [19.5, 42.0, 8.75];
                    const total = sum(prices);
                    const report = [
                        "Proyecto: $projectName",
                        "Elementos: " + prices.length,
                        "Total: " + formatCurrency(total)
                    ].join("\n");

                    console.log(report);
                    const out = document.getElementById("output");
                    if (out) out.textContent = report;
                """.trimIndent() + "\n",
                "package.json" to """
                    {
                      "name": "${projectName.lowercase().replace(" ", "-")}",
                      "version": "1.0.0",
                      "main": "src/main.js"
                    }
                """.trimIndent() + "\n"
            )

            ProjectTemplate.PYTHON -> mapOf(
                "main.py" to """
                    from utils.helpers import build_summary


                    def main() -> None:
                        tasks = ["Analizar requisitos", "Escribir código", "Validar pruebas"]
                        summary = build_summary("$projectName", tasks)
                        print(summary)


                    if __name__ == "__main__":
                        main()
                """.trimIndent() + "\n",
                "utils/helpers.py" to """
                    def build_summary(project_name: str, items: list[str]) -> str:
                        lines = [f"Proyecto: {project_name}", f"Total de tareas: {len(items)}"]
                        for idx, item in enumerate(items, start=1):
                            lines.append(f"  {idx}. {item}")
                        return "\n".join(lines)
                """.trimIndent() + "\n",
                "config.json" to """
                    {
                      "project": "$projectName",
                      "pythonTarget": "3.12",
                      "runtimeNote": "Requiere intérprete Python externo para ejecución"
                    }
                """.trimIndent() + "\n",
                "README.md" to """
                    # $projectName (Python)

                    Nota: CodeX IDE incluye resaltado de sintaxis, indentación y autocompletado para Python.
                    La ejecución requiere un intérprete Python externo.
                """.trimIndent() + "\n"
            )

            ProjectTemplate.KOTLIN -> mapOf(
                "src/Main.kt" to """
                    package app

                    fun main() {
                        val calc = Calculator()
                        val numbers = listOf(10, 20, 30, 40)
                        println("Proyecto: $projectName")
                        println("Suma total: ${'$'}{calc.sum(numbers)}")
                        println("Promedio: ${'$'}{calc.average(numbers)}")
                    }
                """.trimIndent() + "\n",
                "src/Calculator.kt" to """
                    package app

                    class Calculator {
                        fun sum(values: List<Int>): Int = values.sum()

                        fun average(values: List<Int>): Double {
                            if (values.isEmpty()) return 0.0
                            return values.sum().toDouble() / values.size
                        }
                    }
                """.trimIndent() + "\n",
                "README.md" to """
                    # $projectName (Kotlin)

                    Nota: CodeX IDE ofrece resaltado de sintaxis y autocompletado para Kotlin.
                    La compilación JVM/Android requiere el compilador `kotlinc` / Gradle en un entorno externo.
                """.trimIndent() + "\n"
            )

            ProjectTemplate.CPP -> mapOf(
                "src/main.cpp" to """
                    #include <iostream>
                    #include <vector>
                    #include "../include/greeter.hpp"

                    int main() {
                        Greeter greeter("$projectName");
                        std::cout << greeter.welcome() << std::endl;

                        std::vector<int> values = {2, 4, 6, 8};
                        int total = 0;
                        for (int v : values) {
                            total += v;
                        }
                        std::cout << "Total: " << total << std::endl;
                        return 0;
                    }
                """.trimIndent() + "\n",
                "include/greeter.hpp" to """
                    #pragma once
                    #include <string>

                    class Greeter {
                    public:
                        explicit Greeter(std::string projectName) : name_(std::move(projectName)) {}

                        std::string welcome() const {
                            return "Proyecto C++17 listo: " + name_;
                        }

                    private:
                        std::string name_;
                    };
                """.trimIndent() + "\n",
                "README.md" to """
                    # $projectName (C++)

                    Nota: CodeX IDE ofrece resaltado de sintaxis, llaves automáticas y autocompletado para C/C++.
                    La compilación nativa requiere un compilador externo (`clang++` o `g++`).
                """.trimIndent() + "\n"
            )
        }
    }
}
