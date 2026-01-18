package com.github.silmarsantos.collectionutil.app;

import com.github.silmarsantos.collectionutil.util.CollectionUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Main {

    public static void main(String[] args) {
        removeEelement();
        collectionIsEmpty();
    }

    private static void removeEelement() {
        List<String> words = new ArrayList<>(Arrays.asList("Java", "PHP"));
        CollectionUtil.removeElement(words, Predicate.isEqual(words.get(1)));
        words.stream().forEach(System.out::println);

        System.out.println("----");

        Predicate<String> filter = e -> e.startsWith("J");
        CollectionUtil.removeElement(words, filter);
        System.out.println(words);
    }

    private static void collectionIsEmpty() {
        List<String> words = new ArrayList<>();
        boolean empty = CollectionUtil.collectionIsEmpty(words);
        System.out.println("Is empty? " + empty);
    }

}
