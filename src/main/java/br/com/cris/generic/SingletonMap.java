package br.com.cris.generic;

import java.util.HashMap;
import java.util.Map;

public class SingletonMap {
	private static final SingletonMap instance = new SingletonMap();

    private Map<Class<?>, Map<?, ?>> map;

    private SingletonMap() {
        map = new HashMap<>();
    }

    public static SingletonMap getInstance() {
        return instance;
    }

    public Map<Class<?>, Map<?, ?>> getMap() {
        return map;
    }
}
