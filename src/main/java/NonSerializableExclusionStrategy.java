package main.java;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import javax.swing.*;
import java.awt.*;
import java.util.concurrent.*;

public class NonSerializableExclusionStrategy implements ExclusionStrategy {
    @Override
    public boolean shouldSkipField(FieldAttributes f) {
        // Exclure tous les champs de type Swing, AWT, ou concurrence
        return Component.class.isAssignableFrom(f.getDeclaredClass()) ||
               JComponent.class.isAssignableFrom(f.getDeclaredClass()) ||
               Executor.class.isAssignableFrom(f.getDeclaredClass());
    }

    @Override
    public boolean shouldSkipClass(Class<?> clazz) {
        // Exclure toutes les classes Swing, AWT, ou concurrence
        return Component.class.isAssignableFrom(clazz) ||
               JComponent.class.isAssignableFrom(clazz) ||
               Executor.class.isAssignableFrom(clazz);
    }
}