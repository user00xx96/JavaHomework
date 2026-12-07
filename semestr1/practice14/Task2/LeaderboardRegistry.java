package semestr1.practice14.Task2;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

public class LeaderboardRegistry {
    private final Map<String, Integer> playerScores = new HashMap<>();
    private final NavigableMap<Integer, String> rankedPlayers = new TreeMap<>(Collections.reverseOrder());

    public void registerOrUpdatePlayer(String nickname, int newScore) {
        if (nickname == null || nickname.isEmpty()) {
            System.out.println("Помилка: нікнейм не може бути порожнім!");
            return;
        }
        if (playerScores.containsKey(nickname)) {
            int oldScore = playerScores.get(nickname);
            rankedPlayers.remove(oldScore);
        }
        playerScores.put(nickname, newScore);
        rankedPlayers.put(newScore, nickname);
    }

    public int getScore(String nickname) {
        return playerScores.getOrDefault(nickname, -1);
    }

    public int getPlayersCount() {
        return playerScores.size();
    }

    public void printTopPlayers(int limit) {
        int place = 0;
        for (Map.Entry<Integer, String> entry : rankedPlayers.entrySet()) {
            if (place == limit) {
                break;
            }
            place++;
            System.out.println("    #" + place + " | " + entry.getValue() + " — " + entry.getKey() + " балів");
        }
    }

    public String getTopPlayersText(int limit) {
        String text = "[";
        int n = 0;
        for (Map.Entry<Integer, String> entry : rankedPlayers.entrySet()) {
            if (n == limit) {
                break;
            }
            if (n > 0) {
                text += ", ";
            }
            text = text + entry.getValue() + "=" + entry.getKey();
            n += 1;
        }
        text += "]";
        return text;
    }

    public Map.Entry<Integer, String> getLeader() {
        return rankedPlayers.firstEntry();
    }

    public Map.Entry<Integer, String> getLastPlace() {
        return rankedPlayers.lastEntry();
    }

    public Map<Integer, String> getPlayersInScoreRange(int maxScore, int minScore) {
        return new LinkedHashMap<>(rankedPlayers.subMap(maxScore, true, minScore, true));
    }

    public Map<String, Integer> getScoresSnapshot() {
        return new HashMap<>(playerScores);
    }
}
