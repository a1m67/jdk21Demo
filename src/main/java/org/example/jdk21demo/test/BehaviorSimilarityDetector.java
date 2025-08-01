package org.example.jdk21demo.test;

import java.util.*;
import java.util.concurrent.*;

public class BehaviorSimilarityDetector {

    // 模拟：获取活跃用户
    static List<String> getRecentActiveUsers() {
        return Arrays.asList("userA", "userB", "userC", "userD", "userE");
    }

    // 模拟：获取行为序列
    static List<String> getUserBehaviorSequence(String userId) {
        return switch (userId) {
            case "userA" -> Arrays.asList("L", "TN1", "TT", "R1", "C", "W", "G", "N", "OI1");
            case "userB" -> Arrays.asList("L", "TN1", "TT", "R1", "C", "W", "G", "N", "OI2");
            case "userC" -> Arrays.asList("L", "TN1", "TT", "R1", "C", "W", "G", "N", "OI1");
            case "userD" -> Arrays.asList("L", "TN2", "TT", "R2", "C", "W", "G", "N", "OI3");
            case "userE" -> Arrays.asList("L", "TN1", "TT", "R1", "C", "W", "G", "N", "OI1");
            default -> Collections.emptyList();
        };
    }

    // 提取 k-shingles
    static Set<String> extractShingles(List<String> seq, int k) {
        Set<String> shingles = new HashSet<>();
        for (int i = 0; i <= seq.size() - k; i++) {
            shingles.add(String.join("|", seq.subList(i, i + k)));
        }
        return shingles;
    }

    // Jaccard 相似度
    static double jaccard(Set<String> a, Set<String> b) {
        Set<String> union = new HashSet<>(a);
        union.addAll(b);
        Set<String> inter = new HashSet<>(a);
        inter.retainAll(b);
        return (double) inter.size() / union.size();
    }

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        int k = 3;
        double threshold = 0.8;
        int threadCount = 8;

        // 1. 获取用户 + 构建用户特征
        List<String> users = getRecentActiveUsers();
        Map<String, Set<String>> userShinglesMap = new ConcurrentHashMap<>();
        for (String user : users) {
            userShinglesMap.put(user, extractShingles(getUserBehaviorSequence(user), k));
        }

        // 2. 使用线程池做并发比对
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        List<Future<?>> futures = new ArrayList<>();

        for (int i = 0; i < users.size(); i++) {
            for (int j = i + 1; j < users.size(); j++) {
                String u1 = users.get(i);
                String u2 = users.get(j);
                Set<String> s1 = userShinglesMap.get(u1);
                Set<String> s2 = userShinglesMap.get(u2);

                futures.add(executor.submit(() -> {
                    double sim = jaccard(s1, s2);
                    if (sim >= threshold) {
                        markUsersAsSuspicious(u1, u2, sim);
                    }
                }));
            }
        }

        for (Future<?> f : futures) f.get();
        executor.shutdown();
    }

    // 统一标记逻辑
    static void markUsersAsSuspicious(String u1, String u2, double sim) {
        System.out.printf("⚠️ 相似行为：%s <==> %s | 相似度 %.2f\n", u1, u2, sim);
        // 这里可以打标、落库、上报等
    }
}
