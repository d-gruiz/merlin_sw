package es.merlinsoftware;

import es.merlinsoftware.pojo.ProductSales;
import es.merlinsoftware.pojo.ProductStock;

import java.util.*;

public class Solution {

    public static List<Long> sortProductsByScores(int stockWeight, int salesWeight,
                                                  List<ProductStock> productsStockInformation,
                                                  List<ProductSales> productsSalesInformation) {

        Map<Long, Double> scores = new HashMap<>();

        for (ProductStock p: productsStockInformation)
            scores.put(p.getProductId(), stockWeight * (double) p.getAvailableStock());
        for (ProductSales s: productsSalesInformation)
            scores.put(s.getProductId(), scores.getOrDefault(s.getProductId(), 0.0) + salesWeight * s.getSalesAmount());

        List<Long> products = new ArrayList<>(scores.keySet());

        quicksort(products, scores, 0, products.size() - 1);

        return products;
    }

    private static void quicksort(List<Long> ids, Map<Long, Double> scores, int begin, int end) {
        if (begin < end) {
            int pivote = partition(ids, scores, begin, end);
            quicksort(ids, scores, begin, pivote - 1);
            quicksort(ids, scores, pivote + 1, end);
        }
    }

    private static int partition(List<Long> ids, Map<Long, Double> scores, int begin, int end) {
        Long pivoteId = ids.get(end);
        Double pivoteScore = scores.get(pivoteId);
        int i = begin - 1;

        for (int j = begin; j < end; j++) {
            if (scores.get(ids.get(j)) >= pivoteScore) {
                i++;
                Long temp = ids.get(i);
                ids.set(i, ids.get(j));
                ids.set(j, temp);
            }
        }
        Long temp = ids.get(i + 1);
        ids.set(i + 1, ids.get(end));
        ids.set(end, temp);
        return i + 1;
    }
}
