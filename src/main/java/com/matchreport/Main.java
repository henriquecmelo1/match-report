package com.matchreport;

import com.matchreport.events.Card;
import com.matchreport.events.Goal;
import com.matchreport.events.Substitution;
import com.matchreport.model.Match;
import com.matchreport.model.MatchEvent;
import com.matchreport.model.Team;
import com.matchreport.service.ReportService;
import com.matchreport.strategy.HtmlReportStrategy;
import com.matchreport.strategy.TextReportStrategy;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Team home = new Team("Santa Cruz");
        Team away = new Team("Sport");

        Match match = new Match(home, away);
        ReportService reportService = new ReportService();

        int option;

        do {
            System.out.println("\n=== MATCH REPORT ===");
            System.out.println("1 - Registrar gol");
            System.out.println("2 - Registrar cartão");
            System.out.println("3 - Registrar substituição");
            System.out.println("4 - Exibir súmula TXT");
            System.out.println("5 - Exportar súmula HTML");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1 -> {
                    Team team = selectTeam(scanner, home, away);

                    System.out.print("Nome do jogador: ");
                    String player = scanner.nextLine();

                    System.out.print("Minuto: ");
                    int minute = scanner.nextInt();
                    scanner.nextLine();

                    match.addEvent(new Goal(team, player, minute));
                    System.out.println("Gol registrado!");
                }

                case 2 -> {
                    Team team = selectTeam(scanner, home, away);

                    System.out.print("Nome do jogador: ");
                    String player = scanner.nextLine();

                    System.out.print("Minuto: ");
                    int minute = scanner.nextInt();

                    System.out.println("1 - Amarelo");
                    System.out.println("2 - Vermelho");
                    System.out.print("Tipo de cartão: ");
                    int cardOption = scanner.nextInt();
                    scanner.nextLine();

                    String type = cardOption == 1 ? "amarelo" : "vermelho";

                    match.addEvent(new Card(team, player, minute, type));
                    System.out.println("Cartão registrado!");
                }

                case 3 -> {
                    Team team = selectTeam(scanner, home, away);

                    System.out.print("Jogador que saiu: ");
                    String playerOut = scanner.nextLine();

                    System.out.print("Jogador que entrou: ");
                    String playerIn = scanner.nextLine();

                    System.out.print("Minuto: ");
                    int minute = scanner.nextInt();
                    scanner.nextLine();

                    match.addEvent(
                            new Substitution(team, playerOut, playerIn, minute)
                    );

                    System.out.println("Substituição registrada!");
                }

                case 4 -> {
                    String report = reportService.generate(
                            match,
                            new TextReportStrategy()
                    );

                    System.out.println("\n" + report);
                }

                case 5 -> {
                    String report = reportService.generate(
                            match,
                            new HtmlReportStrategy()
                    );

                    try {
                        Files.writeString(Path.of("sumula.html"), report);
                        System.out.println("Súmula HTML exportada para sumula.html!");
                    } catch (IOException e) {
                        System.out.println("Erro ao salvar a súmula.");
                    }
                }

                case 0 -> System.out.println("Encerrando aplicação...");

                default -> System.out.println("Opção inválida!");
            }

        } while (option != 0);

        scanner.close();
    }

    private static Team selectTeam(
            Scanner scanner,
            Team home,
            Team away
    ) {
        System.out.println("1 - " + home.getName());
        System.out.println("2 - " + away.getName());
        System.out.print("Escolha o time: ");

        int option = scanner.nextInt();
        scanner.nextLine();

        return option == 1 ? home : away;
    }
}