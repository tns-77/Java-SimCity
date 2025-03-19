package main.java;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import javax.swing.JPanel;
import java.io.IOException;

public class JPanelAdapter extends TypeAdapter<JPanel> {
    @Override
    public void write(JsonWriter out, JPanel panel) throws IOException {
        if (panel == null) {
            out.nullValue();
            return;
        }
        // Sérialisation personnalisée (par exemple, sérialiser les propriétés nécessaires)
        out.beginObject();
        out.name("componentCount").value(panel.getComponentCount());
        // Ajoutez d'autres propriétés si nécessaire
        out.endObject();
    }

    @Override
    public JPanel read(JsonReader in) throws IOException {
        in.beginObject();
        JPanel panel = new JPanel();
        while (in.hasNext()) {
            String name = in.nextName();
            if (name.equals("componentCount")) {
                int componentCount = in.nextInt();
                // Restaurer les composants si nécessaire
            }
        }
        in.endObject();
        return panel;
    }
}