package com.jobportal.desktop.config;

import java.util.Comparator;
import java.util.List;

public class Sorter {
    public static <T> void sort(List<T> items, Comparator<T> order) {
        items.sort(order);
    }
}