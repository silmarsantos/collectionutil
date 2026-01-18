package com.github.silmarsantos.collectionutil.util;

import java.util.Collection;
import java.util.function.Predicate;

public class CollectionUtil {

    private CollectionUtil() {
    }

    public static boolean removeElement(Collection<String> collection, Predicate<String> filter) {
        return collection.removeIf(filter);
    }

    public static boolean collectionIsEmpty(Collection<?> collection) {
        return collection.isEmpty();
    }


}
