package semestr1.practice14.Task2;

import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

public class Task2LeaderboardSortedRegistry {
    public static void main(String[] args) {
        System.out.println("================ РЕЙТИНГОВА ТАБЛИЦЯ ГРАВЦІВ (HASHMAP + TREEMAP) ================");
        LeaderboardRegistry registry = new LeaderboardRegistry();

        System.out.println("[1. РЕЄСТРАЦІЯ 6 ГРАВЦІВ ТА ОНОВЛЕННЯ РАХУНКУ]:");

        registry.registerOrUpdatePlayer("CyberWolf", 1450);
        registry.registerOrUpdatePlayer("NovaStar", 2100);
        registry.registerOrUpdatePlayer("ByteNinja", 1820);
        registry.registerOrUpdatePlayer("PixelQueen", 2480);
        registry.registerOrUpdatePlayer("ShadowFox", 1290);
        registry.registerOrUpdatePlayer("IronByte", 1960);

        System.out.println("  Додано " + registry.getPlayersCount() + " гравців у HashMap (O(1)) та TreeMap з reverseOrder (O(log n)).");
        int oldScore = registry.getScore("ByteNinja");
        registry.registerOrUpdatePlayer("ByteNinja", 2220);
        System.out.println("  ⬆\uFE0F Оновлено рахунок гравця 'ByteNinja': " + oldScore + " -> " + registry.getScore("ByteNinja") + " (старий ключ " + oldScore + " видалено з TreeMap)");
        System.out.println();

        System.out.println("[2. МИТТЄВИЙ ПОШУК БАЛІВ ЗА НІКНЕЙМОМ (HASHMAP, O(1))]:");
        System.out.println("  Бали гравця 'NovaStar':    " + registry.getScore("NovaStar"));
        System.out.println("  Бали гравця 'GhostPlayer': " + registry.getScore("GhostPlayer") + " (гравця не знайдено)");
        System.out.println();

        System.out.println("[3. ВІДСОРТОВАНИЙ РЕЙТИНГ ТА НАВІГАЦІЯ (TREEMAP, O(log n))]:");
        System.out.println("  Повний рейтинг за спаданням (" + registry.getPlayersCount() + " гравців):");
        registry.printTopPlayers(registry.getPlayersCount());
        Map.Entry<Integer, String> first = registry.getLeader();
        Map.Entry<Integer, String> last = registry.getLastPlace();
        System.out.println(" \uD83C\uDFC6 Лідер турніру (firstEntry):    " + first.getValue() + " (" + first.getKey() + ")");
        System.out.println("  \uD83D\uDCC9 Останнє місце (lastEntry):     " + last.getValue() + " (" + last.getKey() + ")");
        System.out.println(" \uD83C\uDFAF ТОП-3 гравців:                 " + registry.getTopPlayersText(3));
        Map<Integer, String> range = registry.getPlayersInScoreRange(2300, 1800);
        System.out.println("  \uD83D\uDCCA Діапазон балів [2300 .. 1800] (subMap): " + range + " (" + range.size() + " гравці)");

        System.out.println();
        System.out.println("[4. ПЕРЕВІРКА NULL-КЛЮЧА В TREEMAP ТА ЗАХИСНОЇ КОПІЇ]:");
        Map<Integer, String> treeMap = new TreeMap<>(Collections.reverseOrder());

        try {
            treeMap.put(null, "Test");
        } catch (NullPointerException e) {
            System.out.println("  ⚡ Спроба treeMap.put(null, \"Test\") перехоплена -> NullPointerException!");
        }

        System.out.println("  \uD83D\uDEE1\uFE0F Спроба злому через getScoresSnapshot().put(\"HACKER\", 99999)...");
        Map<String, Integer> copy = registry.getScoresSnapshot();
        copy.put("HACKER", 99999);
        System.out.println("  Чи з'явився 'HACKER' у реєстрі? getScore(\"HACKER\") = " + registry.getScore("HACKER") + " | Реальний розмір реєстру: " + registry.getPlayersCount() + " (Захисна копія працює!)");
        System.out.println("================================================================================");
    }
}
