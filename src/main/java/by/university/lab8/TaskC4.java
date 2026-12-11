package by.university.lab8;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class TaskC4 {
    private static final String SENTENCE_SEPARATOR = "(?<=[.!?…])\\s+|(?<=[.!?…])(?=\\p{L})";
    private static final String WORD = "\\p{L}+";

    public record Result(List<String> kept, int removed) {
        public Result {
            kept = List.copyOf(kept);
        }
    }

    public static Result usingString(String text) {
        List<String> sentences = new ArrayList<>();
        List<Set<String>> words = new ArrayList<>();
        for (String part : text.split(SENTENCE_SEPARATOR)) {
            String sentence = part.strip();
            if (sentence.isEmpty()) {
                continue;
            }
            sentences.add(sentence);
            Set<String> set = new HashSet<>();
            for (String word : sentence.toLowerCase(Locale.ROOT).split("[^\\p{L}]+")) {
                if (!word.isEmpty()) {
                    set.add(word);
                }
            }
            words.add(set);
        }
        int n = sentences.size();
        boolean[][] graph = new boolean[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (String word : words.get(i)) {
                    if (words.get(j).contains(word)) {
                        graph[i][j] = graph[j][i] = true;
                        break;
                    }
                }
            }
        }
        List<String> kept = new ArrayList<>();
        for (int index : maximumClique(graph)) {
            kept.add(sentences.get(index));
        }
        return new Result(kept, n - kept.size());
    }

    public static Result usingStream(String text) {
        List<String> sentences = Pattern.compile(SENTENCE_SEPARATOR).splitAsStream(text)
                .map(String::strip).filter(s -> !s.isEmpty()).toList();
        Pattern wordPattern = Pattern.compile(WORD);
        List<Set<String>> words = sentences.stream()
                .map(sentence -> wordPattern.matcher(sentence.toLowerCase(Locale.ROOT))
                        .results().map(MatchResult::group).collect(Collectors.toSet()))
                .toList();
        int n = sentences.size();
        boolean[][] graph = IntStream.range(0, n).mapToObj(i -> {
            boolean[] row = new boolean[n];
            IntStream.range(0, n).filter(j -> j != i).forEach(j ->
                    row[j] = words.get(i).stream().anyMatch(words.get(j)::contains));
            return row;
        }).toArray(boolean[][]::new);
        List<String> kept = maximumClique(graph).stream().map(sentences::get).toList();
        return new Result(kept, n - kept.size());
    }

    private static List<Integer> maximumClique(boolean[][] graph) {
        List<Integer> candidates = new ArrayList<>();
        for (int i = 0; i < graph.length; i++) {
            candidates.add(i);
        }
        List<Integer> best = new ArrayList<>();
        search(graph, candidates, new ArrayList<>(), best);
        return best;
    }

    private static void search(boolean[][] graph, List<Integer> candidates,
                               List<Integer> current, List<Integer> best) {
        if (current.size() > best.size()) {
            best.clear();
            best.addAll(current);
        }
        for (int i = 0; i < candidates.size(); i++) {
            if (current.size() + candidates.size() - i <= best.size()) {
                return;
            }
            int vertex = candidates.get(i);
            List<Integer> next = new ArrayList<>();
            for (int j = i + 1; j < candidates.size(); j++) {
                int other = candidates.get(j);
                if (graph[vertex][other]) {
                    next.add(other);
                }
            }
            current.add(vertex);
            search(graph, next, current, best);
            current.remove(current.size() - 1);
        }
    }
}
