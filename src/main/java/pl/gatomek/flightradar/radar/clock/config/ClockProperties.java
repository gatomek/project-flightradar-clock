package pl.gatomek.flightradar.radar.clock.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class ClockProperties {
    private final Properties props = new Properties();
    private final Map<String, String> values = new HashMap<>();

    public void load(InputStream is) throws IOException {
        props.load(is);
    }

    public String get(String name) throws UnsupportedOperationException {
        String value = values.get(name);
        if (value != null) {
            return value;
        }

        String envValue = System.getenv(name.replace(".", "_"));
        if (envValue != null) {
            values.put(name, envValue);
            return envValue;
        }

        String propValue = props.getProperty(name);
        if (propValue != null) {
            values.put(name, propValue);
            return propValue;
        }

        throw new UnsupportedOperationException("Property " + name + " was not found");
    }
}
